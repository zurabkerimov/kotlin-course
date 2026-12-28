package com.zurabkerimov.sevendays.game

import java.io.Serializable

data class HistoryPlayer(
    val day: Int,
    val actionName: String,
    val eventName: String?,
    val readinessBefore: Int,
    val readinessAfterAction: Int,
    val readinessAtEnd: Int,
    val budgetBefore: Int,
    val budgetAfterAction: Int,
    val budgetAtEnd: Int,
    val energyBefore: Int,
    val energyAfterAction: Int,
    val energyAtEnd: Int,
    val comment: String? = null,
) : Serializable {
    fun readinessChange(): Int = readinessAtEnd - readinessBefore

    private fun spent(before: Int, after: Int): Int {
        return if (after < before) before - after else 0
    }

    fun budgetSpent(): Int {
        val actionCost = if (actionName == "Invest") INVEST_BUDGET_COST else 0
        return actionCost +
            spent(budgetAfterAction, budgetAtEnd)
    }

    fun energySpent(): Int {
        val actionCost = if (actionName == "Work") WORK_ENERGY_COST else 0
        return actionCost +
            spent(energyAfterAction, energyAtEnd)
    }
}
