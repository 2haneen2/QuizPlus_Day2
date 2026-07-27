import java.net.http.HttpResponse;
import java.util.Date;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.ArrayList;
import java.util.List;

public class Employee {
    String firstName;
    String lastName;
    Long employeeId;
    Date birthDate;
    Position position;

    Employee (String firstName, String lastName,Long employeeId,Date birthDate ,Position position){
        this.firstName = firstName;
        this.lastName = lastName;
        this.employeeId = employeeId;
        this.birthDate = birthDate;
        this.position = position;
    }
    @Override
    public String toString(){
        return firstName + " " +lastName + " " + employeeId + " " + birthDate + " " + position;
    }



}
