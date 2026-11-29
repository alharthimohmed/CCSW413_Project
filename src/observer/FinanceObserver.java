package observer;

public interface FinanceObserver {
    void onFinanceChanged(int earned,int spent, int balance);
}
