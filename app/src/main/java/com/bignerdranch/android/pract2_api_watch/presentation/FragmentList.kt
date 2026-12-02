package com.bignerdranch.android.pract2_api_watch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.wear.widget.WearableRecyclerView
import com.bignerdranch.android.pract2_api_watch.presentation.AppDatabase

class FragmentList : Fragment(R.layout.fragment_list) {
    class VH(v: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder(v) {
        val title: TextView = v.findViewById(R.id.tvItemTitle)
        val calories: TextView = v.findViewById(R.id.tvItemCalories)
        val protein: TextView = v.findViewById(R.id.tvItemProtein)
        val btnDelete: Button = v.findViewById(R.id.btnDelete)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val rv = view.findViewById<WearableRecyclerView>(R.id.recycleView)
        rv.layoutManager = LinearLayoutManager(requireContext())
        
        val db = AppDatabase.getDatabase(requireContext())

        val recipes = db.recipeDao().getAllRecipes()

        rv.adapter = object : androidx.recyclerview.widget.RecyclerView.Adapter<FragmentList.VH>() {


            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
                return VH(LayoutInflater.from(parent.context).inflate(R.layout.item_recipe, parent, false))
            }

            override fun onBindViewHolder(holder: VH, position: Int) {
                val recipe = recipes[position]

                holder.title.text = recipe.title
                holder.calories.text = recipe.calories
                holder.protein.text = "Б: ${recipe.protein}"

                holder.btnDelete.setOnClickListener {
                    db.recipeDao().deleteRecipe(recipe)

                    (activity as MainActivit).switchFragment(FragmentList())
                    android.widget.Toast.makeText(context, "Рецепт удален", android.widget.Toast.LENGTH_SHORT).show()
                }
            }

            override fun getItemCount() = recipes.size
        }
    }
}
