package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class FelineParametrizedTest {

    private final int expectedKittens;
    private final int inputCount;

    public FelineParametrizedTest(int expectedKittens, int inputCount) {
        this.expectedKittens = expectedKittens;
        this.inputCount = inputCount;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                { 1, 1 },
                { -2, -2 },
                { 5, 5 },
                { 100, 100 }
        });
    }

    @Test
    public void testGetKittensWithParam() {
        Feline feline = new Feline();
        Assert.assertEquals(expectedKittens, feline.getKittens(inputCount));
    }
}