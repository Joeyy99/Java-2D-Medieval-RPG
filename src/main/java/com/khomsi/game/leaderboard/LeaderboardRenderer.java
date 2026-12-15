package com.khomsi.game.leaderboard;

import com.khomsi.game.main.GameManager;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.util.List;

/**
 * Draws the leaderboard screen that is shown when the player dies.
 * It only draws: all the data comes from {@link Leaderboard.View}.
 */
public final class LeaderboardRenderer {

    private static final int MAX_ROWS = 10;
    private static final int ROW_HEIGHT = 28;
    private static final Color BACKGROUND = new Color(0, 0, 0.1F);
    private static final Color HIGHLIGHT = new Color(255, 215, 0, 70);
    private static final Color GOLD = new Color(255, 215, 0);

    // Column positions (right edge for numbers, left edge for names)
    private static final int COL_RANK_RIGHT = 150;
    private static final int COL_NAME_LEFT = 180;
    private static final int COL_LEVEL_RIGHT = 500;
    private static final int COL_KILLS_RIGHT = 610;
    private static final int COL_TIME_RIGHT = 730;
    private static final int COL_SCORE_RIGHT = 850;

    private LeaderboardRenderer() {
    }

    public static void draw(Graphics2D g, Leaderboard.View view) {
        Font baseFont = g.getFont();
        g.setColor(BACKGROUND);
        g.fillRect(0, 0, GameManager.SCREEN_WIDTH, GameManager.SCREEN_HEIGHT);

        drawTitle(g, baseFont);
        g.setFont(baseFont.deriveFont(Font.PLAIN, 20F));
        drawText(g, "Sorted with: " + view.algorithmName(), COL_RANK_RIGHT - 70, 100, Color.WHITE);

        drawHeader(g, baseFont, 134);
        drawRows(g, baseFont, view);
        drawFooter(g, baseFont, view);
    }

    private static void drawTitle(Graphics2D g, Font baseFont) {
        g.setFont(baseFont.deriveFont(Font.BOLD, 52F));
        String title = "LEADERBOARD";
        int x = (GameManager.SCREEN_WIDTH - g.getFontMetrics().stringWidth(title)) / 2;
        drawText(g, title, x, 66, GOLD);
    }

    private static void drawHeader(Graphics2D g, Font baseFont, int y) {
        g.setFont(baseFont.deriveFont(Font.PLAIN, 22F));
        Color header = new Color(170, 190, 255);
        drawRight(g, "#", COL_RANK_RIGHT, y, header);
        drawText(g, "Player", COL_NAME_LEFT, y, header);
        drawRight(g, "Lvl", COL_LEVEL_RIGHT, y, header);
        drawRight(g, "Kills", COL_KILLS_RIGHT, y, header);
        drawRight(g, "Time", COL_TIME_RIGHT, y, header);
        drawRight(g, "Score", COL_SCORE_RIGHT, y, header);
        g.setColor(header);
        g.drawLine(COL_RANK_RIGHT - 70, y + 8, COL_SCORE_RIGHT + 20, y + 8);
    }

    private static void drawRows(Graphics2D g, Font baseFont, Leaderboard.View view) {
        g.setFont(baseFont.deriveFont(Font.PLAIN, 22F));
        List<LeaderboardEntry> entries = view.entries();
        int y = 166;
        int shown = Math.min(MAX_ROWS, entries.size());
        for (int i = 0; i < shown; i++) {
            drawRow(g, entries.get(i), i + 1, y, view.latestRunId());
            y += ROW_HEIGHT;
        }
        // If the player is below the top 10, show the player's row after a separator
        if (view.playerRank() > MAX_ROWS) {
            drawText(g, "...", COL_NAME_LEFT, y - 4, Color.LIGHT_GRAY);
            drawRow(g, entries.get(view.playerRank() - 1), view.playerRank(), y + ROW_HEIGHT - 8, view.latestRunId());
        }
    }

    private static void drawRow(Graphics2D g, LeaderboardEntry entry, int rank, int y, int latestRunId) {
        boolean isLatestRun = entry.runId() == latestRunId && entry.runId() != 0;
        if (isLatestRun) {
            g.setColor(HIGHLIGHT);
            g.fillRoundRect(COL_RANK_RIGHT - 70, y - 21, COL_SCORE_RIGHT - COL_RANK_RIGHT + 90, ROW_HEIGHT - 2, 10, 10);
        }
        Color color = isLatestRun ? GOLD : Color.WHITE;
        drawRight(g, String.valueOf(rank), COL_RANK_RIGHT, y, color);
        drawText(g, entry.name(), COL_NAME_LEFT, y, color);
        drawRight(g, String.valueOf(entry.level()), COL_LEVEL_RIGHT, y, color);
        drawRight(g, String.valueOf(entry.kills()), COL_KILLS_RIGHT, y, color);
        drawRight(g, formatTime(entry.playSeconds()), COL_TIME_RIGHT, y, color);
        drawRight(g, String.valueOf(entry.score()), COL_SCORE_RIGHT, y, color);
    }

    private static void drawFooter(Graphics2D g, Font baseFont, Leaderboard.View view) {
        g.setFont(baseFont.deriveFont(Font.PLAIN, 22F));
        int y = 478;
        drawText(g, "Your rank: #" + view.playerRank() + " of " + view.entries().size(), COL_RANK_RIGHT - 70, y, GOLD);
        y += 26;
        g.setFont(baseFont.deriveFont(Font.PLAIN, 19F));
        drawText(g, "Binary Search: " + view.binaryComparisons() + " cmp    Linear Search: "
                + view.linearComparisons() + " cmp", COL_RANK_RIGHT - 70, y, Color.WHITE);
        y += 24;
        drawText(g, "Sort: " + view.sortComparisons() + " cmp, " + view.sortSwaps() + " swp, "
                + view.sortMoves() + " mov", COL_RANK_RIGHT - 70, y, Color.WHITE);
        y += 24;
        drawText(g, "[T] change algorithm      [Enter] continue", COL_RANK_RIGHT - 70, y, new Color(170, 190, 255));
    }

    /** Formats seconds as m:ss, or h:mm:ss when it is one hour or more. */
    static String formatTime(long totalSeconds) {
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        }
        return String.format("%d:%02d", minutes, seconds);
    }

    private static void drawText(Graphics2D g, String text, int x, int y, Color color) {
        g.setColor(Color.BLACK);
        g.drawString(text, x + 2, y + 2); // simple shadow
        g.setColor(color);
        g.drawString(text, x, y);
    }

    private static void drawRight(Graphics2D g, String text, int rightX, int y, Color color) {
        FontMetrics metrics = g.getFontMetrics();
        drawText(g, text, rightX - metrics.stringWidth(text), y, color);
    }
}
