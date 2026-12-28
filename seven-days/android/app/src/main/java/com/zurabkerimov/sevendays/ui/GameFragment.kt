package com.zurabkerimov.sevendays.ui

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import com.zurabkerimov.sevendays.MainActivity
import com.zurabkerimov.sevendays.R
import com.zurabkerimov.sevendays.game.*

fun signed(value: Int) = if (value > 0) "+$value" else value.toString()

fun HistoryPlayer.eventReport(): String {
    if (eventName == null) return "Resources ran out before the event."
    return "$eventName\n" +
        "${signed(readinessAtEnd - readinessAfterAction)} readiness   " +
        "${signed(budgetAtEnd - budgetAfterAction)} budget   " +
        "${signed(energyAtEnd - energyAfterAction)} energy"
}

class GameFragment : Fragment(R.layout.fragment_game) {
    private val game get() = (requireActivity() as MainActivity).game

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val buttons = mapOf(R.id.work to Action.Work, R.id.invest to Action.Invest, R.id.rest to Action.Rest)
        for ((id, action) in buttons) {
            view.findViewById<Button>(id).setOnClickListener {
                game.play(action)
                if (game.finished) {
                    showScreen(ResultsFragment())
                } else render()
            }
        }
        view.findViewById<Button>(R.id.support).setOnClickListener {
            game.openSupport()
            render()
            SupportDialogFragment().show(childFragmentManager, "support")
        }
        render()
    }

    fun render() {
        val root = requireView()
        val p = game.player
        fun label(id: Int) = root.findViewById<TextView>(id)
        label(R.id.day).text = "Day ${game.day} of $TOTAL_DAYS"
        label(R.id.readiness).text = "Readiness: ${p.readiness} / $READINESS_TARGET"
        root.findViewById<ProgressBar>(R.id.progress).progress = p.readiness
        label(R.id.resources).text = "Budget: ${p.budget}    Energy: ${p.energy} / $MAX_ENERGY"
        val last = game.history.lastOrNull()
        label(R.id.event).text = if (last == null) "Choose an action."
            else "Day ${last.day}  /  ${last.actionName}\n${last.eventReport()}"
        val warning = buildList {
            if (game.unavailable != null) add("${game.unavailable} unavailable. Repeat it and you lose.")
            if (p.energy == WORK_ENERGY_COST) add("Working will use your last energy.")
            if (p.budget == INVEST_BUDGET_COST) add("Investing will use your last funds.")
        }
        label(R.id.warning).text = warning.joinToString("\n")
        label(R.id.warning).visibility = if (warning.isEmpty()) View.GONE else View.VISIBLE
        label(R.id.rest).text = "Rest +${minOf(REST_ENERGY_GAIN, MAX_ENERGY - p.energy)} energy"
        label(R.id.support).visibility = if (game.canSupport) View.VISIBLE else View.GONE
    }
}
