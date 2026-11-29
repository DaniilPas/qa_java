package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class LionParametrizedTest {

    private final String sex;
    private final boolean expectedMane;
    private final boolean expectException;

    public LionParametrizedTest(String sex, boolean expectedMane, boolean expectException) {
        this.sex = sex;
        this.expectedMane = expectedMane;
        this.expectException = expectException;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                { "Самец", true, false },
                { "Самка", false, false },
                { "Неизвестно", false, true }
        });
    }

    @Test
    public void testLionSexAndMane() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);

        if (expectException) {
            try {
                new Lion(sex, felineMock);
                Assert.fail("Исключение не было выброшено");
            } catch (Exception error) {
                Assert.assertEquals("Используйте допустимые значения пола животного - самец или самка", error.getMessage());
            }
        } else {
            Lion lion = new Lion(sex, felineMock);
            Assert.assertEquals(expectedMane, lion.doesHaveMane());
        }
    }
}