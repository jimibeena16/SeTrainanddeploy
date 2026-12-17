package demo;

import java.awt.Robot;
import java.awt.event.KeyEvent;

public class RobotDemo {
    public static void main(String[] args) throws Exception {

        Robot robot = new Robot();

        // Press Enter
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        System.out.println("Enter key pressed");
    }
}