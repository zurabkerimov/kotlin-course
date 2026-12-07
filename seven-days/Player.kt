package sevendays

private const val TOTAL_DAYS = 7
private const val READINESS_TARGET = 100
private const val MAX_ENERGY = 10
private const val WORK_ENERGY_COST = 4
private const val WORK_READINESS_GAIN = 18
private const val INVEST_BUDGET_COST = 30
private const val INVEST_READINESS_GAIN = 12
private const val REST_ENERGY_GAIN = 4
private const val SUPPORT_FIRST_DAY = 3
private const val ENERGY_SUPPORT_GAIN = 4
private const val BUDGET_SUPPORT_GAIN = 20
private var supportReceived = false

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
) {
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

class Player {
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

private enum class MenuResult(val actionName: String? = null) {
    WORK("Work"),
    INVEST("Invest"),
    REST("Rest"),
    DEFEAT,
}

private fun canRequestSupport(day: Int): Boolean = day >= SUPPORT_FIRST_DAY && !supportReceived

private fun supportMenu(player: Player): Boolean {
    val energyGain = minOf(ENERGY_SUPPORT_GAIN, MAX_ENERGY - player.energy)
    println("\n--- Allied support ---")
    println("Budget: ${player.budget} | Energy: ${player.energy}/$MAX_ENERGY")
    println("Support is available once per game and does not use a day.")
    println("After receiving support, choose an action for the same day.")
    println("1. Request budget support  (+$BUDGET_SUPPORT_GAIN budget)")
    if (energyGain == 0) {
        println("2. Request energy support  (unavailable: energy is full)")
    } else {
        println("2. Request energy support  (+$energyGain energy)")
    }
    println("0. Back")
    while (true) {
        print("Choose 1, 2, or 0: ")
        val input = readlnOrNull() ?: return false
        when (input.trim().toIntOrNull()) {
            1 -> {
                player.changeBudget(BUDGET_SUPPORT_GAIN)
                supportReceived = true
                return true
            }
            2 -> {
                if (energyGain == 0) {
                    println("Energy is already full. Choose budget support or go back.")
                } else {
                    player.changeEnergy(energyGain)
                    supportReceived = true
                    return true
                }
            }
            0 -> return true
            else -> println("Enter a number from the menu.")
        }
    }
}

private fun printActions(player: Player, supportAvailable: Boolean) {
    println("Readiness: ${player.readiness}/$READINESS_TARGET | Budget: ${player.budget} | Energy: ${player.energy}/$MAX_ENERGY")
    val restGain = minOf(REST_ENERGY_GAIN, MAX_ENERGY - player.energy)
    println("1. Work    (-$WORK_ENERGY_COST energy, +$WORK_READINESS_GAIN readiness)")
    println("2. Invest  (-$INVEST_BUDGET_COST budget, +$INVEST_READINESS_GAIN readiness)")
    println("3. Rest    (+$restGain energy)")
    if (supportAvailable) {
        println("4. Request support")
    }
    if (player.energy == WORK_ENERGY_COST) {
        println("Warning: Working now will use your last energy.")
    }
    if (player.budget == INVEST_BUDGET_COST) {
        println("Warning: Investing now will use your entire budget.")
    }
}

private fun showMenu(player: Player, day: Int): MenuResult? {
    println("\n--- Day $day of $TOTAL_DAYS ---")
    if (day == SUPPORT_FIRST_DAY && canRequestSupport(day)) {
        println("You can now request support from the allied fleet.")
        println("It is available once and does not use a day.")
    }
    printActions(player, canRequestSupport(day))

    var lastUnavailableAction: MenuResult? = null
    while (true) {
        val supportAvailable = canRequestSupport(day)
        print(if (supportAvailable) "Choose 1, 2, 3, or 4: " else "Choose 1, 2, or 3: ")
        val input = readlnOrNull() ?: return null
        val unavailableAction = when (input.trim().toIntOrNull()) {
            1 -> {
                if (player.work()) return MenuResult.WORK
                println("You need at least $WORK_ENERGY_COST energy to work.")
                MenuResult.WORK
            }
            2 -> {
                if (player.invest()) return MenuResult.INVEST
                println("You need at least $INVEST_BUDGET_COST budget to invest.")
                MenuResult.INVEST
            }
            3 -> {
                player.rest()
                return MenuResult.REST
            }
            4 -> {
                if (supportAvailable) {
                    if (!supportMenu(player)) return null
                    println()
                    printActions(player, canRequestSupport(day))
                } else {
                    println("Support is not available.")
                }
                null
            }
            else -> {
                println("Enter a number from the menu.")
                null
            }
        }
        if (unavailableAction != null) {
            if (unavailableAction == lastUnavailableAction) return MenuResult.DEFEAT
            println("Choose another action. Repeating this unavailable action will end the mission.")
        }
        lastUnavailableAction = unavailableAction
    }
}

private fun signed(value: Int): String = if (value > 0) "+$value" else value.toString()

private fun showResults(player: Player, history: List<HistoryPlayer>, repeatedUnavailableAction: Boolean = false) {
    println("\n=== Mission report ===")
    println(when {
        repeatedUnavailableAction -> "Defeat. You tried the same unavailable action twice in a row."
        player.energy <= 0 && player.budget <= 0 -> "Defeat. The colony ran out of energy and budget."
        player.energy <= 0 -> "Defeat. The crew ran out of energy."
        player.budget <= 0 -> "Defeat. The colony ran out of funds."
        player.readiness >= READINESS_TARGET -> "Victory! The colony is ready to repel the invasion."
        else -> "Defeat. The invasion began before the colony was ready."
    })
    println("Final readiness: ${player.readiness}/$READINESS_TARGET | Budget: ${player.budget} | Energy: ${player.energy}")

    println("\nDay-by-day history")
    for (record in history) {
        val eventText = record.eventName ?: "No event"
        println("Day ${record.day} | ${record.actionName} | $eventText | Readiness ${signed(record.readinessChange())}")
        if (record.comment != null) {
            println("  ${record.comment}")
        }
    }

    val rankedDays = history.sortedBy { it.readinessChange() }
    val best = rankedDays.lastOrNull()
    val worst = rankedDays.firstOrNull()
    if (best != null && worst != null) {
        println("\nBest day: Day ${best.day} (${signed(best.readinessChange())} readiness)")
        println("Worst day: Day ${worst.day} (${signed(worst.readinessChange())} readiness)")
    }
    val setbacks = history.filter { it.readinessAtEnd < it.readinessAfterAction }
    if (setbacks.isNotEmpty()) {
        println("Days with readiness lost to events: ${setbacks.joinToString { it.day.toString() }}")
    }
    println("Total spent: ${history.sumOf { it.budgetSpent() }} budget, ${history.sumOf { it.energySpent() }} energy")
}

abstract class Event(val name: String) {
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

fun main() {
    val player = Player()
    val events = mutableListOf(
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
    val history = mutableListOf<HistoryPlayer>()

    println("=== Seven Days to the Invasion ===")
    println("An enemy fleet is approaching. You have $TOTAL_DAYS days to prepare the colony.")
    println("Reach at least $READINESS_TARGET readiness by the end of day $TOTAL_DAYS.")
    println("If energy or budget runs out, the mission fails immediately.")
    println("Trying the same unavailable action twice in a row also causes defeat.")

    for (day in 1..TOTAL_DAYS) {
        val readinessBefore = player.readiness
        val budgetBefore = player.budget
        val energyBefore = player.energy
        val menuResult = showMenu(player, day)
        if (menuResult == null) {
            println("\nGame ended: no more input.")
            return
        }
        val actionName = menuResult.actionName
        if (actionName == null) {
            showResults(player, history, repeatedUnavailableAction = true)
            return
        }

        val readinessAfterAction = player.readiness
        val budgetAfterAction = player.budget
        val energyAfterAction = player.energy
        val event = if (player.hasResources()) events.random() else null
        if (event != null) {
            event.effect(player)
            events.remove(event)
            println("Event: ${event.name}")
            println("  Changes: ${signed(player.readiness - readinessAfterAction)} readiness, " +
                "${signed(player.budget - budgetAfterAction)} budget, " +
                "${signed(player.energy - energyAfterAction)} energy")
        }

        history.add(HistoryPlayer(
            day = day,
            actionName = actionName,
            eventName = event?.name,
            readinessBefore = readinessBefore,
            readinessAfterAction = readinessAfterAction,
            readinessAtEnd = player.readiness,
            budgetBefore = budgetBefore,
            budgetAfterAction = budgetAfterAction,
            budgetAtEnd = player.budget,
            energyBefore = energyBefore,
            energyAfterAction = energyAfterAction,
            energyAtEnd = player.energy,
            comment = if (event == null) "A resource ran out before an event could occur." else null,
        ))
        if (!player.hasResources()) break
    }

    showResults(player, history)
}
