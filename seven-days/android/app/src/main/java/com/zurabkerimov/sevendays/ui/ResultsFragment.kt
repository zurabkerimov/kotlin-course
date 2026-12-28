package com.zurabkerimov.sevendays.ui

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import com.zurabkerimov.sevendays.MainActivity
import com.zurabkerimov.sevendays.R
import com.zurabkerimov.sevendays.game.*

class ResultsFragment : Fragment(R.layout.fragment_results) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val game = (requireActivity() as MainActivity).game
        val p = game.player
        val days = game.history
        val ranked = days.sortedBy { it.readinessChange() }
        val setbacks = days.filter { it.readinessAtEnd < it.readinessAfterAction }
        fun dayScore(day: HistoryPlayer) = "Day ${day.day} (${signed(day.readinessChange())})"

        view.findViewById<TextView>(R.id.result).text = if (game.won) "Victory" else "Defeat"
        view.findViewById<TextView>(R.id.reason).text = game.outcome()
        view.findViewById<TextView>(R.id.summary).text = buildString {
            appendLine("Readiness   ${p.readiness} / $READINESS_TARGET")
            appendLine("Budget   ${p.budget}     Energy   ${p.energy}")
            appendLine()
            appendLine("Best   ${dayScore(ranked.last())}")
            appendLine("Worst   ${dayScore(ranked.first())}")
            if (setbacks.isNotEmpty()) appendLine("Setbacks on days   ${setbacks.joinToString { it.day.toString() }}")
            append("Spent   ${days.sumOf { it.budgetSpent() }} budget, ${days.sumOf { it.energySpent() }} energy")
        }
        view.findViewById<TextView>(R.id.history).text = days.joinToString("\n\n") {
            "Day ${it.day}  /  ${it.actionName}  /  ${signed(it.readinessChange())} readiness\n${it.eventReport()}"
        }
        view.findViewById<Button>(R.id.menu).setOnClickListener { parentFragmentManager.popBackStack() }
        view.findViewById<Button>(R.id.again).setOnClickListener {
            showScreen(GameFragment())
        }
    }
}
