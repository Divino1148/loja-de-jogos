package gamesshop;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JSplitPane;
import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.text.MaskFormatter;
import javax.swing.JFormattedTextField;
import javax.swing.JButton;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class telaCadastro {

	private JFrame Cadastro;
	MaskFormatter maskCpf;
	MaskFormatter maskData;
	MaskFormatter maskCep;
	MaskFormatter maskTelefone;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					telaCadastro window = new telaCadastro();
					window.Cadastro.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public telaCadastro() {
		initialize();
	}
	public void visivel( ) {
		telaCadastro window = new telaCadastro();
		window.Cadastro.setVisible(true);

	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		Cadastro = new JFrame();
		Cadastro.setIconImage(Toolkit.getDefaultToolkit().getImage(telaCadastro.class.getResource("/gamesshop/imagens/Design sem nome.png")));
		Cadastro.setBounds(100, 100, 650, 550);
		Cadastro.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Cadastro.getContentPane().setLayout(null);
		try {
			maskCpf = new MaskFormatter("###.###.###-##");
			maskData = new MaskFormatter("##/##/####");
			maskCep = new MaskFormatter("#####-###");
			maskTelefone = new MaskFormatter("(##)#####-####");
		}catch(Exception e) {
			JOptionPane.showMessageDialog(null, "Erro","Aviso!", -1);
		}
		
		JFormattedTextField txtconfimarSenha = new JFormattedTextField();
		txtconfimarSenha.setBounds(163, 415, 438, 28);
		Cadastro.getContentPane().add(txtconfimarSenha);
		
		JFormattedTextField txtsenha = new JFormattedTextField();
		txtsenha.setBounds(163, 361, 438, 28);
		Cadastro.getContentPane().add(txtsenha);
		
		JFormattedTextField txtemail = new JFormattedTextField();
		txtemail.setBounds(163, 322, 438, 28);
		Cadastro.getContentPane().add(txtemail);
		
		JFormattedTextField txtNome = new JFormattedTextField();
		txtNome.setBounds(143, 108, 458, 28);
		Cadastro.getContentPane().add(txtNome);
		
		JFormattedTextField txtCpf = new JFormattedTextField(maskCpf);
		txtCpf.setBounds(143, 148, 458, 33);
		Cadastro.getContentPane().add(txtCpf);
		
		
		JFormattedTextField txtData = new JFormattedTextField(maskData);
		txtData.setBounds(133, 192, 153, 28);
		Cadastro.getContentPane().add(txtData);
		
		
		JFormattedTextField txtEndereço = new JFormattedTextField();
		txtEndereço.setBounds(163, 238, 438, 28);
		Cadastro.getContentPane().add(txtEndereço);
		
		JFormattedTextField txtCep = new JFormattedTextField(maskCep);
		txtCep.setBounds(355, 192, 246, 28);
		Cadastro.getContentPane().add(txtCep);
		
		
		JFormattedTextField txtTelefone = new JFormattedTextField(maskTelefone);
		txtTelefone.setBounds(163, 277, 439, 28);
		Cadastro.getContentPane().add(txtTelefone);
		
		JButton cadastra = new JButton("");
		cadastra.setContentAreaFilled(false);
		cadastra.setBorderPainted(false);
		cadastra.setIcon(new ImageIcon(telaCadastro.class.getResource("/gamesshop/imagens/comicLight Button.png")));
		cadastra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = txtNome.getText().trim().toLowerCase();
				String cpf = txtCpf.getText().trim().toLowerCase();
				String nascimento = txtData.getText().trim().toLowerCase();
				String endereco = txtEndereço.getText().trim().toLowerCase();
				String cep = txtCep.getText().trim().toLowerCase();
				String telefone = txtTelefone.getText().trim().toLowerCase();
				String email = txtemail.getText().trim().toLowerCase();
				String senha = txtsenha.getText();
				String cpfformatado = cpf.replaceAll("\\D","");
				String confimarSenha = txtconfimarSenha.getText();
				if(nome.isEmpty()==false &&cpf.isEmpty()==false&&nascimento.isEmpty()==false&&endereco.isEmpty()==false &&cep.isEmpty()==false &&telefone.isEmpty()==false &&email.isEmpty()==false &&senha.isEmpty()==false &&confimarSenha.isEmpty()==false) {
					if(nome.matches("[A-Za-z]+")) {
						if(email.matches("[a-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
							if(senha.equals(confimarSenha)) {
								ValidaCPF val = new ValidaCPF();
								if(val.isCPF(cpfformatado)) {
									banco_dados bd = new banco_dados();
									bd.conectar();
									if(bd.estaConectado()) {
										bd.inserirCliente(nome, cpf, nascimento, endereco, cep, telefone, email, senha);
										EnviarEmail env = new EnviarEmail();
										String mensagem = "Obrigado por se cadastrar na Novo Horizonte Stores";
										String assunto = "Cadastro realizado";
										env.enviar(email, assunto, mensagem);
										gamershop tel = new gamerchop();
										tel.visivel();
										frmCadastro.dispose();
										JOptionPane.showMessageDialog(null, "Cadastro realizado com sucesso","Aviso!",-1);
									}else {
										JOptionPane.showMessageDialog(null, "Erro no banco","Aviso!",-1);
									}
								}else {
									JOptionPane.showMessageDialog(null, "CPF invalido","Aviso",-1);
								}
							}else {
								JOptionPane.showMessageDialog(null, "Senha diferentes","Aviso",-1);
							}
						}else {
							JOptionPane.showMessageDialog(null, "Email invalido","Aviso", -1);
						}
					}else {
						JOptionPane.showMessageDialog(null, "nome invalido","Aviso!",-1);
					}
				}else {
					JOptionPane.showMessageDialog(null, "Não pode ter campos vazios","Aviso", -1);
				}
				
			}
		});
		cadastra.setFont(new Font("Tahoma", Font.PLAIN, 24));
		cadastra.setBounds(477, 451, 183, 49);
		Cadastro.getContentPane().add(cadastra);
		
		JButton voltar = new JButton("");
		voltar.setContentAreaFilled(false);
		voltar.setBorderPainted(false);
		voltar.setIcon(new ImageIcon(telaCadastro.class.getResource("/gamesshop/imagens/comicLight Button (1).png")));
		voltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				gamershop tel = new gamershop();
				tel.visivel();
				Cadastro.dispose();
			}
		});
		voltar.setFont(new Font("Tahoma", Font.PLAIN, 20));
		voltar.setBounds(25, 11, 118, 44);
		Cadastro.getContentPane().add(voltar);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(telaCadastro.class.getResource("/gamesshop/imagens/TV - 1 (4).png")));
		lblNewLabel.setBounds(0, 0, 634, 511);
		Cadastro.getContentPane().add(lblNewLabel);
	}
}
