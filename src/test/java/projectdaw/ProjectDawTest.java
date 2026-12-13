package projectdaw;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProjectDawTest {

    @Test
    void testStackLoadsWithJunitAndAssertJ() {
        assertThat("ProjectDAW").isEqualTo("ProjectDAW");
    }
}
