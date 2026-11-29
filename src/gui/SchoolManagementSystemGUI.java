package gui;

import decorator.CustomAllowanceDecorator;
import decorator.EducationalAllowanceDecorator;
import decorator.MasterDegreeDecorator;
import decorator.RoleDecorator;
import factory.ManagerCreator;
import factory.StudentCreator;
import factory.TeacherCreator;
import iterator.ItemIterator;
import model.Employee;
import model.Manager;
import model.School;
import model.Student;
import observer.NegativeBalanceAlert;
import observer.PositiveBalanceAlert;
import singlton.FinanceManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;



//انزل تحت اخر شي عشان التغيرات اللي احتاحها ل ال Factory methode اللي سويته وشكرا !!!!!!
//كمان شوف السطر 134 و 150 تغير لانه خلاص الموضوع صار يستخدم ال Factorymethode
public class SchoolManagementSystemGUI {
    private final FinanceManager finance =
            FinanceManager.getInstance();
    private School school;
    private JTextArea outputArea;
    private JComboBox<Student> studentComboBox;
    // ★ تعديل: كانت قائمة وحدة (teacherComboBox) للدفع وللإضافة للفريق، الحين فصلناها لقائمتين:
    private JComboBox<Employee> payEmployeeComboBox;  // للدفع فقط
    private JComboBox<Employee> memberComboBox;       // للفريق فقط: الموظف اللي ينضاف لفريق المدير
    private JComboBox<Manager> managerComboBox;

    public SchoolManagementSystemGUI() {
        // Initialize lists of teachers and students
        List<Employee> teacherList = new ArrayList<>();
        List<Student> studentList = new ArrayList<>();
        school = new School(teacherList, studentList);
        initUI();  // Initialize the user interface
    }

    private void initUI() {
        // Create the main frame
        JFrame frame = new JFrame("School Management System");
        frame.setSize(600, 640);   // ★ تعديل: كانت 600, 560 (زادت الصفوف)
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create the main panel and set layout
        JPanel panel = new JPanel();
        panel.setLayout(null);
        frame.add(panel);

        // Place components on the panel
        placeComponents(panel);

        // Make the frame visible
        frame.setVisible(true);
    }

    private void placeComponents(JPanel panel) {
        // Add student label
        JLabel studentLabel = new JLabel("Add Student:");
        studentLabel.setBounds(10, 10, 80, 25);
        panel.add(studentLabel);

        // Add student name text field
        JTextField studentNameField = new JTextField(20);
        studentNameField.setBounds(100, 10, 160, 25);
        panel.add(studentNameField);

        // Add student grade text field
        JTextField studentGradeField = new JTextField(20);
        studentGradeField.setBounds(270, 10, 50, 25);
        panel.add(studentGradeField);

        // Add student button
        JButton addStudentButton = new JButton("Add Student");
        addStudentButton.setBounds(330, 10, 150, 25);
        panel.add(addStudentButton);

        // Add teacher label
        JLabel teacherLabel = new JLabel("Add Teacher:");
        teacherLabel.setBounds(10, 40, 80, 25);
        panel.add(teacherLabel);

        // Add teacher name text field
        JTextField teacherNameField = new JTextField(20);
        teacherNameField.setBounds(100, 40, 160, 25);
        panel.add(teacherNameField);

        // Add teacher salary text field
        JTextField teacherSalaryField = new JTextField(20);
        teacherSalaryField.setBounds(270, 40, 50, 25);
        panel.add(teacherSalaryField);

        // Add teacher button
        JButton addTeacherButton = new JButton("Add Teacher");
        addTeacherButton.setBounds(330, 40, 150, 25);
        panel.add(addTeacherButton);

        JCheckBox masterCheckBox = new JCheckBox("Master's degree");
        masterCheckBox.setBounds(10, 70, 130, 25);
        panel.add(masterCheckBox);

        JCheckBox allowanceCheckBox = new JCheckBox("Edu. allowance");
        allowanceCheckBox.setBounds(145, 70, 130, 25);
        panel.add(allowanceCheckBox);

        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(285, 70, 40, 25);
        panel.add(roleLabel);

        JTextField roleField = new JTextField(20);
        roleField.setBounds(330, 70, 150, 25);
        panel.add(roleField);

        // ★ جديد: الديكوريتر الخاص — المستخدم يكتب اسم البدل ومبلغه
        JLabel customAllowanceLabel = new JLabel("Custom allowance:");
        customAllowanceLabel.setBounds(10, 100, 120, 25);
        panel.add(customAllowanceLabel);

        JTextField customAllowanceNameField = new JTextField(20);
        customAllowanceNameField.setBounds(130, 100, 130, 25);
        customAllowanceNameField.setToolTipText("Allowance name (e.g. Housing)");
        panel.add(customAllowanceNameField);

        JTextField customAllowanceAmountField = new JTextField(20);
        customAllowanceAmountField.setBounds(270, 100, 50, 25);
        customAllowanceAmountField.setToolTipText("Allowance amount");
        panel.add(customAllowanceAmountField);

        // ★ تعديل: نزلنا صف المدير (كان y=100)
        JLabel managerLabel = new JLabel("Add Manager:");
        managerLabel.setBounds(10, 130, 90, 25);
        panel.add(managerLabel);

        JTextField managerNameField = new JTextField(20);
        managerNameField.setBounds(100, 130, 160, 25);
        panel.add(managerNameField);

        JTextField managerSalaryField = new JTextField(20);
        managerSalaryField.setBounds(270, 130, 50, 25);
        panel.add(managerSalaryField);

        JButton addManagerButton = new JButton("Add Manager");
        addManagerButton.setBounds(330, 130, 150, 25);
        panel.add(addManagerButton);

        // Add select student label  (★ تعديل: نزلنا الصف، كان y=130)
        JLabel selectStudentLabel = new JLabel("Select Student:");
        selectStudentLabel.setBounds(10, 160, 100, 25);
        panel.add(selectStudentLabel);

        // Add student combo box
        studentComboBox = new JComboBox<>();
        studentComboBox.setBounds(120, 160, 160, 25);
        panel.add(studentComboBox);

        // Add pay fees button
        JButton payFeesButton = new JButton("Pay Fees");
        payFeesButton.setBounds(290, 160, 100, 25);
        panel.add(payFeesButton);






        JLabel balanceLabel = new JLabel("Balance: $" + FinanceManager.getInstance().getBalance());
        balanceLabel.setBounds(400, 160, 180, 25);
        panel.add(balanceLabel);

        FinanceManager.getInstance().attach((earned, spent, balance) -> {
            balanceLabel.setText("Balance: $" + balance);
            balanceLabel.setForeground(balance < 0 ? java.awt.Color.RED : java.awt.Color.BLACK);
            balanceLabel.setForeground(balance >= 10000 ? Color.GREEN : java.awt.Color.BLACK);
        });
        FinanceManager.getInstance().attach(
                new NegativeBalanceAlert(message ->
                        JOptionPane.showMessageDialog(panel, message, "Low Balance", JOptionPane.WARNING_MESSAGE)));
        FinanceManager.getInstance().attach(
        new PositiveBalanceAlert(message ->
                JOptionPane.showMessageDialog(panel, message, "High Balance", JOptionPane.WARNING_MESSAGE)));





        // ★ تعديل: صف دفع الراتب — قائمته مستقلة عن قائمة الفريق
        JLabel selectTeacherLabel = new JLabel("Pay employee:");
        selectTeacherLabel.setBounds(10, 190, 110, 25);
        panel.add(selectTeacherLabel);

        payEmployeeComboBox = new JComboBox<>();
        payEmployeeComboBox.setRenderer(employeeRenderer());   // يعرض: #رقم الاسم (الدور)
        payEmployeeComboBox.setBounds(120, 190, 220, 25);
        panel.add(payEmployeeComboBox);

        JButton paySalaryButton = new JButton("Pay Salary");
        paySalaryButton.setBounds(350, 190, 100, 25);
        panel.add(paySalaryButton);

        // ★ تعديل: الفريق صار صفين واضحين (Composite)
        // الصف الأول: اختيار المدير + زر عرض فريقه
        JLabel selectManagerLabel = new JLabel("Manager:");
        selectManagerLabel.setBounds(10, 220, 110, 25);
        panel.add(selectManagerLabel);

        managerComboBox = new JComboBox<>();
        managerComboBox.setRenderer(employeeRenderer());
        managerComboBox.setBounds(120, 220, 220, 25);
        panel.add(managerComboBox);

        JButton showTeamButton = new JButton("Show Team");
        showTeamButton.setBounds(350, 220, 120, 25);
        panel.add(showTeamButton);

        // الصف الثاني: اختيار الموظف اللي ينضاف لفريق المدير اللي فوق
        JLabel selectMemberLabel = new JLabel("Add member:");
        selectMemberLabel.setBounds(10, 250, 110, 25);
        panel.add(selectMemberLabel);

        memberComboBox = new JComboBox<>();
        memberComboBox.setRenderer(employeeRenderer());
        memberComboBox.setBounds(120, 250, 220, 25);
        panel.add(memberComboBox);

        JButton addToTeamButton = new JButton("Add to Team");
        addToTeamButton.setBounds(350, 250, 120, 25);
        panel.add(addToTeamButton);

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(10, 290, 560, 280);   // ★ تعديل: نزلنا منطقة الطباعة (كانت 10, 230, 560, 250)
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        panel.add(scrollPane);

        addStudentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = studentNameField.getText();
                int grade = Integer.parseInt(studentGradeField.getText());
                int id = school.getStudents().size() + 1;
                Student student =
                        studentCreator.creatPerson(id, name, grade);
                school.addStudent(student);
                studentComboBox.addItem(student);
                outputArea.append("Added student: " + name + " (Grade: " + grade + ")\n");
            }
        });

        addTeacherButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = teacherNameField.getText();
                int salary = Integer.parseInt(teacherSalaryField.getText());
                int id = school.getEmployees().size() + 1;

                Employee employee = teacherCreator.creatPerson(id, name, salary);

                if (masterCheckBox.isSelected()) {
                    employee = new MasterDegreeDecorator(employee);
                }
                if (allowanceCheckBox.isSelected()) {
                    employee = new EducationalAllowanceDecorator(employee);
                }

                // ★ جديد: الديكوريتر الخاص — يتطبق لو المستخدم كتب اسم أو مبلغ
                String customName = customAllowanceNameField.getText().trim();
                String customAmountText = customAllowanceAmountField.getText().trim();
                if (!customName.isEmpty() || !customAmountText.isEmpty()) {
                    try {
                        int customAmount = Integer.parseInt(customAmountText);
                        employee = new CustomAllowanceDecorator(employee, customName, customAmount);
                    } catch (NumberFormatException ex) {
                        outputArea.append("Custom allowance amount must be a number\n");
                        return;   // ما نضيف المعلم لين يصحح المدخلات
                    } catch (IllegalArgumentException ex) {
                        outputArea.append(ex.getMessage() + "\n");
                        return;
                    }
                }

                String role = roleField.getText().trim();
                if (!role.isEmpty()) {
                    employee = new RoleDecorator(employee, role);
                }

                school.addEmployee(employee);
                payEmployeeComboBox.addItem(employee);
                memberComboBox.addItem(employee);

                outputArea.append("Added teacher: " + name
                        + " (Salary: " + employee.getSalary()
                        + ", Experience: " + employee.getExperienceYears()
                        + ", Role: " + employee.getRole() + ")\n");
            }
        });

        // ★ جديد: زر إضافة مدير (Composite) — ينشئه الـ Factory
        addManagerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = managerNameField.getText();
                int salary = Integer.parseInt(managerSalaryField.getText());
                int id = school.getEmployees().size() + 1;

                Manager manager = managerCreator.creatPerson(id, name, salary);
                school.addEmployee(manager);
                payEmployeeComboBox.addItem(manager);
                memberComboBox.addItem(manager);
                managerComboBox.addItem(manager);
                outputArea.append("Added manager: " + name + " (Salary: " + salary + ")\n");
            }
        });

        addToTeamButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Manager manager = (Manager) managerComboBox.getSelectedItem();
                Employee employee = (Employee) memberComboBox.getSelectedItem();   // ★ تعديل: قائمة الفريق مو قائمة الدفع

                if (manager == null || employee == null) {
                    outputArea.append("Select a manager and an employee first\n");
                    return;
                }

                try {
                    manager.add(employee);
                    outputArea.append(employee.getName() + " added to " + manager.getName() + "'s team\n");
                } catch (IllegalArgumentException ex) {
                    outputArea.append(ex.getMessage() + "\n");
                }
            }
        });

        // ★ تعديل: كان Team Total، الحين Show Team — يطبع شجرة الفريق (مين تحت مين) ثم المجموع
        showTeamButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Manager manager = (Manager) managerComboBox.getSelectedItem();

                if (manager == null) {
                    outputArea.append("Select a manager first\n");
                    return;
                }

                outputArea.append("Team of " + manager.getName() + " (#" + manager.getId() + "):\n");
                String tree = buildTeamTree(manager, "   ");
                outputArea.append(tree.isEmpty() ? "   (empty)\n" : tree);
                outputArea.append("Total salary for " + manager.getName() + " and the team: $"
                        + manager.getTotalSalary() + "\n");
            }
        });

        // Add action listener for paying fees
        payFeesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Student student = (Student) studentComboBox.getSelectedItem();
//                if (student != null) {
//                    student.payFees(1000);  // Example amount
//                    outputArea.append(student.getName() + " paid fees. Total fees paid: $" + student.getFeesPaid() + "\n");
//                    outputArea.append("Total money earned by school: $" + school.getTotalMoneyEarned() + "\n");
//                }
                try{
                    student.payFees(1000);
                    outputArea.append(
                            student.getName()+"Paid fees, Tota; Paid: $"+student.getFeesPaid()+"\n"
                    );
                    outputArea.append(
                            "Total money earned by school: $"
                                    + finance.getTotalMoneyEarned() +"The Total School Mony : "+finance.getBalance()+ "\n"
                    );
                } catch (IllegalArgumentException ex){
                    outputArea.append(ex.getMessage()+"\n");
                }


            }
        });

        // Add action listener for paying salary
        paySalaryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // ★ تعديل: يقرأ من قائمة الدفع (payEmployeeComboBox) بدل القائمة المشتركة القديمة
                Employee employee = (Employee) payEmployeeComboBox.getSelectedItem();

                if (employee != null) {
                    try {

                        employee.paySalary();

                        outputArea.append(
                                "Paid salary to: " + employee.getName() + " (" + employee.getRole() + ")\n"
                        );

                        outputArea.append(
                                "Total money spent: $"
                                        + finance.getTotalMoneySpent() + "\n"
                        );

                        outputArea.append(
                                "Remaining school balance: $"
                                        + finance.getBalance() + "\n"
                        );

                    } catch (IllegalArgumentException ex) {
                        outputArea.append(ex.getMessage() + "\n");
                    }


                }
            }
        });
    }

    // ★ جديد: يبني شجرة الفريق بالـ Iterator حقك — كل مدير ينزل تحته فريقه بمسافة أكثر
    // مثال: 0 مدير على 1 و 2، و 2 مدير على 3 و 4 يطلع:
    // - #1 ...
    // - #2 ... (Manager, manages 2)
    //     - #3 ...
    //     - #4 ...
    private String buildTeamTree(Manager manager, String indent) {
        StringBuilder result = new StringBuilder();
        ItemIterator<Employee> iterator = manager.getIterator();
        while (iterator.hasNext()) {
            Employee member = iterator.next();
            result.append(indent).append("- #").append(member.getId())
                    .append(" ").append(member.getName());
            if (member instanceof Manager) {
                Manager subManager = (Manager) member;
                result.append(" (Manager, manages ").append(countMembers(subManager)).append(")\n");
                // نفس الدالة تنادي نفسها على المدير اللي تحته (فكرة الـ Composite)
                result.append(buildTeamTree(subManager, indent + "    "));
            } else {
                result.append(" (").append(member.getRole()).append(")\n");
            }
        }
        return result.toString();
    }

    // كم عضو مباشر عند المدير (نعدّ بالـ Iterator)
    private int countMembers(Manager manager) {
        int count = 0;
        ItemIterator<Employee> iterator = manager.getIterator();
        while (iterator.hasNext()) {
            iterator.next();
            count++;
        }
        return count;
    }

    // ★ جديد: يعرض الموظف في القوائم بشكل واضح: #الرقم الاسم (الدور) بدل الـ toString الطويل
    private static ListCellRenderer<Object> employeeRenderer() {
        return new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Employee) {
                    Employee emp = (Employee) value;
                    setText("#" + emp.getId() + " " + emp.getName() + " (" + emp.getRole() + ")");
                }
                return this;
            }
        };
    }

    private final StudentCreator studentCreator =
            new StudentCreator();

    private final TeacherCreator teacherCreator =
            new TeacherCreator();

    private final ManagerCreator managerCreator =
            new ManagerCreator();

    public static void main(String[] args) {
        // Run the application
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new SchoolManagementSystemGUI();
            }
        });


//        FinanceManager f1 = FinanceManager.getInstance();
//        FinanceManager f2 = FinanceManager.getInstance();
//
//        System.out.println(f1 == f2);
//
//        f1.recordFees(5000);
//        f2.recordSalary(2000);
//
//        System.out.println(f1.getBalance());
//        System.out.println(f2.getBalance());

    }
}
