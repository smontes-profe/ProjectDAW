package projectdaw.model;

/**
 * Represents the playable mecha position independently of any UI framework.
 */
public class Mecha {

    private double x;
    private double y;
    private final double playAreaWidth;
    private final double playAreaHeight;

    public Mecha(double x, double y, double playAreaWidth, double playAreaHeight) {
        if (playAreaWidth <= 0 || playAreaHeight <= 0) {
            throw new IllegalArgumentException("The playable area must have positive dimensions");
        }

        this.playAreaWidth = playAreaWidth;
        this.playAreaHeight = playAreaHeight;
        this.x = clamp(x, 0, playAreaWidth);
        this.y = clamp(y, 0, playAreaHeight);
    }

    /**
     * Moves the mecha and keeps its position inside the playable area.
     */
    public void move(double deltaX, double deltaY) {
        x = clamp(x + deltaX, 0, playAreaWidth);
        y = clamp(y + deltaY, 0, playAreaHeight);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    private static double clamp(double value, double minimum, double maximum) {
        return Math.max(minimum, Math.min(value, maximum));
    }
}
