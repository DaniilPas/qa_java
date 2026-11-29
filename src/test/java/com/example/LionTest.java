package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {

    @Mock
    Feline felineMock;

    @Test
    public void testGetKittens() throws Exception {
        Mockito.when(felineMock.getKittens()).thenReturn(2);
        Lion lion = new Lion("Самец", felineMock);
        Assert.assertEquals(2, lion.getKittens());
    }

    @Test
    public void testGetFood() throws Exception {
        Mockito.when(felineMock.eatMeat()).thenReturn(List.of("Мясо"));
        Lion lion = new Lion("Самец", felineMock);

        Assert.assertEquals(List.of("Мясо"), lion.getFood());
        Mockito.verify(felineMock, Mockito.times(1)).eatMeat();
    }
}