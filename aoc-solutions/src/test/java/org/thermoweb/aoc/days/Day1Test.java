package org.thermoweb.aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.Exception;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DayRunner;

class Day1Test {
    private final Day day = new Day1();

    @Test
    void test_buildDial_createsCircularListOf100() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        // 1. Get the private static method via reflection
        Method buildDialMethod = Day1.class.getDeclaredMethod("buildDial");
        buildDialMethod.setAccessible(true); // allow access to private

        // 2. Invoke the static method (null because it's static)
        Object result = buildDialMethod.invoke(null);

        // 3. Cast to Node[]
        Day1.Node[] nodes = (Day1.Node[]) result;

        // 4. Check the length
        assertEquals(100, nodes.length, "Dial should have 100 nodes");

        // 5. Check linear next/prev links
        for (int i = 0; i < 99; i++) {
            assertEquals(nodes[i + 1], nodes[i].right, "Next link incorrect at node " + i);
            assertEquals(nodes[i], nodes[i + 1].left, "Prev link incorrect at node " + (i + 1));
        }

        // 6. Check circular closure
        assertEquals(nodes[0], nodes[99].right, "Dial should be circular: last.right -> first");
        assertEquals(nodes[99], nodes[0].left, "Dial should be circular: first.left -> last");

        // 7. Optional: check node values
        for (int i = 0; i < 100; i++) {
            assertEquals(i, nodes[i].value, "Node value mismatch at index " + i);
        }

    }

    @Test
    void test_part_one() throws Exception {
        assertEquals(Optional.of(BigInteger.valueOf(3)), day.partOne(DayRunner.getExample(1)));
        assertEquals(Optional.of(BigInteger.valueOf(1040)), day.partOne(DayRunner.getInput(1)));
    }

    @Test
    void test_part_two() throws Exception {
        assertEquals(Optional.of(BigInteger.valueOf(6)), day.partTwo(DayRunner.getExample(1)));
        assertEquals(Optional.of(BigInteger.valueOf(6027)), day.partTwo(DayRunner.getInput(1)));
    }
}
