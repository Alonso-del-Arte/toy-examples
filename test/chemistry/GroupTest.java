package chemistry;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GroupTest {

    @Test
    void testToStringTransitionGroup() {
        String expected = "_";
        String actual = Group.INNER_TRANSITION.toString();
        assertEquals(expected, actual);
    }

}
