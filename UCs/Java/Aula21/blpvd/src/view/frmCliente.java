package view;

import java.awt.Cursor;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import com.formdev.flatlaf.FlatDarkLaf;

import controller.ClienteController;
import model.Cliente;
import utils.Validador;

public class frmCliente extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField textNomeCli;
	private JTextField textFoneCli;
	private JTextField textEmailCli;
	private JTextField textIDCli;
	private JLabel lblIDCli;
	private JLabel lblNomeCli;
	private JLabel lblFoneCli;
	private JLabel lblEmailCli;
	private JButton btnAdicionarCli;
	private JButton btnLimparCli;
	private JButton btnBuscarCli;
	private JButton btnEditarCli;
	private JButton btnRelatorioCli;
	private JButton btnDeletarCli;
	private JLabel lblNewLabel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		FlatDarkLaf.setup();
		
		try {
			frmCliente dialog = new frmCliente();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public frmCliente() {
		setModal(true);
		setResizable(false);
		setTitle("Clientes");
		setIconImage(Toolkit.getDefaultToolkit().getImage(frmCliente.class.getResource("/img/cliente.jpg")));
		setBounds(100, 100, 680, 480);
		getContentPane().setLayout(null);

		setLocationRelativeTo(null);
		
        ClienteController controller = new ClienteController();
        Cliente cliente = new Cliente();

		lblIDCli = new JLabel("ID");
		lblIDCli.setFont(new Font("Arial", Font.BOLD, 14));
		lblIDCli.setEnabled(false);
		lblIDCli.setBounds(11, 34, 19, 17);
		getContentPane().add(lblIDCli);
		
		textIDCli = new JTextField();
		textIDCli.setEnabled(false);
		textIDCli.setColumns(10);
		textIDCli.setBounds(37, 31, 96, 20);
		getContentPane().add(textIDCli);
		textIDCli.setColumns(10);
		
		lblNomeCli = new JLabel("Nome");
		lblNomeCli.setFont(new Font("Arial", Font.BOLD, 14));
		lblNomeCli.setEnabled(false);
		lblNomeCli.setBounds(11, 77, 48, 26);
		getContentPane().add(lblNomeCli);
		
		textNomeCli = new JTextField();
		textNomeCli.setColumns(10);
		textNomeCli.setBounds(56, 75, 281, 33);
		getContentPane().add(textNomeCli);
		
		textNomeCli.setDocument(new Validador(50, "texto"));

		textFoneCli = new JTextField();
		textFoneCli.setColumns(10);
		textFoneCli.setBounds(56, 135, 148, 26);
		getContentPane().add(textFoneCli);
		textFoneCli.setDocument(new Validador(20));
		
		lblFoneCli = new JLabel("Fone");
		lblFoneCli.setFont(new Font("Arial", Font.BOLD, 14));
		lblFoneCli.setEnabled(false);
		lblFoneCli.setBounds(11, 139, 48, 17);
		getContentPane().add(lblFoneCli);
		
		textEmailCli = new JTextField();
		textEmailCli.setColumns(10);
		textEmailCli.setBounds(56, 201, 281, 26);
		getContentPane().add(textEmailCli);
		textEmailCli.setDocument(new Validador(50));
		
		lblEmailCli = new JLabel("Email");
		lblEmailCli.setFont(new Font("Arial", Font.BOLD, 14));
		lblEmailCli.setEnabled(false);
		lblEmailCli.setBounds(11, 205, 48, 17);
		getContentPane().add(lblEmailCli);
		
		btnAdicionarCli = new JButton("");
		btnAdicionarCli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (textNomeCli.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "Preencha o nome do cliente.");
                    textNomeCli.requestFocus();
                } else if (textFoneCli.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "Preencha o telefone do cliente.");
                } else {
                    // TRANSFERIR OS DADOS DA TELA PARA O OBJETO
                    cliente.setNome(textNomeCli.getText());
                    cliente.setFone(textFoneCli.getText());
                    cliente.setEmail(textEmailCli.getText());
                    // ENVIAR O OBJETO PARA O CONTROLLER
                    controller.Adicionar(cliente);
                    // MENSAGEM DE CONFIRMAÇÃO
                    JOptionPane.showMessageDialog(null, "Cliente adicionado com sucesso.");
                    
                    limparCampos();
                }	
			}
		});
		btnAdicionarCli.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnAdicionarCli.setToolTipText("Adicionar");
		btnAdicionarCli.setIcon(new ImageIcon(frmCliente.class.getResource("/img/addcliente.jpg")));
		btnAdicionarCli.setBounds(18, 293, 89, 73);
		getContentPane().add(btnAdicionarCli);
		
		btnLimparCli = new JButton("");
		btnLimparCli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				limparCampos();
			}
		});
		btnLimparCli.setToolTipText("Limpar campos");
		btnLimparCli.setIcon(new ImageIcon(frmCliente.class.getResource("/img/limpar.jpg")));
		btnLimparCli.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnLimparCli.setBounds(415, 293, 89, 73);
		getContentPane().add(btnLimparCli);
		
		btnBuscarCli = new JButton("Buscar");
		btnBuscarCli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(textNomeCli.getText().isBlank()) {
				    JOptionPane.showMessageDialog(null, "Informe o nome do cliente");
				    textNomeCli.requestFocus();
				} else {
				    String nome = textNomeCli.getText();
				    Cliente cliente = controller.buscar(nome);
				    if(cliente != null) {
				        textIDCli.setText(String.valueOf(cliente.getIdCliente()));
				        textNomeCli.setText(cliente.getNome());
				        textFoneCli.setText(cliente.getFone());
				        textEmailCli.setText(cliente.getEmail());
				        btnAdicionarCli.setEnabled(false);
				    } else {
				        JOptionPane.showMessageDialog(null, "Cliente não cadastrado");
				        limparCampos();
				    }
				}
			}
		});
		btnBuscarCli.setIcon(new ImageIcon(frmCliente.class.getResource("/img/buscar.jpg")));
		btnBuscarCli.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnBuscarCli.setBounds(347, 75, 126, 33);
		getContentPane().add(btnBuscarCli);
		
		btnEditarCli = new JButton("");
		btnEditarCli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(textNomeCli.getText().isBlank()) {
				    JOptionPane.showMessageDialog(null, "Preencha o nome do cliente");
				    textNomeCli.requestFocus();
				} else if(textFoneCli.getText().isBlank()) {
				    JOptionPane.showMessageDialog(null, "Preencha o telefone do cliente");
				    textFoneCli.requestFocus();
				} else if(textEmailCli.getText().isBlank()) {
				    JOptionPane.showMessageDialog(null, "Preencha o email do cliente");
				    textEmailCli.requestFocus();
				}else {
				    cliente.setIdCliente(Integer.parseInt(textIDCli.getText()));
				    cliente.setNome(textNomeCli.getText());
				    cliente.setFone(textFoneCli.getText());
				    cliente.setEmail(textEmailCli.getText());

				    controller.editarCliente(cliente);
				    JOptionPane.showMessageDialog(null, "Dados do cliente alterado");
				    limparCampos();
				}	
			}
		});
		btnEditarCli.setToolTipText("Editar");
		btnEditarCli.setIcon(new ImageIcon(frmCliente.class.getResource("/img/update.jpg")));
		btnEditarCli.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnEditarCli.setBounds(217, 293, 89, 73);
		getContentPane().add(btnEditarCli);
		
		btnRelatorioCli = new JButton("");
		btnRelatorioCli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controller.gerarRelatorioFornecedores();
			}
		});
		btnRelatorioCli.setToolTipText("Gerar relatório");
		btnRelatorioCli.setIcon(new ImageIcon(frmCliente.class.getResource("/img/pdf.jpg")));
		btnRelatorioCli.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnRelatorioCli.setBounds(316, 293, 89, 73);
		getContentPane().add(btnRelatorioCli);
		
		btnDeletarCli = new JButton("");
		btnDeletarCli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(textNomeCli.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Digite o nome do cliente");
					textNomeCli.requestFocus();
				}else {
					int idCliente = Integer.parseInt(textIDCli.getText());
					int resposta = JOptionPane.showConfirmDialog(null, "Deseja realmente excluir este cliente?", "Atenção!", JOptionPane.YES_OPTION);
					if(resposta == JOptionPane.YES_OPTION) {
						controller.excluir(idCliente);
						limparCampos();
						JOptionPane.showMessageDialog(null, "Cliente excluído com sucesso.");
					}
				}
			}
		});
		btnDeletarCli.setToolTipText("Excluir");
		btnDeletarCli.setIcon(new ImageIcon(frmCliente.class.getResource("/img/excluir.jpg")));
		btnDeletarCli.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnDeletarCli.setBounds(115, 293, 89, 73);
		getContentPane().add(btnDeletarCli);
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(frmCliente.class.getResource("/img/clientess.jpg")));
		lblNewLabel.setBounds(519, 293, 128, 128);
		getContentPane().add(lblNewLabel);
	}
	
	void limparCampos() {
	    textIDCli.setText(null);
	    textNomeCli.setText(null);
	    textFoneCli.setText(null);
	    textEmailCli.setText(null);

	    btnAdicionarCli.setEnabled(true);
	}
}
