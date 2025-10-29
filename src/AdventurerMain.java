import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AdventurerMain
{
   public static List<Guild> getData()
   {
       Adventurer a1 = new Adventurer("Aria Swiftblade", 28, "Rouge", 1500.0,
               List.of(Skill.STEALTH, Skill.THIEVERY, Skill.ARCHERY));
       Adventurer a2 = new Adventurer("John Irons", 53, "Tank", 3500.0,
               List.of(Skill.SWORDSMANSHIP, Skill.BLACKSMITHING, Skill.RUNECRAFTING));
       Adventurer a3 = new Adventurer("Luna Moonshade", 34, "Mage", 200.0,
               List.of(Skill.NECROMANCY, Skill.HEALING));
       Adventurer a4 = new Adventurer("Darius Stormrider", 40, "Rouge", 2800.0,
               List.of(Skill.ARCHERY, Skill.HORSEMANSHIP, Skill.STEALTH));
       Adventurer a5 = new Adventurer("Elara Dawnbringer", 30, "Healer", 3100.0,
               List.of(Skill.HEALING, Skill.RUNECRAFTING, Skill.MEMECRAFTING, Skill.STEALTH));
       Adventurer a6 = new Adventurer("Mac", 7, "Mage", 10.0,
               List.of(Skill.NONE));

       ArrayList<Guild> guilds = new ArrayList<>();
       guilds.add(new Guild("Shadowfang", List.of(a1, a4, a3)));
       guilds.add(new Guild("Ironclad", List.of(a2, a5, a6)));

       return guilds;
   }

        public static List<String> AdveturersSkill(List<Guild> guilds, Skill skill)
        {
            return guilds.stream() //Creates the stream of guilds
                    .flatMap(guild -> guild.getAdventurers().stream()) //Flattens the stream of guilds into a stream of adventurers
                    .filter(adventurer -> adventurer.skills.contains(skill)) //Filters the adventurers to only those that have the specified skill
                    .map(adventurer -> adventurer.name) //Maps each adventurer to their name
                    .collect(Collectors.toList()); //Collects the names into a list and returns it
        }


        public static void groupAdventurersByRoles(List<Guild> guilds)
        {
            Map<String, List<Adventurer>> roleMap = guilds.stream()
                    .flatMap(guild -> guild.getAdventurers().stream())
                    .collect(Collectors.groupingBy(Adventurer::getRole));

            roleMap.forEach((role, adventurers) ->
            {
                System.out.println("Role: " + role);
                adventurers.forEach(adventurer -> System.out.println(" - " + adventurer.name));
            });
        }

        public static String adventurerMostSkills(List<Guild> guilds)
        {
            return guilds.stream()
                    .flatMap(guild -> guild.getAdventurers().stream())
                    .max(Comparator.comparingInt(a -> a.skills.size()))
                    .map(adventurer -> adventurer.name)
                    .orElse("No adventurers found");
        }

        public static List<Guild> averageAgeByGuild(List<Guild> guilds)
        {
            return guilds.stream()
                    .map(guild ->
                    {
                        double averageAge = guild.getAdventurers().stream()
                                .mapToInt(adventurer -> adventurer.age)
                                .average()
                                .orElse(0.0);

                        System.out.println("Average age for guild " + guild.name + ": " + averageAge);
                        return guild;
                    })
                    .collect(Collectors.toList());
        }

        public static void skillUses(List<Guild> guilds)
        {
            Map<Skill, Long> skillCount = guilds.stream()
                    .flatMap(guild -> guild.getAdventurers().stream())
                    .flatMap(adventurer -> adventurer.skills.stream())
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

            skillCount.forEach((skill, count) ->
                    System.out.println("Skill: " + skill + ", Number of Adventurers: " + count));

        }



        public static void under1000(List<Guild> guilds)
        {
           Map<String, Double> bonusGold = guilds.stream()
                   .flatMap(guild -> guild.getAdventurers().stream())
                   .filter(adventurer -> adventurer.goldEarned < 1000)
                   .map(adventurer ->
                   {
                       adventurer.goldEarned *= .20;
                       return adventurer;
                   })
                   .collect(Collectors.toMap(adventurer -> adventurer.name, adventurer -> adventurer.goldEarned));
            System.out.println("Adventurers who received bonus and the bonus gold they got: " + bonusGold);


        }







    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        List<Guild> guilds = getData();


        System.out.println("Type skill");
        String skillInput = scanner.nextLine().toUpperCase();
        System.out.println("All adventurers with that specific skill:");
        System.out.println("Adventurers with skill " + skillInput + ": " +
                AdveturersSkill(guilds, Skill.valueOf(skillInput)));
        System.out.println("\n");

        groupAdventurersByRoles(guilds);
        System.out.println("\n");
        System.out.println("Adventurer with most skills: " + adventurerMostSkills(guilds));
        System.out.println("\n");
        averageAgeByGuild(guilds);
        System.out.println("\n");
        System.out.println("Skill uses across all adventurers:");
        skillUses(guilds);
        System.out.println("\n");
        under1000(guilds);


    }
}

