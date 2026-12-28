package com.zurabkerimov.sevendays

import com.zurabkerimov.sevendays.game.*
import org.junit.Assert.*
import org.junit.Test

class GameTest {
    private fun mission(gain: Int = 0) = Game(MutableList(7) { FixedEffect("Event $it", gain) })

    @Test fun victoryRequiresSevenTurns() {
        val game = mission(20)
        repeat(6) { game.play(Action.Rest) }
        assertFalse(game.finished)
        game.play(Action.Rest)
        assertTrue(game.won)
        game.play(Action.Work)
        assertEquals(7, game.history.size)
    }

    @Test fun lowReadinessLoses() {
        val game = mission()
        repeat(7) { game.play(Action.Rest) }
        assertTrue(game.finished)
        assertFalse(game.won)
    }

    @Test fun supportIsLimitedAndDoesNotAdvanceTime() {
        val game = mission()
        game.support(false)
        assertFalse(game.supportUsed)
        repeat(2) { game.play(Action.Rest) }
        game.support(true)
        assertFalse(game.supportUsed)
        game.support(false)
        game.support(false)
        assertEquals(120, game.player.budget)
        assertEquals(3, game.day)
        assertFalse(game.canSupport)
    }

    @Test fun repeatUnavailableActionLoses() {
        val game = mission()
        repeat(3) { game.play(Action.Work) }
        assertFalse(game.finished)
        assertEquals(3, game.day)
        game.play(Action.Work)
        assertTrue(game.finished)
        assertFalse(game.won)
    }

    @Test fun supportResetsWarningAndPreservesCosts() {
        val game = mission()
        repeat(3) { game.play(Action.Work) }
        game.openSupport()
        assertNull(game.unavailable)
        game.support(true)
        game.play(Action.Work)
        assertEquals(2, game.player.energy)
        assertEquals(12, game.history.sumOf { it.energySpent() })
    }

    @Test fun zeroEnergySkipsEvent() {
        val game = Game(mutableListOf(FixedEffect("Loss", energyDelta = -2), FixedEffect("Quiet")))
        repeat(3) { game.play(Action.Work) }
        assertTrue(game.finished)
        assertNull(game.history.last().eventName)
    }

    @Test fun deckHasSixteenDistinctEvents() {
        assertEquals(16, gameEvents().map { it.name }.distinct().size)
        val game = Game()
        repeat(7) { game.play(Action.Rest) }
        assertEquals(7, game.history.map { it.eventName }.distinct().size)
    }
}
