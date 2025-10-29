import java.util.List;

public class Guild implements Comparable
{
    String name;
    List<Adventurer> adventurers;

    public Guild(String name, List<Adventurer> adventurers)
    {
        this.name = name;
        this.adventurers = adventurers;
    }

    @Override
    public String toString()
    {
        return "Guild{" + "name:'" + name + '\''
                + ", adventurers:" + adventurers + '}';
    }

    public List<Adventurer> getAdventurers()
    {
        return adventurers;
    }

    @Override
    public int compareTo(Object o)
    {
        Guild other = (Guild) o;
        return Integer.compare(this.adventurers.size(), other.adventurers.size());
    }
}
