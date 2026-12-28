package ExerciseNoAiGuide;

import java.sql.SQLOutput;
import java.util.*;

public class CalendarPractice {
    public static void main(String []args){
        Calendar c = new GregorianCalendar(2024, 1, 1);
        Calendar p = new GregorianCalendar(2026, 1, 20);

        int o = new GregorianCalendar(2026, 12, 25).get(Calendar.MONTH);


        String [] dayNames = {"MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY" };


        System.out.println(c.get(Calendar.YEAR) +
                "-" + (c.get(Calendar.MONTH ) + 1 )+ "-"
                + c.get(Calendar.DAY_OF_MONTH)) ;

        System.out.println(c.get(Calendar.YEAR) + "-"
                         + (c.get(Calendar.MONTH) + 1) + "-"
                         + c.get(Calendar.DAY_OF_MONTH) + " is "
                        + dayNames[c.get(Calendar.DAY_OF_WEEK) -1 ]);



        //c.add(Calendar.DAY_OF_WEEK, 5);
        //System.out.println(c.get(Calendar.YEAR) + "-" + (c.get(Calendar.MONTH) + 1) + "-" + c.get(Calendar.DAY_OF_MONTH));


        //c.add(Calendar.DAY_OF_MONTH, -5);
        //System.out.println(c.get(Calendar.YEAR) + "-" + (c.get(Calendar.MONTH) + 1) + "-" + c.get(Calendar.DAY_OF_MONTH));


        //System.out.println(c.getActualMaximum(Calendar.DAY_OF_MONTH));
        //System.out.println(p.getActualMaximum(Calendar.DAY_OF_MONTH));

        System.out.println(o);

        System.out.println(c.get(Calendar.YEAR) + "-" + (c.get(Calendar.MONTH) + 1) + "-" + c.get(Calendar.DAY_OF_MONTH) + ":  "
                + c.get(Calendar.HOUR_OF_DAY) + ":" + c.get(Calendar.MINUTE) + ":" + c.get(Calendar.SECOND));
    }


}
