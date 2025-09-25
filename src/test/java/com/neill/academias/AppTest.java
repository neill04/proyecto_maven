package com.neill.academias;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest 
{
    @Test
    public void testAppMessage()
    {
        String mensaje = App.getMessage();
        assertEquals("Hola maven", mensaje);
    }
}