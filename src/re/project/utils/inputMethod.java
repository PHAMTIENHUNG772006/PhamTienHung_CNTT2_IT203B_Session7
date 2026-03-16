package re.project.utils;
import re.project.validate.*;

import java.util.Scanner;

public class inputMethod {

    public static String inputString(String message){
        do {
            System.out.println(message);
            String value = input().nextLine();
            if(inputValitator.isBlank(value)){
                System.out.println("Không được để trống dữ liệu");
            }else {
                return value;
            }
        }while (true);
    }


    private static Scanner input(){
        return new Scanner(System.in);
    }
}
