package com.bignerdranch.android.pract2_api_watch.presentation

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import com.bignerdranch.android.pract2_api_watch.FragmentList
import com.bignerdranch.android.pract2_api_watch.MainActivit
import com.bignerdranch.android.pract2_api_watch.R


class FragmentMenu : Fragment(R.layout.fragment_menu) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btnSearch).setOnClickListener {
            (activity as MainActivit).switchFragment(FragmentSearch())
        }
        view.findViewById<Button>(R.id.btnMyRecipes).setOnClickListener {
            (activity as MainActivit).switchFragment(FragmentList())
        }
    }
}