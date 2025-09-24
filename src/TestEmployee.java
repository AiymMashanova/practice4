public class TestEmployee {
    public static void main(String[] args) {
        Employee e1 = new Employee(8, "Питер", "Тан", 2500);
        System.out.println(e1);

        e1.setSalary(999);
        System.out.println(e1);

        System.out.println("идентификатор: " + e1.getId());
        System.out.println("имя: " + e1.getFirstName());
        System.out.println("фамилия: " + e1.getLastName());
        System.out.println("зарплата: " + e1.getSalary());

        System.out.println("Имя: " + e1.getName());
        System.out.println("Годовая зарплата: " + e1.getAnnualSalary());

        System.out.println(e1.raiseSalary(10));
        System.out.println(e1);
    }
}
