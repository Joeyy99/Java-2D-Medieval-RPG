package com.khomsi.game.leaderboard;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LeaderboardDataTest {

    @Test
    void hasTenFictionalPlayersWithUniqueNames() {
        List<LeaderboardEntry> players = LeaderboardData.fictionalPlayers();
        assertEquals(10, players.size());
        Set<String> names = new HashSet<>();
        for (LeaderboardEntry player : players) {
            names.add(player.name());
            assertEquals(0, player.runId());
        }
        assertEquals(10, names.size());
    }

    @Test
    void fictionalPlayersAreNotAlreadySorted() {
        List<LeaderboardEntry> players = LeaderboardData.fictionalPlayers();
        boolean sorted = true;
        for (int i = 1; i < players.size(); i++) {
            if (LeaderboardComparators.byScoreDescending().compare(players.get(i - 1), players.get(i)) > 0) {
                sorted = false;
            }
        }
        assertFalse(sorted, "the list must be unsorted so the algorithms have work to do");
    }

    @Test
    void scoresStayInARangeThatAShortRunCanReach() {
        for (LeaderboardEntry player : LeaderboardData.fictionalPlayers()) {
            assertTrue(player.score() >= 100 && player.score() <= 3000);
        }
    }
}
