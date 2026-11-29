package observer;
import java.util.function.Consumer;
//  هنا راح نستفيد منه اذا صار الدخل وا الليس هو الرصيد حق المدرة بالسالب راح يعطي تنبيه
public class NegativeBalanceAlert implements FinanceObserver {
    private  final  Consumer<String> output;
    // هذا ليش نستخدمة ؟ : عشان نبي نطبع التنبية سوا كا في الكونسول ولا في الواجهة مايحتاج انك تحدد مكان الطباعة كذا اسهل يمديك تستخدمة وين ما تبي بدون ماتغير

    private boolean alreadyWarned = false;  //عشان نمنع التكرار ^_^

    public NegativeBalanceAlert(Consumer<String> output) {
        this.output = output;
    }


    @Override
    public void onFinanceChanged(int earned, int spent, int balance) {
        if(balance<0&& !alreadyWarned){
            output.accept("Warning: School Balance is Negative ($"+ balance+")");
            alreadyWarned=true;
        } else if (balance>=0) {
            alreadyWarned=false;

        }

    }
}
