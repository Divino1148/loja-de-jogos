  package gamesshop;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextPane;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.Toolkit;
import javax.swing.JTextArea;

public class telaCatalago {

	private JFrame frame;
	JTextArea mostrarCarrinho;
	ArrayList <String>carrinho = new ArrayList<>();
	JLabel lbltotal;
	double total=0;
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					telaCatalago window = new telaCatalago();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public telaCatalago() {
		initialize();
	}
	public void visivel() {
		telaCatalago window = new telaCatalago();
		window.frame.setVisible(true);
	}
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setIconImage(Toolkit.getDefaultToolkit().getImage(telaCatalago.class.getResource("/gamesshop/imagens/2da2ea5c2173da9ffc4d09a2bd8f04be-_1_.png")));
		frame.setBounds(100, 100, 1318, 797);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnNewButton_6 = new JButton("");
		btnNewButton_6.setContentAreaFilled(false);
		btnNewButton_6.setBorderPainted(false);
		btnNewButton_6.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/Size=small, State=idle, Icon=true (2).png")));
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog
				(null,"Pix: isaacgadelhafreire@gmail.com","Pix",-1);
				banco_dados bd = new banco_dados();
				bd.conectar();
				if(bd.estaConectado()) {
					bd.salvarVenda(carrinho);
					frame.dispose();
				}else {
					JOptionPane.showMessageDialog(null, "Erro", "Aviso!", -1);
				}
				
			}
		});
		
		JButton btnNewButton_6_2 = new JButton("");
		btnNewButton_6_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog
				(null,"Pagamento realizado com sucesso","Debíto",-1);
			}
		});
		btnNewButton_6_2.setContentAreaFilled(false);
		btnNewButton_6_2.setBorderPainted(false);
		btnNewButton_6_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/Size=small, State=idle, Icon=true (1).png")));
		btnNewButton_6_2.setForeground(Color.GREEN);
		btnNewButton_6_2.setFont(new Font("Tahoma", Font.PLAIN, 24));
		btnNewButton_6_2.setBounds(727, 671, 124, 40);
		frame.getContentPane().add(btnNewButton_6_2);
		
		JButton btnNewButton_6_1 = new JButton("");
		btnNewButton_6_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog
				(null,"Pagamento realizado com sucesso","Credíto",-1);
			}
		});
		btnNewButton_6_1.setContentAreaFilled(false);
		btnNewButton_6_1.setBorderPainted(false);
		btnNewButton_6_1.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (3).png")));
		btnNewButton_6_1.setForeground(new Color(0, 0, 0));
		btnNewButton_6_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		btnNewButton_6_1.setBounds(725, 722, 129, 34);
		frame.getContentPane().add(btnNewButton_6_1);
		btnNewButton_6.setForeground(new Color(0, 255, 0));
		btnNewButton_6.setFont(new Font("Tahoma", Font.PLAIN, 24));
		btnNewButton_6.setBounds(745, 620, 89, 43);
		frame.getContentPane().add(btnNewButton_6);
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/Forza_Horizon.png")));
		lblNewLabel_5.setBounds(10, 11, 100, 100);
		frame.getContentPane().add(lblNewLabel_5);
		
		JLabel lblNewLabel_1_1 = new JLabel("");
		lblNewLabel_1_1.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/poppy play time 5,jpg.png")));
		lblNewLabel_1_1.setBounds(10, 496, 100, 100);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_2_1 = new JLabel("");
		lblNewLabel_2_1.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/poppy play time 1.png")));
		lblNewLabel_2_1.setBounds(10, 261, 100, 100);
		frame.getContentPane().add(lblNewLabel_2_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/battlefield 6.png")));
		lblNewLabel.setBounds(180, 11, 100, 100);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/poppy play time 2.png")));
		lblNewLabel_2.setBounds(180, 261, 100, 100);
		frame.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/red dead.png")));
		lblNewLabel_3.setBounds(180, 496, 100, 100);
		frame.getContentPane().add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/the last of us.png")));
		lblNewLabel_4.setBounds(573, 496, 100, 100);
		frame.getContentPane().add(lblNewLabel_4);
		
		JLabel lblNewLabel_6 = new JLabel("");
		lblNewLabel_6.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/call of duty.png")));
		lblNewLabel_6.setBounds(369, 11, 100, 100);
		frame.getContentPane().add(lblNewLabel_6);
		
		JLabel lblNewLabel_1_2 = new JLabel("");
		lblNewLabel_1_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/fc 26.png")));
		lblNewLabel_1_2.setBounds(573, 11, 100, 100);
		frame.getContentPane().add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_2_2 = new JLabel("");
		lblNewLabel_2_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/poppy play time 3.png")));
		lblNewLabel_2_2.setBounds(369, 261, 100, 100);
		frame.getContentPane().add(lblNewLabel_2_2);
		
		JLabel lblNewLabel_3_2 = new JLabel("");
		lblNewLabel_3_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/poppy play time 4.png")));
		lblNewLabel_3_2.setBounds(573, 261, 100, 100);
		frame.getContentPane().add(lblNewLabel_3_2);
		
		JLabel lblNewLabel_4_1 = new JLabel("");
		lblNewLabel_4_1.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/the last of us 2.png")));
		lblNewLabel_4_1.setBounds(369, 496, 100, 100);
		frame.getContentPane().add(lblNewLabel_4_1);
		
		JTextPane txtpnPoppyPlayTime5 = new JTextPane();
		txtpnPoppyPlayTime5.setBackground(new Color(255, 255, 255));
		txtpnPoppyPlayTime5.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnPoppyPlayTime5.setText("Poppy \r\nPlay Time 5");
		txtpnPoppyPlayTime5.setEditable(false);
		txtpnPoppyPlayTime5.setBounds(10, 602, 100, 44);
		frame.getContentPane().add(txtpnPoppyPlayTime5);
		
		JTextPane txtpnPoppyPlayTime1 = new JTextPane();
		txtpnPoppyPlayTime1.setText("Poppy \r\nPlay Time 1\r\n");
		txtpnPoppyPlayTime1.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnPoppyPlayTime1.setEditable(false);
		txtpnPoppyPlayTime1.setBackground(Color.WHITE);
		txtpnPoppyPlayTime1.setBounds(10, 366, 100, 44);
		frame.getContentPane().add(txtpnPoppyPlayTime1);
		
		JTextPane txtpnPoppyPlayTime2 = new JTextPane();
		txtpnPoppyPlayTime2.setText("Poppy \r\nPlay Time 2\r\n");
		txtpnPoppyPlayTime2.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnPoppyPlayTime2.setEditable(false);
		txtpnPoppyPlayTime2.setBackground(Color.WHITE);
		txtpnPoppyPlayTime2.setBounds(180, 366, 100, 44);
		frame.getContentPane().add(txtpnPoppyPlayTime2);
		
		JTextPane txtpnPoppyPlayTime3 = new JTextPane();
		txtpnPoppyPlayTime3.setText("Poppy \r\nPlay Time 3\r\n");
		txtpnPoppyPlayTime3.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnPoppyPlayTime3.setEditable(false);
		txtpnPoppyPlayTime3.setBackground(Color.WHITE);
		txtpnPoppyPlayTime3.setBounds(369, 366, 100, 44);
		frame.getContentPane().add(txtpnPoppyPlayTime3);
		
		JTextPane txtpnPoppyPlayTime4 = new JTextPane();
		txtpnPoppyPlayTime4.setText("Poppy \r\nPlay Time 4");
		txtpnPoppyPlayTime4.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnPoppyPlayTime4.setEditable(false);
		txtpnPoppyPlayTime4.setBackground(Color.WHITE);
		txtpnPoppyPlayTime4.setBounds(573, 366, 100, 44);
		frame.getContentPane().add(txtpnPoppyPlayTime4);
		
		JTextPane txtpnRedDeadRedemption = new JTextPane();
		txtpnRedDeadRedemption.setText("Red Dead\r\nRedemption II");
		txtpnRedDeadRedemption.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnRedDeadRedemption.setEditable(false);
		txtpnRedDeadRedemption.setBackground(Color.WHITE);
		txtpnRedDeadRedemption.setBounds(180, 602, 114, 44);
		frame.getContentPane().add(txtpnRedDeadRedemption);
		
		JTextPane txtpnTheLestOf2 = new JTextPane();
		txtpnTheLestOf2.setText("The Lest Of Us\r\nPart 2");
		txtpnTheLestOf2.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnTheLestOf2.setEditable(false);
		txtpnTheLestOf2.setBackground(Color.WHITE);
		txtpnTheLestOf2.setBounds(369, 602, 129, 44);
		frame.getContentPane().add(txtpnTheLestOf2);
		
		JTextPane txtFC = new JTextPane();
		txtFC.setText("EA FC 26");
		txtFC.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtFC.setEditable(false);
		txtFC.setBackground(Color.WHITE);
		txtFC.setBounds(573, 116, 100, 44);
		frame.getContentPane().add(txtFC);
		
		JTextPane txtCallOfDuty = new JTextPane();
		txtCallOfDuty.setText("Call of Duty");
		txtCallOfDuty.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtCallOfDuty.setEditable(false);
		txtCallOfDuty.setBackground(Color.WHITE);
		txtCallOfDuty.setBounds(369, 116, 100, 44);
		frame.getContentPane().add(txtCallOfDuty);
		
		JTextPane txtpnBattelefild = new JTextPane();
		txtpnBattelefild.setText("BATTELEFILD 6");
		txtpnBattelefild.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnBattelefild.setEditable(false);
		txtpnBattelefild.setBackground(Color.WHITE);
		txtpnBattelefild.setBounds(180, 116, 129, 44);
		frame.getContentPane().add(txtpnBattelefild);
		
		JTextPane txtpnForzaHorazon = new JTextPane();
		txtpnForzaHorazon.setText("Forza\r\nHorazon 5");
		txtpnForzaHorazon.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnForzaHorazon.setEditable(false);
		txtpnForzaHorazon.setBackground(new Color(255, 255, 255));
		txtpnForzaHorazon.setBounds(10, 116, 100, 44);
		frame.getContentPane().add(txtpnForzaHorazon);
		
		JTextPane txtpnTheLestOf1 = new JTextPane();
		txtpnTheLestOf1.setText("The Lest Of Us\r\nPart 1\r\n");
		txtpnTheLestOf1.setFont(new Font("Tahoma", Font.BOLD, 15));
		txtpnTheLestOf1.setEditable(false);
		txtpnTheLestOf1.setBackground(Color.WHITE);
		txtpnTheLestOf1.setBounds(573, 602, 129, 44);
		frame.getContentPane().add(txtpnTheLestOf1);
		
		JButton btnNewButton = new JButton("");
		btnNewButton.setContentAreaFilled(false);
		btnNewButton.setBorderPainted(false);
		btnNewButton.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 60.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Poppy Play Time 5 - 60,00");
				atualizarCarrinho();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton.setBounds(-24, 682, 168, 63);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("\r\n\r\n");
		btnNewButton_1.setContentAreaFilled(false);
		btnNewButton_1.setBorderPainted(false);
		btnNewButton_1.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 22.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Poppy Play  Time 1 - 22,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_1.setBounds(-2, 435, 146, 63);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("");
		btnNewButton_2.setContentAreaFilled(false);
		btnNewButton_2.setBorderPainted(false);
		btnNewButton_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 250.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Forza Horazon 5 - R$ 250,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_2.setBounds(-13, 205, 146, 63);
		frame.getContentPane().add(btnNewButton_2);
		
		JButton btnNewButton_2_1 = new JButton("");
		btnNewButton_2_1.setContentAreaFilled(false);
		btnNewButton_2_1.setBorderPainted(false);
		btnNewButton_2_1.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_2_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 350.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("BATTELEFILD 6 - 350,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_2_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_2_1.setBounds(180, 205, 143, 60);
		frame.getContentPane().add(btnNewButton_2_1);
		
		JButton btnNewButton_3 = new JButton("");
		btnNewButton_3.setContentAreaFilled(false);
		btnNewButton_3.setBorderPainted(false);
		btnNewButton_3.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 170.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Red Dead Redemption II - 170,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_3.setBounds(180, 682, 129, 63);
		frame.getContentPane().add(btnNewButton_3);
		
		JButton btnNewButton_1_1 = new JButton("");
		btnNewButton_1_1.setContentAreaFilled(false);
		btnNewButton_1_1.setBorderPainted(false);
		btnNewButton_1_1.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 30.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Poppy Play Time 2 - 30,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_1_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_1_1.setBounds(180, 435, 129, 54);
		frame.getContentPane().add(btnNewButton_1_1);
		
		JButton btnNewButton_2_2 = new JButton("");
		btnNewButton_2_2.setContentAreaFilled(false);
		btnNewButton_2_2.setBorderPainted(false);
		btnNewButton_2_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_2_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 340.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Call Of Duty - 340,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_2_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_2_2.setBounds(369, 205, 129, 55);
		frame.getContentPane().add(btnNewButton_2_2);
		
		JButton btnNewButton_4 = new JButton("");
		btnNewButton_4.setContentAreaFilled(false);
		btnNewButton_4.setBorderPainted(false);
		btnNewButton_4.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 370.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("The Lest Of Us Part 2 - 370,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_4.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_4.setBounds(369, 680, 143, 65);
		frame.getContentPane().add(btnNewButton_4);
		
		JButton btnNewButton_1_2 = new JButton("");
		btnNewButton_1_2.setContentAreaFilled(false);
		btnNewButton_1_2.setBorderPainted(false);
		btnNewButton_1_2.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 40.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Poppy Play Time 3 - 40,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_1_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_1_2.setBounds(369, 433, 128, 65);
		frame.getContentPane().add(btnNewButton_1_2);
		
		JButton btnNewButton_2_3 = new JButton("");
		btnNewButton_2_3.setContentAreaFilled(false);
		btnNewButton_2_3.setBorderPainted(false);
		btnNewButton_2_3.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_2_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 380.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("EA FC 26 - 380,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_2_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_2_3.setBounds(557, 205, 129, 54);
		frame.getContentPane().add(btnNewButton_2_3);
		
		JButton btnNewButton_5 = new JButton("");
		btnNewButton_5.setContentAreaFilled(false);
		btnNewButton_5.setBorderPainted(false);
		btnNewButton_5.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 260.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("The Lest Of Us Part 1 = 260,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_5.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_5.setBounds(573, 682, 129, 63);
		frame.getContentPane().add(btnNewButton_5);
		
		JButton btnNewButton_1_3 = new JButton("");
		btnNewButton_1_3.setContentAreaFilled(false);
		btnNewButton_1_3.setBorderPainted(false);
		btnNewButton_1_3.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/comicLight Button (2).png")));
		btnNewButton_1_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				total = total + 50.00;
				lbltotal.setText(String.valueOf(String.format("%.2f", total)));
				carrinho.add("Poppy Play Time 4 - 50,00");
				atualizarCarrinho();
			}
		});
		btnNewButton_1_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		btnNewButton_1_3.setBounds(557, 435, 129, 52);
		frame.getContentPane().add(btnNewButton_1_3);
		
		JLabel txtpresoPoppy = new JLabel("R$ 22,00");
		txtpresoPoppy.setForeground(new Color(255, 255, 255));
		txtpresoPoppy.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoPoppy.setBounds(10, 421, 100, 14);
		frame.getContentPane().add(txtpresoPoppy);
		
		JLabel txtpresoForza = new JLabel("R$ 250,00");
		txtpresoForza.setForeground(new Color(255, 255, 255));
		txtpresoForza.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoForza.setBounds(10, 178, 100, 14);
		frame.getContentPane().add(txtpresoForza);
		
		JLabel txtpresoPoppy5 = new JLabel("R$ 60,00");
		txtpresoPoppy5.setForeground(new Color(255, 255, 255));
		txtpresoPoppy5.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoPoppy5.setBounds(10, 657, 100, 14);
		frame.getContentPane().add(txtpresoPoppy5);
		
		JLabel txtpresoRed = new JLabel("R$ 170,00");
		txtpresoRed.setForeground(new Color(255, 255, 255));
		txtpresoRed.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoRed.setBounds(180, 657, 100, 14);
		frame.getContentPane().add(txtpresoRed);
		
		JLabel txtpresoPoppy2 = new JLabel("R$ 30,00");
		txtpresoPoppy2.setForeground(new Color(255, 255, 255));
		txtpresoPoppy2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoPoppy2.setBounds(180, 421, 100, 14);
		frame.getContentPane().add(txtpresoPoppy2);
		
		JLabel txtpresoBattelefild6 = new JLabel("R$ 350,00");
		txtpresoBattelefild6.setForeground(new Color(255, 255, 255));
		txtpresoBattelefild6.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoBattelefild6.setBounds(180, 178, 100, 14);
		frame.getContentPane().add(txtpresoBattelefild6);
		
		JLabel txtpresoThe2 = new JLabel("R$ 370,00");
		txtpresoThe2.setForeground(new Color(255, 255, 255));
		txtpresoThe2.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoThe2.setBounds(369, 655, 100, 14);
		frame.getContentPane().add(txtpresoThe2);
		
		JLabel txtpresoPoppy3 = new JLabel("R$ 40,00");
		txtpresoPoppy3.setForeground(new Color(255, 255, 255));
		txtpresoPoppy3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoPoppy3.setBounds(369, 421, 100, 14);
		frame.getContentPane().add(txtpresoPoppy3);
		
		JLabel txtpresoCall = new JLabel("R$ 340,00");
		txtpresoCall.setForeground(new Color(255, 255, 255));
		txtpresoCall.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoCall.setBounds(369, 178, 100, 14);
		frame.getContentPane().add(txtpresoCall);
		
		JLabel txtpresothe1 = new JLabel("R$ 260,00");
		txtpresothe1.setForeground(new Color(255, 255, 255));
		txtpresothe1.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresothe1.setBounds(573, 657, 100, 14);
		frame.getContentPane().add(txtpresothe1);
		
		JLabel txtpresoPoppy4 = new JLabel("R$ 50,00");
		txtpresoPoppy4.setForeground(new Color(255, 255, 255));
		txtpresoPoppy4.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoPoppy4.setBounds(573, 421, 100, 14);
		frame.getContentPane().add(txtpresoPoppy4);
		
		JLabel txtpresoFC = new JLabel("R$ 380,00");
		txtpresoFC.setForeground(new Color(255, 255, 255));
		txtpresoFC.setFont(new Font("Tahoma", Font.PLAIN, 18));
		txtpresoFC.setBounds(573, 178, 100, 14);
		frame.getContentPane().add(txtpresoFC);
		
		mostrarCarrinho = new JTextArea();
		mostrarCarrinho.setFont(new Font("Monospaced", Font.BOLD, 18));
		JScrollPane scrollPane = new JScrollPane(mostrarCarrinho);
		frame.getContentPane().add(scrollPane);
		mostrarCarrinho.setEditable(false);
		scrollPane.setBounds(725, 11, 568, 600);
		
		lbltotal = new JLabel("");
		lbltotal.setForeground(new Color(255, 255, 255));
		lbltotal.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lbltotal.setBounds(1080, 655, 176, 75);
		frame.getContentPane().add(lbltotal);
		lbltotal.setText(String.valueOf(total));
		
		JLabel lblNewLabel_1 = new JLabel("Total: R$");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel_1.setBounds(935, 655, 292, 75);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_7 = new JLabel("");
		lblNewLabel_7.setIcon(new ImageIcon(telaCatalago.class.getResource("/gamesshop/imagens/download (4) (3).jpg")));
		lblNewLabel_7.setBounds(0, 0, 1302, 758);
		frame.getContentPane().add(lblNewLabel_7);
	}
	public void atualizarCarrinho() {
		mostrarCarrinho.setText("");
		for(int i = 0;i<carrinho.size();i++) {
			mostrarCarrinho.append(carrinho.get(i)+"\n");
		}
	}
}
