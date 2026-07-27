import java.util.Date;
import java.util.Calendar;
import java.util.GregorianCalendar;import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee1 = new Employee("Haneen","Qaisi",1220201L,new GregorianCalendar(2004,Calendar.AUGUST,13).getTime(), Position.BE);
        Employee employee2 =  new Employee("Asma","Qaisi",116201L,new GregorianCalendar(1998,Calendar.DECEMBER,10).getTime(), Position.FE);
        Employee employee3 =  new Employee("Mohammad","Qaisi",120201L,new GregorianCalendar(2001,Calendar.APRIL,6).getTime(), Position.QA);
        Employee employee4 =  new Employee("Yousef","Qaisi",125201L,new GregorianCalendar(2008,Calendar.JANUARY,27).getTime(), Position.HR);


        List<Employee> employeeList = new ArrayList<>();

        employeeList.add(employee1);
        employeeList.add(employee2);
        employeeList.add(employee3);
        employeeList.add(employee4);

/*
         List<String> employeeNames = employeeList.stream().map(employee -> employee.firstName).collect(Collectors.toList());
        System.out.println(employeeNames);

        List<Employee> filteredEmployees = employeeList.stream().filter( employee -> employee.position == Position.BE).collect(Collectors.toList());
        System.out.println(filteredEmployees);

        List<Employee> filterWithH = employeeList.stream().filter(employee -> employee.firstName.startsWith("H")).collect(Collectors.toList());
        System.out.println(filterWithH);

        List<Employee> filterWithIDs1 = employeeList.stream().filter(employee -> String.valueOf(employee.employeeId).startsWith("1")).collect(Collectors.toList());
        System.out.println(filterWithIDs1);
*/

        //Task1 -A -1-
        String idEmployees = employeeList.stream().map(employee -> String.valueOf(employee.employeeId)).collect(Collectors.joining(","));
        System.out.println(idEmployees);


        //Task1 -A -2-
        Map<Long,Employee> employeeMap = new HashMap<>();

        employeeMap.put(employee1.employeeId,employee1);
        employeeMap.put(employee2.employeeId,employee2);
        employeeMap.put(employee1.employeeId,employee3);
        employeeMap.put(employee1.employeeId,employee4);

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

/*
        if(card1.expiryDate.after(card2.expiryDate)){
            System.out.println(card1);
        }
        else {
            System.out.println(card2);
        }*/

        List<Card> cardList = new ArrayList<>();

        cardList.add(card1);
        cardList.add(card2);
        cardList.add(card3);
        System.out.println(cardList);

        Map<String,Card> cardMap = new HashMap<>();

        cardMap.put(card1.fingerprint,card1);
        cardMap.put(card2.fingerprint,card2);
        cardMap.put(card3.fingerprint,card3);


      //  System.out.println(cardMap);


        Map<String,Card> newestCardsByFingerprint=
        cardList.stream().collect(Collectors.toMap(card -> card.fingerprint,
                                                   card -> card ,
                                                   (oldcard,newcard)-> {if (newcard.expiryDate.after(oldcard.expiryDate))
                                                                                            {
                                                                                            return newcard;}
                                                                                            else { return oldcard; }} ) );

        System.out.println(newestCardsByFingerprint);




    }
}