package com.zurabkerimov.sevendays.game

import java.io.Serializable

enum class Action { Work, Invest, Rest }

class Game(private val events: MutableList<Event> = gameEvents().apply { shuffle() }) : Serializable {
    val player = Player()
    val history = mutableListOf<HistoryPlayer>()
    val day get() = minOf(history.size + 1, TOTAL_DAYS)
    var supportUsed = false
        private set
    var unavailable: Action? = null
        private set
    private var repeated = false
    val finished get() = repeated || !player.hasResources() || history.size == TOTAL_DAYS
    val won get() = !repeated && player.hasResources() &&
        history.size == TOTAL_DAYS && player.readiness >= READINESS_TARGET
    val canSupport get() = !finished && day >= SUPPORT_FIRST_DAY && !supportUsed
    val energyGain get() = minOf(ENERGY_SUPPORT_GAIN, MAX_ENERGY - player.energy)

    fun openSupport() {
        if (canSupport) unavailable = null
    }

    fun support(energy: Boolean) {
        if (!canSupport || (energy && energyGain == 0)) return
        if (energy) player.changeEnergy(energyGain) else player.changeBudget(BUDGET_SUPPORT_GAIN)
        supportUsed = true
        unavailable = null
    }

    fun play(action: Action) {
        if (finished) return
        val previous = history.lastOrNull()
        val before = player.readiness
        val success = when (action) {
            Action.Work -> player.work()
            Action.Invest -> player.invest()
            Action.Rest -> {
                player.rest()
                true
            }
        }
        if (!success) {
            repeated = unavailable == action
            unavailable = action
            return
        }
        unavailable = null
        val readiness = player.readiness
        val energy = player.energy
        val budget = player.budget
        val event = if (player.hasResources()) events.removeAt(0) else null
        event?.effect(player)
        history.add(HistoryPlayer(
            day, action.name, event?.name,
            before, readiness, player.readiness,
            previous?.budgetAtEnd ?: 100, budget, player.budget,
            previous?.energyAtEnd ?: MAX_ENERGY, energy, player.energy
        ))
    }

    fun outcome() = when {
        repeated -> "The same unavailable action was attempted twice."
        player.energy <= 0 && player.budget <= 0 -> "Energy and budget ran out."
        player.energy <= 0 -> "The crew ran out of energy."
        player.budget <= 0 -> "The colony ran out of funds."
        won -> "The colony is ready to repel the invasion."
        else -> "The fleet arrived before the colony was ready."
    }
}
