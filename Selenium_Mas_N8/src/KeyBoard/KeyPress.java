package KeyBoard;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;

public class KeyPress {

	public static void main(String[] args) throws AWTException, IOException, InterruptedException {

		Robot r = new Robot();

		Runtime.getRuntime().exec("notepad");
		Thread.sleep(2000);

		r.keyPress(KeyEvent.VK_A);
		r.keyPress(KeyEvent.VK_B);
		r.keyPress(KeyEvent.VK_C);
		r.keyPress(KeyEvent.VK_D);

	}

}
