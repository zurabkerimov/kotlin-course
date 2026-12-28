package com.zurabkerimov.sevendays.game

import java.io.Serializable

abstract class Event(val name: String) : Serializable {
    abstract fun effect(player: Player)
}

class FixedEffect(
    name: String,
    private val readinessDelta: Int = 0,
    private val budgetDelta: Int = 0,
    private val energyDelta: Int = 0,
) : Event(name) {
    override fun effect(player: Player) {
        player.changeReadiness(readinessDelta)
        player.changeBudget(budgetDelta)
        player.changeEnergy(energyDelta)
    }
}

class ConditionalEffect(
    name: String,
    private val successReadinessDelta: Int = 0,
    private val successBudgetDelta: Int = 0,
    private val successEnergyDelta: Int = 0,
    private val requiredReadiness: Int? = null,
    private val requiredBudget: Int? = null,
    private val requiredEnergy: Int? = null,
    private val failureReadinessDelta: Int = 0,
    private val failureBudgetDelta: Int = 0,
) : Event(name) {
    override fun effect(player: Player) {
        val requirementsMet = (requiredReadiness == null || player.readiness >= requiredReadiness) &&
            (requiredBudget == null || player.budget >= requiredBudget) &&
            (requiredEnergy == null || player.energy >= requiredEnergy)

        if (requirementsMet) {
            player.changeReadiness(successReadinessDelta)
            player.changeBudget(successBudgetDelta)
            player.changeEnergy(successEnergyDelta)
        } else {
            player.changeReadiness(failureReadinessDelta)
            player.changeBudget(failureBudgetDelta)
        }
    }
}

fun gameEvents() = mutableListOf<Event>(
    FixedEffect("Fleet Volunteers Answer the Call", readinessDelta = 6),
    FixedEffect("Engineers Share Shield Designs", readinessDelta = 8),
    FixedEffect("Coastal Relay Goes Dark", readinessDelta = -10),
    FixedEffect("Supply Cache Raided", budgetDelta = -10, readinessDelta = -5),
    FixedEffect("Field Medics Volunteer", readinessDelta = 5),
    FixedEffect("Fuel Convoy Arrives", budgetDelta = 20),
    FixedEffect("Crew Disables an Enemy Beacon", energyDelta = -1, readinessDelta = 6),
    FixedEffect("Defense Drill Pays Off", readinessDelta = 10),
    ConditionalEffect(
        "Rescue of a Stranded Patrol",
        requiredEnergy = 6,
        successEnergyDelta = -2,
        successReadinessDelta = 12,
        failureReadinessDelta = -4,
    ),
    ConditionalEffect(
        "Offer from Defense Contractors",
        requiredBudget = 40,
        successBudgetDelta = -20,
        successReadinessDelta = 15,
        failureReadinessDelta = -5,
    ),
    ConditionalEffect(
        "Emergency at the Minefield",
        requiredEnergy = 5,
        successEnergyDelta = -2,
        successReadinessDelta = 8,
        failureBudgetDelta = -15,
        failureReadinessDelta = -8,
    ),
    ConditionalEffect(
        "Regional Defense Pact",
        requiredReadiness = 50,
        successBudgetDelta = -10,
        successReadinessDelta = 15,
        failureReadinessDelta = -8,
    ),
    ConditionalEffect(
        "Evacuation of the Observatory",
        requiredEnergy = 6,
        successEnergyDelta = -1,
        successReadinessDelta = 8,
        failureReadinessDelta = -5,
    ),
    ConditionalEffect(
        "Cargo Pilots Offer Their Services",
        requiredBudget = 40,
        successBudgetDelta = -20,
        successReadinessDelta = 12,
        failureReadinessDelta = -4,
    ),
    ConditionalEffect(
        "Distress Signal from a Research Station",
        requiredEnergy = 5,
        successEnergyDelta = -2,
        successReadinessDelta = 8,
        failureBudgetDelta = -10,
        failureReadinessDelta = -5,
    ),
    ConditionalEffect(
        "Raid on an Enemy Depot",
        requiredReadiness = 60,
        successEnergyDelta = -2,
        successReadinessDelta = 15,
        failureBudgetDelta = -15,
        failureReadinessDelta = -10,
    ),
)
