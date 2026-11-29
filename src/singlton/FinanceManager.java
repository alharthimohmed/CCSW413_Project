package singlton;

import observer.FinanceObserver;
import java.util.ArrayList;
import java.util.List;


public class FinanceManager {

    private static  FinanceManager instance ; // ارجع عدل خلها لييزي

    private int totalMoneyEarned = 0;
    private int totalMoneySpent = 0;

    private final List<FinanceObserver> observers = new ArrayList<>();



    private FinanceManager() {
    }

    public static synchronized FinanceManager getInstance() {
        if (instance == null) {
            instance = new FinanceManager();
        }
        return instance;
    }




    public void attach(FinanceObserver observer){
        observers.add(observer);
    }


    private void notifyObservers(){
        for (FinanceObserver observer: observers){
            observer.onFinanceChanged(totalMoneyEarned,totalMoneySpent,getBalance());
        }
    }


    public void recordFees(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid fee amount");
        }

        totalMoneyEarned += amount;
        notifyObservers();
    }

    public void recordSalary(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid salary amount");
        }

        totalMoneySpent += amount;
        notifyObservers();
    }

    public int getTotalMoneyEarned() {
        return totalMoneyEarned;
    }

    public int getTotalMoneySpent() {
        return totalMoneySpent;
    }

    public int getBalance() {
        return totalMoneyEarned - totalMoneySpent;
    }
}