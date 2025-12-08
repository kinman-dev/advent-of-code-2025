package org.thermoweb.aoc.days;

import java.lang.Override;
import java.lang.String;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.thermoweb.aoc.Day;
import org.thermoweb.aoc.DaySolver;

@DaySolver(2)
public class Day2 implements Day {


    private static boolean checkRepeated(String input){

        String dup = input.concat(input);
        String trimStr = dup.substring(1, dup.length() -1);

//        System.out .println("dup:"+dup);
//        System.out .println("trimStr:"+trimStr);
        return trimStr.contains(input);
    }


    @Override
    public Optional<BigInteger> partOne(String input) {

        List<String> rangeList = Arrays.stream(input.split(","))
                .toList();

        Stream<BigInteger> numberStream = Arrays.stream(input.split(","))
                        .flatMap(range -> {
                            String[] parts = range.split("-");
                            BigInteger start = new BigInteger(parts[0]);
                            BigInteger end = new BigInteger(parts[1]);

                            return Stream.iterate(start, n -> n.add(BigInteger.ONE))
                                    .limit(end.subtract(start).add(BigInteger.ONE).longValue());
                        });

        BigInteger sum = numberStream
                .filter(n -> {
                    String s = n.toString();
                    if (s.length() % 2 != 0) return false; // only even-length numbers
                    String firstHalf = s.substring(0, s.length() / 2);
                    String secondHalf = s.substring(s.length() / 2);
                    return firstHalf.equals(secondHalf);
                })
                .reduce(BigInteger.ZERO, BigInteger::add);

        return Optional.of(sum);
    }

    @Override
    public Optional<BigInteger> partTwo(String input) {
        List<String> rangeList = Arrays.stream(input.split(","))
                .toList();

        Stream<BigInteger> numberStream = Arrays.stream(input.split(","))
                .flatMap(range -> {
                    String[] parts = range.split("-");
                    BigInteger start = new BigInteger(parts[0]);
                    BigInteger end = new BigInteger(parts[1]);

                    return Stream.iterate(start, n -> n.add(BigInteger.ONE))
                            .limit(end.subtract(start).add(BigInteger.ONE).longValue());
                });

        BigInteger sum = numberStream
                .filter(n -> {
                    return checkRepeated(n.toString());
                })
                .reduce(BigInteger.ZERO, BigInteger::add);

        return Optional.of(sum);
    }
}
