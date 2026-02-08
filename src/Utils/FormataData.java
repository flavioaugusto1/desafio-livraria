package Utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormataData {

    public static String formataData(LocalDate data){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data.format(formatter);
    }

}
