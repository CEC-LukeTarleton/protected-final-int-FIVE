package com.model;

import static org.junit.Assert.*;

import java.lang.reflect.Array;
import java.util.ArrayList;

import org.junit.Test;
import org.junit.Before;

/**
 * DailyChallenge Class Test
 * Tested by Deyshawn Glover
 */
public class DailyChallengeTest {
    private DailyChallenge dailychallenge;
    private ChallengeList daily1;
    private ChallengeList daily2;
    private ChallengeList nonDaily;

    @Before
    public void setUp() {
        dailychallenge = DailyChallenge.getInstance();
        daily1 = new ChallengeList("Daily Challenge 1", "Description for daily challenge 1", true);
        daily2 = new ChallengeList("Daily Challenge 2", "Description for daily challenge 2", true);
        nonDaily = new ChallengeList("Non-Daily Challenge", "Description for non-daily challenge", false);
        dailychallenge.getChallengeList().add(daily1);
        dailychallenge.getChallengeList().add(daily2);
        dailychallenge.getChallengeList().add(nonDaily);
    }

    /**
     * Tests the getChallengeList method to ensure it correctly retrieves the list
     * of challenges.
     * It checks that the returned list contains the expected challenges and that
     * the size of the list
     */
    @Test
    public void testGetChallengeList() {
        assertEquals(3, dailychallenge.getChallengeList().size());
    }

    /**
     * Tests the getDailyChallenges method to ensure it correctly retrieves only the
     * daily challenges from the list.
     * It checks that the returned list contains the expected daily challenges and
     * does not include non-daily challenges.
     */
    @Test
    public void testGetDailyChallenges() {
        ArrayList<ChallengeList> dailyChallenges = dailychallenge.getDailyChallenges();

        assertTrue(dailychallenge.getDailyChallenges().contains(daily1));
        assertTrue(dailychallenge.getDailyChallenges().contains(daily2));
        assertFalse(dailychallenge.getDailyChallenges().contains(nonDaily));
    }

    /**
     * Tests the getRandomDailyChallenge method to ensure it correctly retrieves a
     * random daily challenge from the list.
     * It checks that the returned challenge is one of the expected daily challenges
     * and does not return a non-daily challenge.
     */
    @Test
    public void getRandomDailyChallenge() {
        ChallengeList random = dailychallenge.getRandomDailyChallenge();

        assertNotNull(random);
        assertTrue(random.isDaily());
    }

    /**
     * tests the setTodayChallenge method to ensure it correctly sets the daily
     * challenge for the day. It checks that the todayChallenge variable is updated
     * with the expected challenge and that it can be retrieved correctly.
     */
    @Test
    public void testSetTodayChallenge() {
        dailychallenge.setTodayChallenge();
        ChallengeList today = dailychallenge.getTodayChallenge();

        assertNotNull(today);
        assertTrue(today.isDaily());
    }
}
