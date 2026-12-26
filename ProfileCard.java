import javax.swing.*;
	import java.awt.*;

	public class ProfileCard {

	    public static void main(String[] args) {

	        SwingUtilities.invokeLater(() -> {

	            JFrame frame = new JFrame("Profile Card App");
	            frame.setSize(400, 480);
	            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	            frame.setLocationRelativeTo(null);

	            JPanel mainPanel = new JPanel();
	            mainPanel.setLayout(
	                new BoxLayout(mainPanel, BoxLayout.Y_AXIS)
	            );
	            mainPanel.setBackground(new Color(239, 244, 250));
	            mainPanel.setBorder(
	                BorderFactory.createEmptyBorder(20, 25, 20, 25)
	            );

	            // Profile header
	            JPanel header = new JPanel();
	            header.setLayout(
	                new BoxLayout(header, BoxLayout.Y_AXIS)
	            );
	            header.setBackground(new Color(18, 76, 140));
	            header.setBorder(
	                BorderFactory.createEmptyBorder(20, 10, 20, 10)
	            );

	            // Avatar
	            JLabel avatar = new JLabel("SL", SwingConstants.CENTER);
	            avatar.setFont(new Font("Arial", Font.BOLD, 32));
	            avatar.setForeground(new Color(18, 76, 140));
	            avatar.setOpaque(true);
	            avatar.setBackground(Color.WHITE);
	            avatar.setPreferredSize(new Dimension(65, 65));
	            avatar.setMaximumSize(new Dimension(65, 65));
	            avatar.setAlignmentX(Component.CENTER_ALIGNMENT);

	            // Name
	            JLabel name = new JLabel("Sanika Lokhande");
	            name.setFont(new Font("Arial", Font.BOLD, 24));
	            name.setForeground(Color.WHITE);
	            name.setAlignmentX(Component.CENTER_ALIGNMENT);

	            // Role
	            JLabel role = new JLabel(
	                "Computer Engineering Student"
	            );
	            role.setFont(new Font("Arial", Font.PLAIN, 15));
	            role.setForeground(Color.WHITE);
	            role.setAlignmentX(Component.CENTER_ALIGNMENT);

	            header.add(avatar);
	            header.add(Box.createVerticalStrut(12));
	            header.add(name);
	            header.add(Box.createVerticalStrut(5));
	            header.add(role);

	            // Contact details
	            JPanel details = new JPanel();
	            details.setLayout(
	                new BoxLayout(details, BoxLayout.Y_AXIS)
	            );
	            details.setBackground(Color.WHITE);
	            details.setBorder(
	                BorderFactory.createEmptyBorder(15, 20, 15, 20)
	            );

	            details.add(contactRow("Email", "sanika@example.com"));
	            details.add(new JSeparator());
	            details.add(contactRow("Phone", "+91 XXXXX XXXXX"));
	            details.add(new JSeparator());
	            details.add(contactRow("Location", "Nashik, India"));

	            mainPanel.add(header);
	            mainPanel.add(Box.createVerticalStrut(12));
	            mainPanel.add(details);

	            frame.add(mainPanel);
	            frame.setVisible(true);
	        });
	    }

	    // Method to create contact rows
	    public static JPanel contactRow(String title, String value) {

	        JPanel panel = new JPanel(new GridLayout(2, 1, 0, 3));
	        panel.setBackground(Color.WHITE);
	        panel.setBorder(
	            BorderFactory.createEmptyBorder(10, 0, 10, 0)
	        );
	        panel.setMaximumSize(new Dimension(300, 65));

	        JLabel heading = new JLabel(title);
	        heading.setFont(new Font("Arial", Font.BOLD, 14));
	        heading.setForeground(new Color(18, 76, 140));

	        JLabel info = new JLabel(value);
	        info.setFont(new Font("Arial", Font.PLAIN, 15));

	        panel.add(heading);
	        panel.add(info);

	        return panel;
	    }
	}

