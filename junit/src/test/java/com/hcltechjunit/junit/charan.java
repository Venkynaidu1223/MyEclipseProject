package com.hcltechjunit.junit;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class charan {
	

    @Test
    public void shouldReturnCorrectName() {
        System.out.println("hai");
        String v = "venky";
        assertEquals("venky", v);
    }
}
