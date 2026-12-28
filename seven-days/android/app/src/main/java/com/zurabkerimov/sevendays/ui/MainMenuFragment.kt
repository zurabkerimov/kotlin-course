package com.zurabkerimov.sevendays.ui

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import com.zurabkerimov.sevendays.MainActivity
import com.zurabkerimov.sevendays.R
import com.zurabkerimov.sevendays.game.*

fun Fragment.showScreen(screen: Fragment) {
    val manager = parentFragmentManager
    if (screen is GameFragment) (requireActivity() as MainActivity).game = Game()
    if (manager.backStackEntryCount > 0) manager.popBackStackImmediate()
    manager.beginTransaction()
        .replace(R.id.fragment_container, screen)
        .addToBackStack(null)
        .commit()
}

class MainMenuFragment : Fragment(R.layout.fragment_main_menu) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        view.findViewById<CheckBox>(R.id.rules).setOnCheckedChangeListener { _, checked ->
            view.findViewById<TextView>(R.id.details).visibility = if (checked) View.VISIBLE else View.GONE
        }
        view.findViewById<Button>(R.id.start_game_button).setOnClickListener { showScreen(GameFragment()) }
    }
}
