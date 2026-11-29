package observer;
import java.util.function.Consumer;
//  هنا راح نستفيد منه اذا صار الدخل وا الليس هو
public class PositiveBalanceAlert implements FinanceObserver {
    private  final  Consumer<String> output;
    // هذا ليش نستخدمة ؟ : عشان نبي نطبع التنبية سوا كا في الكونسول ولا في الواجهة مايحتاج انك تحدد مكان الطباعة كذا اسهل يمديك تستخدمة وين ما تبي بدون ماتغير

    private boolean alreadyWarned = false;  //عشان نمنع التكرار ^_^

    public PositiveBalanceAlert(Consumer<String> output) {
        this.output = output;
    }


    @Override
    public void onFinanceChanged(int earned, int spent, int balance) {
        if(balance>=10000&& !alreadyWarned){
            output.accept(" School Balance is More Than 10000 ($"+ balance+")");
            alreadyWarned=true;
        } else if (balance<10000) {
            alreadyWarned=false;

        }

    }
}
