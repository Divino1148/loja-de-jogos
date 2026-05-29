package gamesshop;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Toolkit;
import javax.swing.JPasswordField;
import javax.swing.JCheckBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Color;

public class gamershop {

	private JFrame frmLogar;
	private JTextField txtUsuario;
	private JPasswordField txtsenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					gamershop window = new gamershop();
					window.frmLogar.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public gamershop() {
		initialize();
	}
	public void visivel() {
		gamershop window = new gamershop();
		window.frmLogar.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmLogar = new JFrame();
		frmLogar.setTitle("logar");
		frmLogar.setIconImage(Toolkit.getDefaultToolkit().getImage(gamershop.class.getResource("/gamesshop/imagens/images.png")));
		frmLogar.setBounds(100, 100, 650, 511);
		frmLogar.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmLogar.getContentPane().setLayout(null);
		
		JButton btnentra = new JButton("");
		btnentra.setContentAreaFilled(false);
		btnentra.setBorderPainted(false);
		btnentra.setIcon(new ImageIcon(gamershop.class.getResource("/gamesshop/imagens/Size=small, State=idle, Icon=true.png")));
		btnentra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String usuario = txtUsuario.getText();
				String senha = txtsenha.getText();
				banco_dados bd = new banco_dados();
				bd.conectar();
				if(bd.verificarlogin(usuario, senha)) { 
					telaCatalago tel = new telaCatalago();
					tel.visivel();
					frmLogar.dispose();
				}else {
					JOptionPane.showMessageDialog
					(null, "Usuário ou senha invalida","Atenção!",JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		btnentra.setFont(new Font("Tahoma", Font.PLAIN, 24));
		btnentra.setBounds(107, 408, 164, 42);
		frmLogar.getContentPane().add(btnentra);
		
		txtUsuario = new JTextField();
		txtUsuario.setColumns(10);
		txtUsuario.setBounds(120, 225, 403, 35);
		frmLogar.getContentPane().add(txtUsuario);
		txtUsuario.setBorder(null);
		txtUsuario.setOpaque(false);
		
		
		txtsenha = new JPasswordField();
		txtsenha.setBackground(new Color(255, 255, 255));
		txtsenha.setBounds(120, 323, 403, 35);
		frmLogar.getContentPane().add(txtsenha);
		txtUsuario.setBorder(null);
		txtUsuario.setOpaque(false);
		
		JCheckBox btnMostraSenha = new JCheckBox("Mostra senha");
		btnMostraSenha.setForeground(new Color(255, 255, 255));
		btnMostraSenha.setOpaque(false);
		btnMostraSenha.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (btnMostraSenha.isSelected()) {
				txtsenha.setEchoChar((char)0);
			}else {
				txtsenha.setEchoChar('*');
			}
		}
	});
		btnMostraSenha.setBounds(121, 372, 97, 29);
		frmLogar.getContentPane().add(btnMostraSenha);
		
		
		JButton btCadastrar = new JButton("");
		btCadastrar.setContentAreaFilled(false);
		btCadastrar.setBorderPainted(false);
		btCadastrar.setIcon(new ImageIcon(gamershop.class.getResource("/gamesshop/imagens/comicLight Button.png")));
		btCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				telaCadastro tel = new telaCadastro();
				tel.visivel();
				frmLogar.dispose();
			}
		});
		btCadastrar.setFont(new Font("Tahoma", Font.PLAIN, 24));
		btCadastrar.setBounds(356, 408, 164, 42);
		frmLogar.getContentPane().add(btCadastrar);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(gamershop.class.getResource("/gamesshop/imagens/TV - 1 (1).png")));
		lblNewLabel.setBounds(0, -39, 634, 584);
		frmLogar.getContentPane().add(lblNewLabel);
	}
}
