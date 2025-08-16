import java.util.ArrayList;
public class Operations{
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        //Add Element
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        System.out.println(list);
        //Get Element
        int element = list.get(2);
        System.out.println(element);
        //Remove Element
        list.remove(2);
        System.out.println(list);
        //Set element at index
        list.set(2, 3);
        System.out.println(list);
        //Contains Element
        System.out.println(list.contains(1));
    }
}