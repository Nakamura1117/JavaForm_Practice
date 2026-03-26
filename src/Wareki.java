import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class Wareki extends JFrame {

	private static final long serialVersionUID = 1L;
	//	private JPanel contentPane;
	//	private JTextField inputField;
	//	private JLabel seireki;
	//	private JLabel wareki;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Wareki frame = new Wareki();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Wareki() {

		String path = "wareki.csv";
		Map<String, String> warekiMap = new HashMap<>();

		//		Map<String, String> warekiMap;
		try (BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] data = line.split(",");
				if (data.length == 2) {
					warekiMap.put(data[0].trim(), data[1].trim());
				}
			}

		} catch (IOException e) {

			e.printStackTrace();

		}

		setTitle("Western2Wareki");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 429, 249);
		JPanel contentPane;
		contentPane = new JPanel();
		//		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel seireki;
		seireki = new JLabel("西暦");
		seireki.setFont(new Font("MS UI Gothic", Font.PLAIN, 16));
		seireki.setHorizontalAlignment(SwingConstants.CENTER);
		seireki.setBounds(52, 40, 50, 27);
		contentPane.add(seireki);

		JLabel wareki;
		wareki = new JLabel("和暦");
		wareki.setFont(new Font("MS UI Gothic", Font.PLAIN, 16));
		wareki.setHorizontalAlignment(SwingConstants.CENTER);
		wareki.setBounds(53, 92, 50, 27);
		contentPane.add(wareki);

		JLabel resultLabel = new JLabel("");
		resultLabel.setForeground(new Color(0, 0, 0));
		resultLabel.setFont(new Font("MS UI Gothic", Font.PLAIN, 16));
		resultLabel.setBackground(new Color(255, 255, 255));
		resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
		resultLabel.setBounds(115, 85, 199, 39);
		LineBorder border = new LineBorder(Color.black, 1, true);
		resultLabel.setBorder(border);
		resultLabel.setOpaque(true);
		contentPane.add(resultLabel);

		JTextField inputField;
		inputField = new JTextField();
		inputField.setToolTipText("");
		inputField.setHorizontalAlignment(SwingConstants.CENTER);
		inputField.setFont(new Font("MS UI Gothic", Font.PLAIN, 16));
		inputField.setBounds(115, 33, 199, 42);
		contentPane.add(inputField);
		inputField.setColumns(10);

		JButton changeButton = new JButton("変換する");

		changeButton.setBounds(223, 147, 91, 39);
		changeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String result = warekiMap.get(inputField.getText());
				if (result == null) {
					result = "判定できませんでした";
				}
				resultLabel.setText(result);
			}

		});
		contentPane.add(changeButton);

		getRootPane().setDefaultButton(changeButton);

	}
}
