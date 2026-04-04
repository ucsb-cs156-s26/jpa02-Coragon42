package edu.ucsb.cs156.spring.hello;

/**
 * A class with static methods to provide information about the developer.
 */

public class Developer {

    // This class is not meant to be instantiated
    // so we make the constructor private

    private Developer() {}
    
    /**
     * Get the name of the developer
     */

    public static String getName() {
        return "Emerson";
    }

    /**
     * Get the github id of the developer
     * @return github id of the developer
     */

    public static String getGithubId() {
        return "Coragon42";
    }

    /**
     * Get the developers team
     * @return developers team as a Java object
     */
    
    public static Team getTeam() {
        Team team = new Team("s26-07");
        // team.addMember("Alexander");
        // team.addMember("Wyatt");
        // team.addMember("David Chang");
        // team.addMember("Emerson");
        // team.addMember("Hanson");
        // team.addMember("Raymond Xu");

        // for Gradescope, since our team went through some changes. Also middle names?
        team.addMember("Alexander");
        team.addMember("Wyatt");
        team.addMember("David Hoing");
        team.addMember("Emerson Jianyi");
        team.addMember("Hanson");
        team.addMember("Raymond");
        team.addMember("Andrew"); // o7

        return team;
    }
}
