package com.khomsi.game.leaderboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreTrackerTest {

    @Test
    void startsWithZeroScore() {
        ScoreTracker tracker = new ScoreTracker();
        assertEquals(0, tracker.calculateScore(1, 0));
    }

    @Test
    void eachKillGivesOneHundredPoints() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.addKill();
        tracker.addKill();
        assertEquals(2, tracker.getKills());
        assertEquals(200, tracker.calculateScore(1, 0));
    }

    @Test
    void firstPositionOnlySetsTheStartingTile() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.onPlayerMoved(10, 10);
        assertEquals(0, tracker.getTilesWalked());
    }

    @Test
    void onlyEnteringANewTileCountsAsWalking() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.onPlayerMoved(10, 10);
        tracker.onPlayerMoved(10, 10); // same tile: nothing
        tracker.onPlayerMoved(11, 10);
        tracker.onPlayerMoved(11, 10); // same tile again
        tracker.onPlayerMoved(11, 11);
        assertEquals(2, tracker.getTilesWalked());
    }

    @Test
    void walkingGivesOnePointEveryTenTiles() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.onPlayerMoved(0, 0);
        for (int i = 1; i <= 9; i++) {
            tracker.onPlayerMoved(i, 0);
        }
        assertEquals(0, tracker.calculateScore(1, 0)); // 9 tiles: not yet a point
        tracker.onPlayerMoved(10, 0);
        assertEquals(1, tracker.calculateScore(1, 0)); // 10 tiles
        for (int i = 11; i <= 30; i++) {
            tracker.onPlayerMoved(i, 0);
        }
        assertEquals(3, tracker.calculateScore(1, 0)); // 30 tiles
    }

    @Test
    void coinsAndLevelsAddPoints() {
        ScoreTracker tracker = new ScoreTracker();
        assertEquals(50, tracker.calculateScore(1, 5));   // 5 coins * 10
        assertEquals(300, tracker.calculateScore(4, 0));  // 3 levels gained * 100
    }

    @Test
    void combinesEverything() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.onPlayerMoved(0, 0);
        for (int i = 1; i <= 50; i++) {
            tracker.onPlayerMoved(i, 0);
        }
        tracker.addKill();
        tracker.addKill();
        tracker.addKill();
        // 3 kills * 100 + 50 tiles / 10 + 12 coins * 10 + 2 levels gained * 100
        assertEquals(300 + 5 + 120 + 200, tracker.calculateScore(3, 12));
    }

    @Test
    void resetStartsANewRun() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.addKill();
        tracker.onPlayerMoved(1, 1);
        tracker.onPlayerMoved(2, 1);
        tracker.reset(90);
        assertEquals(0, tracker.getKills());
        assertEquals(0, tracker.getTilesWalked());
        assertEquals(0, tracker.calculateScore(1, 0));
        assertEquals(30, tracker.getRunSeconds(120));
    }

    @Test
    void runSecondsNeverGoNegative() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.reset(500);
        assertEquals(0, tracker.getRunSeconds(100)); // the game timer was reset in the meantime
    }
}
