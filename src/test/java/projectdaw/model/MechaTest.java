package projectdaw.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MechaTest {

    @Test
    void startsAtTheRequestedPosition() {
        final int startX = 20;
        final int startY = 30;
        final int width = 800;
        final int height = 600;
        Mecha mecha = new Mecha(startX, startY, width, height);

        assertThat(mecha.getX()).isEqualTo(startX);
        assertThat(mecha.getY()).isEqualTo(startY);
    }

    @Test
    void movesInsideThePlayableArea() {
        final int start = 100;
        final int width = 800;
        final int height = 600;
        final int deltaX = 25;
        final int deltaY = -40;
        final int expectedX = 125;
        final int expectedY = 60;
        Mecha mecha = new Mecha(start, start, width, height);

        mecha.move(deltaX, deltaY);

        assertThat(mecha.getX()).isEqualTo(expectedX);
        assertThat(mecha.getY()).isEqualTo(expectedY);
    }

    @Test
    void supportsCombinedHorizontalAndVerticalMovement() {
        final int start = 100;
        final int width = 800;
        final int height = 600;
        final int deltaX = 8;
        final int deltaY = -8;
        final int expectedX = 108;
        final int expectedY = 92;
        Mecha mecha = new Mecha(start, start, width, height);

        mecha.move(deltaX, deltaY);

        assertThat(mecha.getX()).isEqualTo(expectedX);
        assertThat(mecha.getY()).isEqualTo(expectedY);
    }

    @Test
    void clampsMovementAtEveryBoundary() {
        final int start = 100;
        final int width = 800;
        final int height = 600;
        final int negativeMovement = -200;
        final int positiveMovement = 1000;
        Mecha mecha = new Mecha(start, start, width, height);

        mecha.move(negativeMovement, negativeMovement);
        assertThat(mecha.getX()).isZero();
        assertThat(mecha.getY()).isZero();

        mecha.move(positiveMovement, positiveMovement);
        assertThat(mecha.getX()).isEqualTo(width);
        assertThat(mecha.getY()).isEqualTo(height);
    }

    @Test
    void rejectsAPlayableAreaWithNonPositiveDimensions() {
        final int width = 800;
        final int height = 600;
        assertThatThrownBy(() -> new Mecha(0, 0, 0, height))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Mecha(0, 0, width, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
