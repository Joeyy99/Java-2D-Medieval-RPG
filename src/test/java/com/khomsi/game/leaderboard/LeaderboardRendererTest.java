package com.khomsi.game.leaderboard;

import org.junit.jupiter.api.Test;

import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LeaderboardRendererTest {

    @Test
    void formatsTimeAsMinutesAndSeconds() {
        assertEquals("0:00", LeaderboardRenderer.formatTime(0));
        assertEquals("1:05", LeaderboardRenderer.formatTime(65));
        assertEquals("24:10", LeaderboardRenderer.formatTime(1450));
    }

    @Test
    void formatsTimeWithHoursWhenNeeded() {
        assertEquals("1:00:00", LeaderboardRenderer.formatTime(3600));
        assertEquals("2:03:04", LeaderboardRenderer.formatTime(7384));
    }

    @Test
    void drawsSomethingOnTheScreen() {
        ScoreTracker tracker = new ScoreTracker();
        tracker.reset(0);
        tracker.addKill();
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.recordRun(tracker, 2, 3, 95);

        BufferedImage image = new BufferedImage(960, 576, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = image.createGraphics();
        g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 20));
        LeaderboardRenderer.draw(g, leaderboard.getView());
        g.dispose();

        Set<Integer> colors = new HashSet<>();
        for (int x = 0; x < image.getWidth(); x += 3) {
            for (int y = 0; y < image.getHeight(); y += 3) {
                colors.add(image.getRGB(x, y));
            }
        }
        assertTrue(colors.size() > 5, "text, highlight and background must produce several colors");
    }
}
