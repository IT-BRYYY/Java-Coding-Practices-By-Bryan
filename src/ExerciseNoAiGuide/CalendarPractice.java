package ExerciseNoAiGuide;

import java.sql.SQLOutput;
import java.util.*;

public class CalendarPractice {
    public static void main(String []args){
        Calendar c = new GregorianCalendar(1997, 11, 25);


        String [] dayNames = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY" };


        System.out.println(c.get(Calendar.YEAR) +
                "-" + (c.get(Calendar.MONTH ) + 1 )+ "-"
                + c.get(Calendar.DAY_OF_MONTH)) ;

        System.out.println(c.get(Calendar.YEAR) + "-"
                         + (c.get(Calendar.MONTH) + 1) + "-"
                         + c.get(Calendar.DAY_OF_MONTH) + " is "
                        + dayNames[c.get(Calendar.DAY_OF_WEEK) -1 ]);
    }


}
