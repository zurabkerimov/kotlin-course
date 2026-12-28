package com.zurabkerimov.sevendays.game

import java.io.Serializable

const val TOTAL_DAYS = 7
const val READINESS_TARGET = 100
const val MAX_ENERGY = 10
const val WORK_ENERGY_COST = 4
const val WORK_READINESS_GAIN = 18
const val INVEST_BUDGET_COST = 30
const val INVEST_READINESS_GAIN = 12
const val REST_ENERGY_GAIN = 4
const val SUPPORT_FIRST_DAY = 3
const val ENERGY_SUPPORT_GAIN = 4
const val BUDGET_SUPPORT_GAIN = 20

class Player : Serializable {
    var budget: Int = 100
        private set
    var energy: Int = MAX_ENERGY
        private set
    var readiness: Int = 0
        private set

    fun work(): Boolean {
        if (energy < WORK_ENERGY_COST) return false
        energy -= WORK_ENERGY_COST
        readiness += WORK_READINESS_GAIN
        return true
    }

    fun invest(): Boolean {
        if (budget < INVEST_BUDGET_COST) return false
        budget -= INVEST_BUDGET_COST
        readiness += INVEST_READINESS_GAIN
        return true
    }

    fun rest() {
        energy = minOf(energy + REST_ENERGY_GAIN, MAX_ENERGY)
    }

    fun hasResources(): Boolean = energy > 0 && budget > 0

    fun changeReadiness(value: Int) {
        readiness += value
    }

    fun changeBudget(value: Int) {
        budget += value
    }

    fun changeEnergy(value: Int) {
        energy = minOf(MAX_ENERGY, energy + value)
    }
}
