import javafx.animation.FadeTransition;
import javafx.animation.Interpolator;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.awt.*;
import java.util.prefs.Preferences;

public class ColorPreferences {
    private static final Preferences prefs = Preferences.userRoot().node("SRepresentor");

    public static void saveColor(String colorName) {
        prefs.put("color", colorName);
    }

    public static void saveBackColor(Color color) {
        int r = (int) Math.round(color.getRed() * 255);
        int g = (int) Math.round(color.getGreen() * 255);
        int b = (int) Math.round(color.getBlue() * 255);
        prefs.put("backColor", r + "," + g + "," + b);
    }


    public static String loadColor() {
        return prefs.get("color", "blue"); // "blue" par défaut
    }

    public static String loadBackColor() {
        return prefs.get("backColor", "white"); // "blue" par défaut
    }
}
