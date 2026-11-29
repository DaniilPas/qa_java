package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;
import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {

    @Mock
    Feline felineMock;

    @Test
    public void testGetSound() {
        Cat cat = new Cat(felineMock);
        Assert.assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void testGetFood() throws Exception {
        Mockito.when(felineMock.eatMeat()).thenReturn(List.of("Мясо"));

        Cat cat = new Cat(felineMock);
        List<String> actualFood = cat.getFood();

        Assert.assertEquals(List.of("Мясо"), actualFood);
        Mockito.verify(felineMock, Mockito.times(1)).eatMeat();
    }
}