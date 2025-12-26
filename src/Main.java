//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    // 1th task

    String firstName = "Ivan";
    String middleName = "Ivanovich";
    String lastName = "Ivanov";
    String fullName =  lastName + " "+ firstName + " " +  middleName;
    System.out.println("Ф.И.О. сотрудника — " + fullName);

    //2nd task
    String upperCaseFullName = fullName.toUpperCase();
    System.out.println("Данные Ф.И.О. сотрудника для заполнения отчета — " + upperCaseFullName);


    //3rd task

    String fullName3 = "Иванов Семён Семёнович";
    String repFullName = fullName3.replace('ё', 'е');
    System.out.println("Данные Ф.И.О. сотрудника  — " + repFullName);


}
