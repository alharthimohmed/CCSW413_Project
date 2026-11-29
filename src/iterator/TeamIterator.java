package iterator;


import iterator.ItemIterator;
import model.Employee;
import model.Manager;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class TeamIterator implements ItemIterator<Employee> {

    private final Deque<Iterator<Employee>> stack = new ArrayDeque<>();

    public TeamIterator(Manager root) {
        stack.push(root.getTeam().iterator());
    }




    @Override
    public boolean hasNext() {
        while (!stack.isEmpty()) {
            if (stack.peek().hasNext()) {
                return true;
            }
            stack.pop();
        }
        return false;
    }

    @Override
    public Employee next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more employees");
        }


        Employee current = stack.peek().next();


        if (current instanceof Manager) {
            stack.push(((Manager) current).getTeam().iterator());
        }
        return current;
    }
    }

