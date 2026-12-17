package com.training.listeners;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(TestListener.class)

public class ListenerDemoTest {

    @Test
    public void loginTest() {

        System.out.println("Executing Login Test");

        Assert.assertTrue(true);
    }

   /* @Test
    public void failedTest() {

        Assert.assertTrue(false);
    } */
}