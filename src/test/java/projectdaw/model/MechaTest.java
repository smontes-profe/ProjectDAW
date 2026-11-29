package projectdaw.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MechaTest {

    @Test
    void startsAtTheRequestedPosition() {
        Mecha mecha = new Mecha(20, 30, 800, 600);

        assertThat(mecha.getX()).isEqualTo(20);
        assertThat(mecha.getY()).isEqualTo(30);
    }

    @Test
    void movesInsideThePlayableArea() {
        Mecha mecha = new Mecha(100, 100, 800, 600);

        mecha.move(25, -40);

        assertThat(mecha.getX()).isEqualTo(125);
        assertThat(mecha.getY()).isEqualTo(60);
    }

    @Test
    void supportsCombinedHorizontalAndVerticalMovement() {
        Mecha mecha = new Mecha(100, 100, 800, 600);

        mecha.move(8, -8);

        assertThat(mecha.getX()).isEqualTo(108);
        assertThat(mecha.getY()).isEqualTo(92);
    }

    @Test
    void clampsMovementAtEveryBoundary() {
        Mecha mecha = new Mecha(100, 100, 800, 600);

        mecha.move(-200, -200);
        assertThat(mecha.getX()).isZero();
        assertThat(mecha.getY()).isZero();

        mecha.move(1000, 1000);
        assertThat(mecha.getX()).isEqualTo(800);
        assertThat(mecha.getY()).isEqualTo(600);
    }

    @Test
    void rejectsAPlayableAreaWithNonPositiveDimensions() {
        assertThatThrownBy(() -> new Mecha(0, 0, 0, 600))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Mecha(0, 0, 800, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
