import java.util.List;

public class Adventurer implements Comparable
{
    String name;
    int age;
    String role;
    Double goldEarned;
    List<Skill> skills;

    public Adventurer(String name, int age, String role, Double goldEarned, List<Skill> skills)
    {
        this.name = name;
        this.age = age;
        this.role = role;
        this.goldEarned = goldEarned;
        this.skills = skills;
    }

    @Override
    public String toString()
    {
        return "Adventurer{" + "name:'" + name + '\'' + ", age:" + age + ", role:'" + role + '\'' +
                ", goldEarned:" + goldEarned + ", skills:" + skills + '}';
    }

    public String getRole()
    {
        return role;
    }

    @Override
    public int compareTo(Object o)
    {
        Adventurer other = (Adventurer) o;
        if (this.skills.size() > other.skills.size())
            return 1;
        else if (this.skills.size() < other.skills.size())
            return -1;
        else
            return 0;
    }
}
