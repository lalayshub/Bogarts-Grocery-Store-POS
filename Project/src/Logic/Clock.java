/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;
import javax.swing.Timer;

public class Clock {

    public static void startClock(JLabel Time, JLabel Date) {

        Timer timer = new javax.swing.Timer(1000, e -> {//refresh the displayed time kasi if wala it will only show the static time the program was run //
            LocalDateTime currentDateTime = LocalDateTime.now();

            Time.setText(currentDateTime.format(DateTimeFormatter.ofPattern(" hh:mm a")));
            Date.setText(currentDateTime.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));
        });
        timer.start();
    }
}
