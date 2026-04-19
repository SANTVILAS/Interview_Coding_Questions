package module14_Immutable_Class_Concept_Shrayansh;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

final public class MtImmutableClass {

    private final String name;
    private final List<Object> petNameList;

    public MtImmutableClass(String name, List<Object> petNameList) {
        this.name = name;
        this.petNameList = petNameList;
    }


    public List<Object> getPetNameList() {
        return new ArrayList<>(petNameList);
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {



        List<Object> petName = new ArrayList<>();
        petName.add("sj");
        petName.add("pj");

        MtImmutableClass obj = new MtImmutableClass("Santvilas",petName);
        obj.getPetNameList().add("hello");
        System.out.println(obj.getPetNameList());

    }
}
