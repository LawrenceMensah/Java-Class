import javax.swing.JOptionPane;

public class PasswordAuth{
	public static void main(String[] args) {
		String password = "admin123";
		int attempts = 0;
		boolean success = false;
		
		while(attempts < 3) {
			String passin = JOptionPane.showInputDialog("Enter password");
			if(passin.equals(password)) {
				JOptionPane.showMessageDialog(null,"Login Successful!");
				success = true;
			}else {
				JOptionPane.showMessageDialog(null,"Incorrect Password");
			}
			attempts++;
		}
		
		if(!success) {
			JOptionPane.showMessageDialog(null,"Access denied. Too many attempts.");
		}
	}
}