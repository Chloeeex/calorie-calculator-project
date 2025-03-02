package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    User u1;

    @BeforeEach
    public void setUp() {
        u1 = new User("Kristen");
    }

    @Test
    public void testConstructor() {
        assertEquals("Kristen", u1.getName());
        assertEquals(0.0, u1.getWeight());
        assertEquals(0.0, u1.getHeight());
        assertEquals(0, u1.getAge());
    }

    @Test
    public void testSetWeight() {
        u1.setWeight(55);
        assertEquals(55, u1.getWeight());
    }

    @Test
    public void testSetHeight() {
        u1.setHeight(168);
        assertEquals(168, u1.getHeight());
    }

    @Test
    public void testSetAge() {
        u1.setAge(21);
        assertEquals(21, u1.getAge());
    }

    @Test
    public void testCompareUsersDifferentByName() {
        User u2 = new User("Chloe");
        assertFalse(u1.compareUsers(u2));
    }

    @Test
    public void testCompareUsersDifferentByWeight() {
        u1.setWeight(55);
        u1.setHeight(168);
        u1.setAge(21);
        User u2 = new User("Kristen");
        u2.setWeight(54);
        u2.setHeight(168);
        u2.setAge(21);
        assertFalse(u1.compareUsers(u2));
    }

    @Test
    public void testCompareUsersDifferentByHeight() {
        u1.setWeight(55);
        u1.setHeight(168);
        u1.setAge(21);
        User u2 = new User("Kristen");
        u2.setWeight(55);
        u2.setHeight(167);
        u2.setAge(21);
        assertFalse(u1.compareUsers(u2));
    }

    @Test
    public void testCompareUsersDifferentByAge() {
        u1.setWeight(55);
        u1.setHeight(168);
        u1.setAge(21);
        User u2 = new User("Kristen");
        u2.setWeight(55);
        u2.setHeight(168);
        u2.setAge(20);
        assertFalse(u1.compareUsers(u2));
    }

    @Test
    public void testCompareUsersSame() {
        u1.setWeight(55);
        u1.setHeight(168);
        u1.setAge(21);
        User u2 = new User("Kristen");
        u2.setWeight(55);
        u2.setHeight(168);
        u2.setAge(21);
        assertTrue(u1.compareUsers(u2));
    }

}
