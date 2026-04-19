package module14_Immutable_Class_Youtube_Video;

//import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Person {

    private final int id;
    private final String name;
    private final List<String> hobbies;

    public Person(int id, String name, List<String> hobbies) {
        this.id = id;
        this.name = name;
        //  this.hobbies = hobbies;

      //  this .hobbies= new ArrayList<>(hobbies);

        this.hobbies = Collections.unmodifiableList(hobbies!=null ? List.copyOf(hobbies) : null );

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getHobbies() {
        //   return hobbies;

      //  return new ArrayList<>(hobbies);
        return hobbies;
    }
}
