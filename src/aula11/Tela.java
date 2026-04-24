package aula11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import java.awt.Color;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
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
	public Tela() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 224));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Faça o seu pedido:");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTitulo.setBounds(10, 21, 135, 14);
		contentPane.add(lblTitulo);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\fast-food_738079 (1).png"));
		lblNewLabel.setBounds(384, 11, 40, 32);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(248, 248, 255));
		panel.setBounds(10, 46, 414, 204);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JComboBox cmBoxLanche = new JComboBox();
		cmBoxLanche.setBounds(44, 33, 89, 14);
		panel.add(cmBoxLanche);
		cmBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"", "X Burguer", "X Salada", "X Bacon"}));
		
		JLabel lblLanche = new JLabel("Escolha o seu lanche:");
		lblLanche.setBounds(44, 8, 112, 14);
		panel.add(lblLanche);
		lblLanche.setFont(new Font("Tahoma", Font.PLAIN, 9));
		
		JRadioButton rdGrande = new JRadioButton("Grande");
		rdGrande.setBounds(44, 79, 55, 23);
		panel.add(rdGrande);
		rdGrande.setFont(new Font("Tahoma", Font.PLAIN, 9));
		
		JRadioButton rdMedio = new JRadioButton("Médio");
		rdMedio.setBounds(101, 79, 55, 23);
		panel.add(rdMedio);
		rdMedio.setFont(new Font("Tahoma", Font.PLAIN, 9));
		
		JRadioButton rdPequena = new JRadioButton("Pequeno");
		rdPequena.setBounds(158, 79, 67, 23);
		panel.add(rdPequena);
		rdPequena.setFont(new Font("Tahoma", Font.PLAIN, 9));
		
		JLabel lblTamanho = new JLabel("Escolha o tamanho:");
		lblTamanho.setBounds(44, 58, 109, 14);
		panel.add(lblTamanho);
		lblTamanho.setFont(new Font("Tahoma", Font.PLAIN, 9));
		
		JLabel lblBebida = new JLabel("Escolha a bebida:");
		lblBebida.setFont(new Font("Tahoma", Font.PLAIN, 9));
		lblBebida.setBounds(44, 109, 109, 14);
		panel.add(lblBebida);
		
		JComboBox cmBoxBebida = new JComboBox();
		cmBoxBebida.setModel(new DefaultComboBoxModel(new String[] {"", "Coca Cola", "Fanta", "Guaraná"}));
		cmBoxBebida.setBounds(44, 134, 89, 14);
		panel.add(cmBoxBebida);
		
		JCheckBox chckBacon = new JCheckBox("Bacon");
		chckBacon.setFont(new Font("Tahoma", Font.PLAIN, 9));
		chckBacon.setBounds(44, 180, 55, 14);
		panel.add(chckBacon);
		
		JCheckBox chckCheddar = new JCheckBox("Cheddar");
		chckCheddar.setFont(new Font("Tahoma", Font.PLAIN, 9));
		chckCheddar.setBounds(101, 180, 61, 14);
		panel.add(chckCheddar);
		
		JCheckBox chckPicles = new JCheckBox("Picles");
		chckPicles.setFont(new Font("Tahoma", Font.PLAIN, 9));
		chckPicles.setBounds(164, 180, 97, 14);
		panel.add(chckPicles);
		
		JButton btnPedir = new JButton("Pedir");
		btnPedir.setForeground(new Color(240, 248, 255));
		btnPedir.setBackground(new Color(139, 0, 0));
		btnPedir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnPedir.setBounds(297, 171, 89, 23);
		panel.add(btnPedir);
		
		JLabel lblAdicionais = new JLabel("Adicionais:");
		lblAdicionais.setFont(new Font("Tahoma", Font.PLAIN, 9));
		lblAdicionais.setBounds(44, 159, 67, 14);
		panel.add(lblAdicionais);
		
		JLabel lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\fast-food-icons-freeburger_107425.png"));
		lblNewLabel_1.setBounds(10, 8, 36, 23);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("New label");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\fast-food-icons-freemilkshake_107420.png"));
		lblNewLabel_2.setBounds(10, 109, 36, 32);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("New label");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\fast-food-icons-freepotato_107423.png"));
		lblNewLabel_3.setBounds(9, 58, 29, 33);
		panel.add(lblNewLabel_3);

	}
}
