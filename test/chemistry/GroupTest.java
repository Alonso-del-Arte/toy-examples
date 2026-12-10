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

    @Test
    void testToString() {
        System.out.println("toString");
        Group[] groups = Group.values();
        int stop = groups.length;
        for (int i = 1; i < stop; i++) {
            Group group = groups[i];
            String expected = Integer.toString(i);
            String actual = group.toString();
            String message = "toString() for " + group.name();
            assertEquals(expected, actual, message);
        }
    }

}
