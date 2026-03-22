import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public interface Comparison {
    void access();
    void insert();
}

class ArrayListStore implements Comparison {
    List<Integer> customer = new ArrayList<>();
    int size = 100000;


    public ArrayListStore() {
        for (int i = 0; i < size; i++) {
            customer.add(i);
        }
    }

    @Override
    public void access() {
        for (int i = 0; i < size; i++) {
            customer.get(size/2);
        }
    }

    @Override
    public void insert() {
        for (int i = 0; i < size; i++) {
            customer.add(0,i);
        }
    }
}

class LinkedListStore implements Comparison {
    List<Integer> customer = new LinkedList<>();
    int size = 100000;

    public LinkedListStore() {
        for (int i = 0; i < size; i++) {
            customer.add(i);
        }
    }

    @Override
    public void access() {
        for (int i = 0; i < size; i++) {
            customer.get(size/2);
        }
    }

    @Override
    public void insert() {
        for (int i = 0; i < size; i++) {
            customer.add(0,i);
        }
    }
}