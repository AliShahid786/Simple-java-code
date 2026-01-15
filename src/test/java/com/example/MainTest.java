package com.example;

import org.junit.jupiter.api.Test;

public class MainTest {
    @Test
    void testSayHiShahidYouDidIt() {
        String result = Main.sayHiShahidYouDidIt();
        assertEquals("Hi Shahid, you did it!", result);
    }
}