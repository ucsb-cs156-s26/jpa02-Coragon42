package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_correct_booleans() {
        // case 1: same object
        assert(team.equals(team));
        // case 2: different class
        String str = "bob";
        assert(!team.equals(str));
        // case 3: same class, different objects
        Team team1 = new Team("test-team");
        assert(team.equals(team1)); // TT
        Team team2 = new Team("test-team");
        team2.addMember("Johnny");
        assert(!team.equals(team2)); // TF
        Team team3 = new Team ("tester-team");
        assert(!team.equals(team3)); // FT
        // FF case is redundant because of short-circuit evaluation
    }

    @Test
    public void hashCode_returns_correct_hash() {
        // cheese the mutation test because of equivalent mutation problem
        Team t = new Team();
        int result = t.hashCode();
        int expectedResult = 1;
        assertEquals(expectedResult, result);
    }

}
