package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;

import org.junit.jupiter.api.Test;

public class DeveloperTest {

    @Test
    public void testPrivateConstructor() throws Exception {
        // this hack is from https://www.timomeinen.de/2013/10/test-for-private-constructor-to-get-full-code-coverage/
        Constructor<Developer> constructor = Developer.class.getDeclaredConstructor();
        assertTrue(Modifier.isPrivate(constructor.getModifiers()),"Constructor is not private");

        constructor.setAccessible(true);
        constructor.newInstance();
    }

    @Test
    public void getName_returns_correct_name() {
        assertEquals("Emerson", Developer.getName());
    }

    @Test
    public void getGitHubId_returns_correct_id() {
        assertEquals("Coragon42", Developer.getGithubId());
    }

    @Test
    public void getTeam_returns_team_with_correct_name() {
        Team t = Developer.getTeam();
        assertEquals("s26-07", t.getName());
    }

    @Test
    public void getTeam_returns_team_with_correct_members() {
        Team t = Developer.getTeam();
        // assertTrue(t.getMembers().contains("Alexander"),"Team should contain Alexander");
        // assertTrue(t.getMembers().contains("Wyatt"),"Team should contain Wyatt");
        // assertTrue(t.getMembers().contains("David Chang"),"Team should contain David Chang");
        // assertTrue(t.getMembers().contains("Emerson"),"Team should contain Emerson");
        // assertTrue(t.getMembers().contains("Hanson"),"Team should contain Hanson");
        // assertTrue(t.getMembers().contains("Raymond Xu"),"Team should contain Raymond Xu");
        
        // for Gradescope, since our team went through some changes. Also middle names?
        assertTrue(t.getMembers().contains("Alexander"),"Team should contain Alexander");
        assertTrue(t.getMembers().contains("Wyatt"),"Team should contain Wyatt");
        assertTrue(t.getMembers().contains("David Hoing"),"Team should contain David Hoing");
        assertTrue(t.getMembers().contains("Emerson Jianyi"),"Team should contain Emerson Jianyi");
        assertTrue(t.getMembers().contains("Hanson"),"Team should contain Hanson");
        assertTrue(t.getMembers().contains("Raymond"),"Team should contain Raymond");
        assertTrue(t.getMembers().contains("Andrew"),"Team should contain Andrew");
    }

}
