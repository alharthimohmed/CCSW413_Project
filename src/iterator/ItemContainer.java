package iterator;

import model.Employee;

public interface ItemContainer<T> {

    ItemIterator<Employee> getIterator();



}
