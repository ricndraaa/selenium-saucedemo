package saucedemo.tests;

import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SetupCheckTest {

    @Test
    public void javaVersionShouldBe21() {
        String javaVersion = System.getProperty("java.version");
        System.out.println("Java yang dipakai: " + javaVersion);
        assertThat(javaVersion).startsWith("21");
    }
}
