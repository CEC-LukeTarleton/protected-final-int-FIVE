package com.model;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import com.model.*;

/**
 * ChallengeList Class Test
 * Tests the ChallengeList class to ensure that it correctly initializes and manages daily and non-daily challenges.
 * @author Luke Tarleton
 */
public class ChallengeListTest {
    
    private ChallengeList dailyChallenge;
    private ChallengeList weeklyChallenge;
    
    public void setUp() {
        dailyChallenge = new ChallengeList("Two Sum", "Daily", true);
        weeklyChallenge = new ChallengeList("Binary Search", "Weekly", false);
    }
    
    @Test
    public void testConstructorDaily() {
        assertNotNull("ChallengeList object should not be null", dailyChallenge);
        assertTrue("Daily challenge should have isDaily set to true", dailyChallenge.isDaily());
    }
    
    @Test
    public void testConstructorWeekly() {
        assertNotNull("ChallengeList object should not be null", weeklyChallenge);
        assertFalse("Weekly challenge should have isDaily set to false", weeklyChallenge.isDaily());
    }
    
    @Test
    public void testIsDailyTrue() {
        assertTrue("isDaily() should return true for daily challenges", dailyChallenge.isDaily());
    }
    
    @Test
    public void testIsDailyFalse() {
        assertFalse("isDaily() should return false for weekly challenges", weeklyChallenge.isDaily());
    }
    
    @Test
    public void testGetChallengeListSize() {
        ArrayList<ChallengeList> list = ChallengeList.getChallengeList();
        assertEquals("getChallengeList() should return a list with 2 items", 2, list.size());
    }
    
    @Test
    public void testGetChallengeListNotNull() {
        ArrayList<ChallengeList> list = ChallengeList.getChallengeList();
        assertNotNull("getChallengeList() should not return null", list);
    }
    
    @Test
    public void testGetChallengeListContent() {
        ArrayList<ChallengeList> list = ChallengeList.getChallengeList();
        
        ChallengeList firstChallenge = list.get(0);
        assertTrue("First challenge should be daily", firstChallenge.isDaily());
        
        ChallengeList secondChallenge = list.get(1);
        assertFalse("Second challenge should not be daily", secondChallenge.isDaily());
    }
    
    @Test
    public void testGetChallengeListIndependentInstances() {
        ArrayList<ChallengeList> list1 = ChallengeList.getChallengeList();
        ArrayList<ChallengeList> list2 = ChallengeList.getChallengeList();
        
        assertNotSame("getChallengeList() should return different list instances", list1, list2);
        assertEquals("Both lists should have same size", list1.size(), list2.size());
    }
}
