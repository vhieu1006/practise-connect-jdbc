package Gui;

import javax.swing.SwingUtilities;

public class AppLaucher {
public static void main(String[] args) {
	SwingUtilities.invokeLater(new Runnable() {
		
		@Override
		public void run() {
			new FaceGUI().setVisible(true);
			
		}
	});
}
}
