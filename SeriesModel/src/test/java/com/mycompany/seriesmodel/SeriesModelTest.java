/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.seriesmodel;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class SeriesModelTest {
    
    public SeriesModelTest() {
    }
    

    /**
     * Test of getId method, of class SeriesModel.
     */
    @Test
    public void testGetId() {
        System.out.println("getId");
        SeriesModel instance = new SeriesModel();
        String expResult = "12435";
        String result = instance.getId();
        
    }

    /**
     * Test of setId method, of class SeriesModel.
     */
    @Test
    public void testSetId() {
        System.out.println("setId");
        String id = "1234";
        SeriesModel instance = new SeriesModel();
        instance.setId(id);
        
    }

    /**
     * Test of getName method, of class SeriesModel.
     */
    @Test
    public void testGetName() {
        System.out.println("getName");
        SeriesModel instance = new SeriesModel();
        String expResult = "Sindi";
        String result = instance.getName();
        
       
    }

    /**
     * Test of setName method, of class SeriesModel.
     */
    @Test
    public void testSetName() {
        System.out.println("setName");
        String name = "Sindi";
        SeriesModel instance = new SeriesModel();
        instance.setName(name);
        
    }

    /**
     * Test of getAgeRestriction method, of class SeriesModel.
     */
    @Test
    public void testGetAgeRestriction() {
        System.out.println("getAgeRestriction");
        SeriesModel instance = new SeriesModel();
        int expResult = 0;
        int result = instance.getAgeRestriction();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setAgeRestriction method, of class SeriesModel.
     */
    @Test
    public void testSetAgeRestriction() {
        System.out.println("setAgeRestriction");
        int age = 0;
        SeriesModel instance = new SeriesModel();
        instance.setAgeRestriction(age);
        
    }

    /**
     * Test of getEpisodes method, of class SeriesModel.
     */
    @Test
    public void testGetEpisodes() {
        System.out.println("getEpisodes");
        SeriesModel instance = new SeriesModel();
        int expResult = 0;
        int result = instance.getEpisodes();
        assertEquals(expResult, result);
        
    }

    /**
     * Test of setEpisodes method, of class SeriesModel.
     */
    @Test
    public void testSetEpisodes() {
        System.out.println("setEpisodes");
        int episodes = 0;
        SeriesModel instance = new SeriesModel();
        instance.setEpisodes(episodes);
        
    }

    /**
     * Test of toString method, of class SeriesModel.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        SeriesModel instance = new SeriesModel();
        String expResult = "";
        String result = instance.toString();
        
        
    }

    /**
     * Test of main method, of class SeriesModel.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        SeriesModel.main(args);
        
    }
    
}
