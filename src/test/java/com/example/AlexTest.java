package com.example;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

@RunWith(MockitoJUnitRunner.class)
public class AlexTest {

    @Mock
    Feline felineMock;

    @Test
    public void testGetFriends() throws Exception {
        Alex alex = new Alex(felineMock);
        List<String> expectedFriends = List.of("Марти", "Глория", "Мелман");

        Assert.assertEquals(expectedFriends, alex.getFriends());
    }

    @Test
    public void testGetPlaceOfLiving() throws Exception {
        Alex alex = new Alex(felineMock);
        Assert.assertEquals("Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void testGetKittensReturnsZero() throws Exception {
        Alex alex = new Alex(felineMock);
        Assert.assertEquals(0, alex.getKittens());
    }

    @Test
    public void testDoesHaveMane() throws Exception {
        Alex alex = new Alex(felineMock);
        Assert.assertTrue(alex.doesHaveMane());
    }
}