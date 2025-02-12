package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    User u1;

    @BeforeEach
    public void setUp() {
        u1 = new User("Kristen", 1111);
    }

    @Test
    public void testConstructor() {
        assertEquals("Kristen", u1.getName());
        assertEquals(1111, u1.getID());
        assertEquals(null, u1.getWeight());
        assertEquals(null, u1.getHeight());
        assertEquals(null, u1.getAge());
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

}
