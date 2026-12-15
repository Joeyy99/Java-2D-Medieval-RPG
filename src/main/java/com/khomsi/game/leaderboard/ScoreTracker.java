package com.khomsi.game.leaderboard;

/**
 * Counts what the player does during one run (kills and tiles walked) and turns it into a score.
 * It does not depend on the game classes: the game only calls its small methods.
 *
 * <p>Score = kills * 100 + tiles walked / 10 + coins * 10 + (level - 1) * 100
 * Kills are what matters in a short run; walking only adds a few points (1 point every 10 tiles).
 */
public class ScoreTracker {

    public static final int POINTS_PER_KILL = 100;
    public static final int TILES_PER_POINT = 10;
    public static final int POINTS_PER_COIN = 10;
    public static final int POINTS_PER_LEVEL_GAINED = 100;

    private int kills;
    private int tilesWalked;
    private int lastCol = -1;
    private int lastRow = -1;
    private long runStartSeconds;

    /** Starts a new run. Receives the current play time so the run time can be measured from here. */
    public void reset(long playSecondsNow) {
        kills = 0;
        tilesWalked = 0;
        lastCol = -1;
        lastRow = -1;
        runStartSeconds = playSecondsNow;
    }

    /** Call once every time the player kills an enemy. */
    public void addKill() {
        kills++;
    }

    /**
     * Call every time the player moves. A tile is counted only when the player enters a
     * different tile than the last one seen (the very first call just remembers the position).
     */
    public void onPlayerMoved(int col, int row) {
        if (lastCol == -1 && lastRow == -1) {
            lastCol = col;
            lastRow = row;
            return;
        }
        if (col != lastCol || row != lastRow) {
            tilesWalked++;
            lastCol = col;
            lastRow = row;
        }
    }

    public int getKills() {
        return kills;
    }

    public int getTilesWalked() {
        return tilesWalked;
    }

    public int calculateScore(int level, int coins) {
        return kills * POINTS_PER_KILL
                + tilesWalked / TILES_PER_POINT
                + coins * POINTS_PER_COIN
                + Math.max(0, level - 1) * POINTS_PER_LEVEL_GAINED;
    }

    /** Seconds played since the run started (never negative). */
    public long getRunSeconds(long playSecondsNow) {
        return Math.max(0, playSecondsNow - runStartSeconds);
    }
}
