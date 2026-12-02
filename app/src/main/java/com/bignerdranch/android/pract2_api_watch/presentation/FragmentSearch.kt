package com.bignerdranch.android.pract2_api_watch.presentation

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.bignerdranch.android.pract2_api_watch.R
import org.json.JSONObject

class FragmentSearch : Fragment(R.layout.fragment_search) {

    private var currentRecipe: Recipe? = null
    private val apiKey = "9b86e3ee060748ac95ea530610813d52"

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etQuery = view.findViewById<EditText>(R.id.etQuery)
        val btnSearchApi = view.findViewById<Button>(R.id.btnSearchApi)
        val tvRecipeTitle = view.findViewById<TextView>(R.id.tvRecipeTitle)
        val tvRecipeCalories = view.findViewById<TextView>(R.id.tvRecipeCalories)
        val tvRecipeProtein = view.findViewById<TextView>(R.id.tvRecipeProtein)
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        btnSearchApi.setOnClickListener {
            val query = etQuery.text.toString().trim()
            if (query.isEmpty()) {
                Toast.makeText(context, "Введите название блюда", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val url =
                "https://api.spoonacular.com/recipes/complexSearch?query=$query&number=1&addRecipeNutrition=true&apiKey=$apiKey"
            val queue = Volley.newRequestQueue(requireContext())

            queue.add(StringRequest(Request.Method.GET, url, { response ->
                try {
                    val jsonObject = JSONObject(response)
                    val results = jsonObject.getJSONArray("results")

                    if (results.length() > 0) {
                        val recipeObj = results.getJSONObject(0)
                        val id = recipeObj.getInt("id")
                        val title = recipeObj.getString("title")

                        var calories = "н/д"
                        var protein = "н/д"

                        val nutrients =
                            recipeObj.getJSONObject("nutrition").getJSONArray("nutrients")
                        for (i in 0 until nutrients.length()) {
                            val nut = nutrients.getJSONObject(i)
                            if (nut.getString("name") == "Calories") calories = nut.getString("amount")
                            if (nut.getString("name") == "Protein") protein = nut.getString("amount")
                        }

                        currentRecipe = Recipe(id, title, "$calories ккал", "$protein г")

                        tvRecipeTitle.text = title
                        tvRecipeCalories.text = "Калории: $calories"
                        tvRecipeProtein.text = "Белки: $protein г"

                        btnSave.visibility = View.VISIBLE
                    } else {
                        Toast.makeText(context, "Рецепт не найден", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(context, "Ошибка парсинга данных", Toast.LENGTH_SHORT).show()
                }
            }, { error ->
                Toast.makeText(context, "Ошибка сети: ${error.message}", Toast.LENGTH_SHORT).show()
            }))
        }

        btnSave.setOnClickListener {
            currentRecipe?.let { recipe ->
                val db = AppDatabase.getDatabase(requireContext())
                db.recipeDao().insertRecipe(recipe)
                Toast.makeText(context, "Рецепт сохранен", Toast.LENGTH_SHORT).show()
            }
        }
    }
}