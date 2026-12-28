package com.zurabkerimov.sevendays

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.BundleCompat
import com.zurabkerimov.sevendays.game.Game
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.zurabkerimov.sevendays.ui.MainMenuFragment

class MainActivity : AppCompatActivity() {
    var game = Game()

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putSerializable("game", game)
        super.onSaveInstanceState(outState)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState != null) {
            game = BundleCompat.getSerializable(savedInstanceState, "game", Game::class.java) ?: Game()
        }
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, MainMenuFragment())
                .commit()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
