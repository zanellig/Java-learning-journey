package ch01.sec03;

public class StaticDemo {
    public class Calendar {
        final static int DAYS_PER_WEEK = 7;
        // necesito encontrar una manera de declarar variables estáticas privadas. `private` no hace nada acá.
        // capaz más adelante en el libro se ve esto.
        final static String[] DAYNAMES = {
            "Domingo",
            "Lunes",
            "Martes",
            "Miércoles",
            "Jueves",
            "Viernes",
            "Sábado"
        };

        public static String getDayname(byte weekday) {
            if (weekday < 0 | weekday > 6) {
                throw new Error(weekday + " is not a valid weekday.");
            }
            return DAYNAMES[weekday];
        }

        
    }

    public static void main () {
        System.out.println(Calendar.getDayname((byte)6));
    
    }
}
