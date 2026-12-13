package projectdaw.model;

/**
 * Represents the playable mecha position independently of any UI framework.
 */
public class Mecha {

    /** Horizontal position within the playable area. */
    private double x;
    /** Vertical position within the playable area. */
    private double y;
    /** Maximum horizontal position. */
    private final double playAreaWidth;
    /** Maximum vertical position. */
    private final double playAreaHeight;

    /**
     * Creates a mecha with its initial position clamped to the playable area.
     *
     * @param initialX initial horizontal position
     * @param initialY initial vertical position
     * @param width positive playable width
     * @param height positive playable height
     */
    public Mecha(final double initialX, final double initialY,
            final double width, final double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    "The playable area must have positive dimensions");
        }

        this.playAreaWidth = width;
        this.playAreaHeight = height;
        this.x = clamp(initialX, 0, width);
        this.y = clamp(initialY, 0, height);
    }

    /**
     * Moves the mecha and keeps its position inside the playable area.
     *
     * @param deltaX horizontal displacement
     * @param deltaY vertical displacement
     */
    public void move(final double deltaX, final double deltaY) {
        x = clamp(x + deltaX, 0, playAreaWidth);
        y = clamp(y + deltaY, 0, playAreaHeight);
    }

    /**
     * Returns the horizontal position within the playable area.
     *
     * @return horizontal position
     */
    public double getX() {
        return x;
    }

    /**
     * Returns the vertical position within the playable area.
     *
     * @return vertical position
     */
    public double getY() {
        return y;
    }

    private static double clamp(final double value, final double minimum,
            final double maximum) {
        return Math.max(minimum, Math.min(value, maximum));
    }
}
