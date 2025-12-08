package org.thermoweb.aoc.days;

import java.lang.Override;
import java.lang.String;
import java.math.BigInteger;
import java.util.List;
import java.util.Optional;
import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DaySolver;

@DaySolver(1)
public class Day1 implements Day {

    static class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

     private static Node[] buildDial() {

        Node[] nodes = new Node[100];

        // Create nodes 0..99
        for (int i = 0; i < 100; i++) {
            nodes[i] = new Node(i);
        }

        // Link nodes linearly
        for (int i = 0; i < 99; i++) {
            nodes[i].right = nodes[i + 1];
            nodes[i+1].left = nodes[i];
        }

        // special case for 0 and 99
        nodes[99].right = nodes[0];
        nodes[0].left = nodes[99];

        return nodes;
    }

    private static Optional<BigInteger> simulatePartOne(String input){
        List<String> lines = input.lines().toList();

        Node[] nodes = buildDial();
        Node cur = nodes[50]; // Start at 50
        long countZeroHits = 0;

        for (String line : lines) {

            if (line.isEmpty()) continue;
            char dir = line.charAt(0);

            int dist = Integer.parseInt(line.substring(1));

            if (dir == 'R') {
                for (int i = 0; i < dist; i++) cur = cur.right;
            } else { // 'L'
                for (int i = 0; i < dist; i++) cur = cur.left;
            }

            // After finishing the rotation instruction
            if (cur.value == 0) {
                countZeroHits++;
            }
        }

        return Optional.of(BigInteger.valueOf(countZeroHits));
    }

    private static Optional<BigInteger> simulatePartTwo(String input){
        List<String> lines = input.lines().toList();

        Node[] nodes = buildDial();
        Node cur = nodes[50]; // Start at 50
        long zeroHits = 0;

        for (String line : lines) {

            if (line.isEmpty()) continue;
            char dir = line.charAt(0);

            int dist = Integer.parseInt(line.substring(1));

            if (dir == 'R') {
                for (int i = 0; i < dist; i++){
                    cur = cur.right;
                    if (cur.value == 0) {
                        zeroHits++;         // count it!
                    }
                }
            } else { // 'L'
                for (int i = 0; i < dist; i++) {
                    cur = cur.left;
                    if (cur.value == 0) {
                        zeroHits++;         // count it!
                    }
                }
            }

        }

        return Optional.of(BigInteger.valueOf(zeroHits));
    }


    @Override
    public Optional<BigInteger> partOne(String input) {
        return simulatePartOne(input);
    }

    @Override
    public Optional<BigInteger> partTwo(String input) {
        return simulatePartTwo(input);
    }
}
