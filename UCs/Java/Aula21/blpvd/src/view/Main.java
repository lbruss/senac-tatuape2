package view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.formdev.flatlaf.FlatLightLaf;

import controller.ProdutoController;
import database.Database;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblData;
	
	//CRIAÇÃO DO OBJETO PARA CONEXÃO COM O BANCO DE DADOS
	Database db = new Database();
	private JButton btnNewButton;
	private JButton btnProdutos;
	private JLabel lblDashQuantidade;
	private JLabel lblDashRepor;
	private JLabel lblDashZerado;
	
	ProdutoController controllerProduto = new ProdutoController();
	private JButton btnSair;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		//USO DA BIBLIOTECA FALTLAF (SWING MODERNO)
		FlatLightLaf.setup();
		
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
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
	public Main() {
		setTitle("BL-PDV");
		setIconImage(Toolkit.getDefaultToolkit().getImage(Main.class.getResource("/img/blpvd.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 600);
		contentPane = new JPanel();
		contentPane.setForeground(Color.RED);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		//INICIAR A TELA CENTRALIZADA
				setLocationRelativeTo(null);
		
		JLabel lblDataBase = new JLabel("");
		lblDataBase.setIcon(new ImageIcon(Main.class.getResource("/img/banco.jpg")));
		lblDataBase.setBounds(10, 534, 20, 27);
		contentPane.add(lblDataBase);
		
		JLabel lblMysql = new JLabel("");
		lblMysql.setBounds(35, 534, 103, 27);
		contentPane.add(lblMysql);
		
		JLabel lblStatus = new JLabel("•");
		lblStatus.setHorizontalAlignment(SwingConstants.CENTER);
		lblStatus.setForeground(Color.RED);
		lblStatus.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblStatus.setBounds(135, 534, 20, 27);
		contentPane.add(lblStatus);
		
		JLabel lblCalendario = new JLabel("");
		lblCalendario.setIcon(new ImageIcon(Main.class.getResource("/img/calendario.jpg")));
		lblCalendario.setBounds(682, 0, 24, 36);
		contentPane.add(lblCalendario);
		
		lblData = new JLabel("");
		lblData.setBounds(710, 0, 64, 36);
		contentPane.add(lblData);
		
		JPanel panelLateral = new JPanel();
		panelLateral.setBorder(null);
		panelLateral.setBackground(new Color(72, 61, 139));
		panelLateral.setBounds(0, 0, 196, 538);
		contentPane.add(panelLateral);
		panelLateral.setLayout(null);
		
		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon(Main.class.getResource("/img/blpvd.png")));
		lblLogo.setBounds(10, 11, 64, 54);
		panelLateral.add(lblLogo);
		
		JLabel lblBLPDV = new JLabel("BL-PDV");
		lblBLPDV.setForeground(new Color(240, 248, 255));
		lblBLPDV.setFont(new Font("Arial", Font.BOLD, 25));
		lblBLPDV.setBounds(85, 23, 101, 30);
		panelLateral.add(lblBLPDV);
		
		//BOTÃO FORNECEDOR
		JButton btnFornecedores = new JButton("Fornecedores");
		btnFornecedores.setIconTextGap(12);
		btnFornecedores.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmFornecedor fornecedor = new frmFornecedor();
				fornecedor.setVisible(true);
			}
		});
		btnFornecedores.setToolTipText("Fornecedor");
		btnFornecedores.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnFornecedores.setBorderPainted(false);
		btnFornecedores.setForeground(new Color(0, 0, 0));
		btnFornecedores.setBackground(new Color(123, 104, 238));
		btnFornecedores.setFont(new Font("Arial", Font.BOLD, 15));
		btnFornecedores.setIcon(new ImageIcon(Main.class.getResource("/img/fornecedor.jpg")));
		btnFornecedores.setBounds(10, 102, 176, 41);
		panelLateral.add(btnFornecedores);
		
		JLabel lblSistema = new JLabel("Sistema de PDV");
		lblSistema.setForeground(new Color(255, 255, 255));
		lblSistema.setBounds(84, 45, 102, 30);
		panelLateral.add(lblSistema);
		
		JLabel lblNewLabel = new JLabel("-------------------------------------");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setBounds(18, 457, 168, 23);
		panelLateral.add(lblNewLabel);
		
		btnNewButton = new JButton("Sobre");
		btnNewButton.setToolTipText("Sobre");
		btnNewButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		
		//EVENTO BOTÃO SOBRE
		btnNewButton.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				//ABRIR TELA SOBRE
				Sobre sobre = new Sobre();
				sobre.setVisible(true);
			}
		});
		btnNewButton.setBackground(new Color(106, 90, 205));
		btnNewButton.setFont(new Font("Arial", Font.BOLD, 13));
		btnNewButton.setBorderPainted(false);
		btnNewButton.setHorizontalAlignment(SwingConstants.LEADING);
		btnNewButton.setIcon(new ImageIcon(Main.class.getResource("/img/sobre.jpg")));
		btnNewButton.setBounds(10, 479, 176, 48);
		panelLateral.add(btnNewButton);
		
		//BOTÃO PRODUTOS
		btnProdutos = new JButton("Produtos");
		//EVENTO DO BOTÃO PRODUTO
		btnProdutos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmProduto produto = new frmProduto();
				produto.setVisible(true);
			}
		});
		btnProdutos.setIconTextGap(12);
		btnProdutos.setToolTipText("Produtos");
		btnProdutos.setIcon(new ImageIcon(Main.class.getResource("/img/produtos.jpg")));
		btnProdutos.setForeground(Color.BLACK);
		btnProdutos.setFont(new Font("Arial", Font.BOLD, 15));
		btnProdutos.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnProdutos.setBorderPainted(false);
		btnProdutos.setBackground(new Color(123, 104, 238));
		btnProdutos.setBounds(10, 154, 176, 41);
		panelLateral.add(btnProdutos);
		
		btnSair = new JButton("Sair");
		btnSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int resposta = JOptionPane.showConfirmDialog(null, "Deseja realmente sair do sistema?", "Confirmar saída", JOptionPane.YES_NO_OPTION);
				
				System.out.println(resposta);
				if(resposta == 0) {
					System.out.println();
					System.exit(0);	
				}
			}
		});//FIM DO EVENTO - BOTÃO SAIR
		
		btnSair.setHorizontalAlignment(SwingConstants.LEFT);
		btnSair.setToolTipText("Sair");
		btnSair.setIconTextGap(12);
		btnSair.setIcon(new ImageIcon(Main.class.getResource("/img/sair.jpg")));
		btnSair.setForeground(Color.BLACK);
		btnSair.setFont(new Font("Arial", Font.BOLD, 15));
		btnSair.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnSair.setBorderPainted(false);
		btnSair.setBackground(new Color(123, 104, 238));
		btnSair.setBounds(10, 415, 176, 41);
		panelLateral.add(btnSair);
		
		JButton btnClientes = new JButton("Clientes");
		btnClientes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frmCliente cliente = new frmCliente();
				cliente.setVisible(true);
			}
		});
		btnClientes.setHorizontalAlignment(SwingConstants.LEFT);
		btnClientes.setToolTipText("Clientes");
		btnClientes.setIconTextGap(12);
		btnClientes.setIcon(new ImageIcon(Main.class.getResource("/img/cliente.jpg")));
		btnClientes.setForeground(Color.BLACK);
		btnClientes.setFont(new Font("Arial", Font.BOLD, 15));
		btnClientes.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnClientes.setBorderPainted(false);
		btnClientes.setBackground(new Color(123, 104, 238));
		btnClientes.setBounds(10, 206, 176, 41);
		panelLateral.add(btnClientes);
		
		JPanel panelCard1 = new JPanel();
		panelCard1.setBounds(206, 46, 152, 100);
		contentPane.add(panelCard1);
		panelCard1.setLayout(null);
		
		JLabel lbliQtde = new JLabel("");
		lbliQtde.setIcon(new ImageIcon(Main.class.getResource("/img/produto.jpg")));
		lbliQtde.setBounds(10, 11, 32, 25);
		panelCard1.add(lbliQtde);
		
		JLabel lblCard1Produtos = new JLabel("Produtos");
		lblCard1Produtos.setForeground(new Color(147, 112, 219));
		lblCard1Produtos.setFont(new Font("Arial", Font.BOLD, 11));
		lblCard1Produtos.setBounds(47, 11, 59, 25);
		panelCard1.add(lblCard1Produtos);
		
		lblDashQuantidade = new JLabel("0");
		lblDashQuantidade.setForeground(new Color(147, 112, 219));
		lblDashQuantidade.setFont(new Font("Arial", Font.BOLD, 24));
		lblDashQuantidade.setBounds(57, 44, 24, 25);
		panelCard1.add(lblDashQuantidade);
		
		JLabel lblTotalDeProdutos = new JLabel("Total de produtos");
		lblTotalDeProdutos.setForeground(new Color(147, 112, 219));
		lblTotalDeProdutos.setFont(new Font("Arial", Font.BOLD, 10));
		lblTotalDeProdutos.setBounds(24, 69, 93, 13);
		panelCard1.add(lblTotalDeProdutos);
		
		JLabel lblCadastrados = new JLabel("cadastrados");
		lblCadastrados.setForeground(new Color(147, 112, 219));
		lblCadastrados.setFont(new Font("Arial", Font.BOLD, 10));
		lblCadastrados.setBounds(34, 80, 61, 13);
		panelCard1.add(lblCadastrados);
		
		JPanel panelCard1_1 = new JPanel();
		panelCard1_1.setLayout(null);
		panelCard1_1.setBounds(408, 46, 152, 100);
		contentPane.add(panelCard1_1);
		
		JLabel lbliQtde_1 = new JLabel("");
		lbliQtde_1.setIcon(new ImageIcon(Main.class.getResource("/img/alerta.jpg")));
		lbliQtde_1.setBounds(10, 11, 32, 25);
		panelCard1_1.add(lbliQtde_1);
		
		JLabel lblCard1Produtos_1 = new JLabel("Estoque baixo");
		lblCard1Produtos_1.setForeground(new Color(255, 215, 0));
		lblCard1Produtos_1.setFont(new Font("Arial", Font.BOLD, 11));
		lblCard1Produtos_1.setBounds(47, 11, 82, 25);
		panelCard1_1.add(lblCard1Produtos_1);
		
		lblDashRepor = new JLabel("0");
		lblDashRepor.setForeground(new Color(255, 215, 0));
		lblDashRepor.setFont(new Font("Arial", Font.BOLD, 24));
		lblDashRepor.setBounds(57, 44, 24, 25);
		panelCard1_1.add(lblDashRepor);
		
		JLabel lblTotalDeProdutos_1 = new JLabel("Produtos com estoque");
		lblTotalDeProdutos_1.setForeground(new Color(255, 215, 0));
		lblTotalDeProdutos_1.setFont(new Font("Arial", Font.BOLD, 10));
		lblTotalDeProdutos_1.setBounds(21, 65, 110, 13);
		panelCard1_1.add(lblTotalDeProdutos_1);
		
		JLabel lblCadastrados_1 = new JLabel("abaixo do mínimo");
		lblCadastrados_1.setForeground(new Color(255, 215, 0));
		lblCadastrados_1.setFont(new Font("Arial", Font.BOLD, 10));
		lblCadastrados_1.setBounds(34, 80, 95, 13);
		panelCard1_1.add(lblCadastrados_1);
		
		JPanel panelCard1_2 = new JPanel();
		panelCard1_2.setLayout(null);
		panelCard1_2.setBounds(603, 47, 152, 100);
		contentPane.add(panelCard1_2);
		
		JLabel lbliQtde_2 = new JLabel("");
		lbliQtde_2.setIcon(new ImageIcon(Main.class.getResource("/img/estoquezerado.jpg")));
		lbliQtde_2.setBounds(10, 11, 32, 25);
		panelCard1_2.add(lbliQtde_2);
		
		JLabel lblCard1Produtos_2 = new JLabel("Sem Estoque");
		lblCard1Produtos_2.setForeground(new Color(255, 0, 0));
		lblCard1Produtos_2.setFont(new Font("Arial", Font.BOLD, 11));
		lblCard1Produtos_2.setBounds(47, 11, 79, 25);
		panelCard1_2.add(lblCard1Produtos_2);
		
		lblDashZerado = new JLabel("0");
		lblDashZerado.setForeground(new Color(255, 0, 0));
		lblDashZerado.setFont(new Font("Arial", Font.BOLD, 24));
		lblDashZerado.setBounds(57, 44, 24, 25);
		panelCard1_2.add(lblDashZerado);
		
		JLabel lblTotalDeProdutos_2 = new JLabel("Produtos sem");
		lblTotalDeProdutos_2.setForeground(new Color(255, 0, 0));
		lblTotalDeProdutos_2.setFont(new Font("Arial", Font.BOLD, 10));
		lblTotalDeProdutos_2.setBounds(36, 65, 73, 13);
		panelCard1_2.add(lblTotalDeProdutos_2);
		
		JLabel lblCadastrados_2 = new JLabel("estoque");
		lblCadastrados_2.setForeground(new Color(255, 0, 0));
		lblCadastrados_2.setFont(new Font("Arial", Font.BOLD, 10));
		lblCadastrados_2.setBounds(47, 80, 44, 13);
		panelCard1_2.add(lblCadastrados_2);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(Main.class.getResource("/img/velocimetro.jpg")));
		lblNewLabel_1.setBounds(206, 4, 32, 32);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Dashboard");
		lblNewLabel_2.setFont(new Font("Arial", Font.BOLD, 20));
		lblNewLabel_2.setBounds(248, 8, 103, 14);
		contentPane.add(lblNewLabel_2);
		
		if(db.testarConexao() == true) {
			System.out.println("Banco Conectado");
			lblMysql.setText("MySQL Conectado");
			lblStatus.setForeground(Color.GREEN);
		}else {
			System.out.println("Erro na Conexão");
			lblMysql.setText("MySQL Desconectado");
			lblStatus.setForeground(Color.RED);
		}
		
		//COMANDO O MÉTODO (FUNÇÃO) - atualizarData
		atualizarData();
		
		//COMANDO O MÉTODO (FUNÇÃO) - atualizarData
		atualizarDashboard();
	}
	
	//FUNÇÃO (MÉTODO) PARA ATUALIZAR A DATA DO SISTEMA
	private void atualizarData() {
		//OBTER A DATA DO SISTEMA OPERACIONAL
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String data = LocalDate.now().format(formatoData);
		//ALTERAR O TEXTO DE lblData
		lblData.setText(data);
	}
	
	//MÉTODO PARA ATUALIZAR O DASHBOARD
	private void atualizarDashboard() {
		//CARD QUANTIDADE DE PRODUTOS
		int totalProdutos = controllerProduto.contarProdutos();
		lblDashQuantidade.setText(String.valueOf(totalProdutos));
		
		//CARD QUANTIDADE DE PRODUTOS - ESTOQUE BAIXO
		int estoqueBaixo = controllerProduto.contarEstoqueBaixo();
		lblDashRepor.setText(String.valueOf(estoqueBaixo));
		
		//CARD QUANTIDADE DE PRODUTOS - ESTOQUE ZERADO
		int estoqueZerado = controllerProduto.contarEstoqueZerado();
		lblDashZerado.setText(String.valueOf(estoqueZerado));
	}
}
