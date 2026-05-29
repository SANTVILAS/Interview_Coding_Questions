package module08_HashMap;

import java.util.HashMap;

public class Test03_Interview_asked {

    static void main() {

        HashMap<String, String> map = new HashMap<>();
        map.put(null, "A");
        map.put(null, "B");
        System.out.println(map.get(null));
    }


}
