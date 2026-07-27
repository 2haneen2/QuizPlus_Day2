import java.util.Date;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class Card {
    String id;
    String fingerprint ;
    Date expiryDate ;


    Card (String id,String fingerprint,Date expiryDate){
        this.id=id;
        this.expiryDate=expiryDate;
        this.fingerprint=fingerprint;

    }

    @Override
    public String toString(){
        return id + " " +fingerprint + " " + expiryDate ;
    }
}
