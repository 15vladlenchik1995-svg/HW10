public class Main {
    public static void main(String[] args) {
        // Задание 1
        String firstName="ivan";
        String middleName="ivanovich";
        String lastName="ivanov";
        String fullName=lastName+" "+firstName+" "+middleName;
        System.out.println("Ф.И.О. сотрудника-"+fullName);
        System.out.println();
        // Задание 2
        System.out.println("Данные Ф.И.О. сотрудника для заполнения отчета-"+fullName.toUpperCase());
        System.out.println();
        // Задание 3
        fullName="Иванов Семён Семёнович";
        fullName=fullName.replace('ё','е');
        System.out.print("Данные Ф.И.О. сотрудника-"+fullName);

    }
}