import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // ****************************** Task1 - A- *******************************************************//
        System.out.println("********** Task1 - A - *************");
        List<Employee> employeeList = getEmployeeList();

        //Task1 -A -1-
        String idEmployees = employeeList.stream().map(employee -> String.valueOf(employee.employeeId)).collect(Collectors.joining(","));
        System.out.println(idEmployees);


        //Task1 -A -2-


        Map<Long,Employee> employeeMap2 = employeeList.stream().collect(Collectors.toMap(employee -> employee.employeeId , employee -> employee));
        System.out.println(employeeMap2);

        //Task1 -A -3-
        Map<Position,List<Employee>> employeesByPostion =employeeList.stream().collect(Collectors.groupingBy(employee -> employee.position));
        System.out.println(employeesByPostion);



        // ****************************** Task1 - B - *******************************************************//
        System.out.println("********** Task1 - B - *************");
        Card card1 = new Card("C1","FP100",new GregorianCalendar(2026,Calendar.AUGUST,12).getTime());
        Card card2 = new Card("C2","FP200",new GregorianCalendar(2022,Calendar.DECEMBER,10).getTime());
        Card card3 = new Card("C3","FP100",new GregorianCalendar(2020,Calendar.FEBRUARY,3).getTime());


        List<Card> cardList = new ArrayList<>();

        cardList.add(card1);
        cardList.add(card2);
        cardList.add(card3);


        Map<String,Card> newestCardsByFingerprint=
        cardList.stream().collect(Collectors.toMap(card -> card.fingerprint,
                                                   card -> card ,
                                                   (oldcard,newcard)-> {if (newcard.expiryDate.after(oldcard.expiryDate))
                                                                                            {
                                                                                            return newcard;}
                                                                                            else { return oldcard; }} ) );

        System.out.println(newestCardsByFingerprint);


    }

    private static List<Employee> getEmployeeList() {
        Employee employee1 = new Employee("Haneen","Qaisi",1220201L,new GregorianCalendar(2004,Calendar.AUGUST,13).getTime(), Position.BE);
        Employee employee2 =  new Employee("Asma","Qaisi",116201L,new GregorianCalendar(1998,Calendar.DECEMBER,10).getTime(), Position.FE);
        Employee employee3 =  new Employee("Mohammad","Qaisi",120201L,new GregorianCalendar(2001,Calendar.APRIL,6).getTime(), Position.QA);
        Employee employee4 =  new Employee("Yousef","Qaisi",125201L,new GregorianCalendar(2008,Calendar.JANUARY,27).getTime(), Position.HR);


        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(employee1);
        employeeList.add(employee2);
        employeeList.add(employee3);
        employeeList.add(employee4);
        return employeeList;
    }
}