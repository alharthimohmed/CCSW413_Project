package factory;

import model.Person;

public abstract class PersonCreator {
    public abstract Person creatPerson (int id, String name, int value);
//هنا انا عندي كلاس لانشاء شخص بس هذا الكلاس عبا عن كلاس بدون اي تفاصيل بس اقول انه لازم يكون عنده رقم و اسم  وبالنسبة ل value ممكن يكون استاذ تحط له راتب او يكون طالب تحط معدله الشغل نفس و التحديد يكون في ال StudentCreator and the TeacherCreator
}
