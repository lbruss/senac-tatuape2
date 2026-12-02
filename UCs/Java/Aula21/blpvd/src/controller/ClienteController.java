package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;

import database.Database;
import model.Cliente;
import java.sql.ResultSet;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

// SERÁ A CLASSE UTILIZADA PARA FAZER O CRUD
public class ClienteController {

    // OBJETO DATABASE - ACESSO AO BANCO DE DADOS
    Database database = new Database();

    // MÉTODOS (FUNÇÕES) CRUD

    // ======================
    // ADICIONAR CLIENTES
    // ======================
    public void Adicionar(Cliente cliente) {

        try {

            String sql = """
                insert into clientes (nome, fone, email)
                values (?,?,?)
            """;

            Connection con = database.conectar();

            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getFone());
            stmt.setString(3, cliente.getEmail());

            stmt.executeUpdate();

            // FECHAR A CONEXÃO COM O BANCO
            stmt.close();
            con.close();

        } catch (Exception e) {
            System.out.println(2);
        }
    }
    
    // ======================
    // BUSCAR CLIENTES
    // ======================
    
    public Cliente buscar(String nome) {
        try {
            String sql = """
                select idCliente, nome, fone, email
                from clientes
                where nome like ?
            """;

            Cliente cliente = null;
            Connection con = database.conectar();
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();
            if(rs.next()) {
                cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("idCliente"));
                cliente.setNome(rs.getString("Nome"));
                cliente.setFone(rs.getString("Fone"));
                cliente.setEmail(rs.getString("Email"));
            }
            rs.close();
            stmt.close();
            con.close();

            return cliente;

        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
    
    // ======================
    // EDITAR CLIENTES
    // ======================
    
    public void editarCliente(Cliente cliente) {

        try {

            String sql = """
                update clientes
                set nome = ?, fone = ?, email = ?
                where idCliente = ?
            """;

            Connection con = database.conectar();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getFone());
            stmt.setString(3, cliente.getEmail());
            stmt.setInt(4, cliente.getIdCliente());
            stmt.executeUpdate();
            stmt.close();
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    // ======================
    // GERAR PDF - CLIENTES
    // ======================
    
    public void gerarRelatorioFornecedores() {
        try {
            String sql = """
                select idCliente, nome, fone, email
                from clientes
                order by nome
                """;

            Connection con = database.conectar();
            PreparedStatement stmt = con.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            Document documento = new Document(PageSize.A4);

            String caminho = "clientes.pdf";

            PdfWriter.getInstance(documento, new FileOutputStream(caminho));

            documento.open();

            Font fonteTitulo = new Font(Font.getFamilyIndex("Helvetica"), 16, Font.BOLD);

            Paragraph titulo = new Paragraph("RELATÓRIO DE CLIENTES", fonteTitulo);

            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            DateTimeFormatter formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            String dataHora = LocalDateTime.now().format(formatoDataHora);

            Paragraph data = new Paragraph("Data de emissão: " + dataHora);
            data.setAlignment(Element.ALIGN_CENTER);

            documento.add(data);

            documento.add(new Paragraph(" "));
            
            PdfPTable tabela = new PdfPTable(4);

            tabela.setWidths(new float[] {2.0f, 3.0f, 2.0f, 3.0f});
            tabela.setWidthPercentage(100);

            tabela.addCell("idCliente");
            tabela.addCell("Nome");
            tabela.addCell("Fone");
            tabela.addCell("Email");

            int quantidade = 0;

            while (rs.next()) {
            	tabela.addCell(rs.getString("idCliente"));
                tabela.addCell(rs.getString("Nome"));
                tabela.addCell(rs.getString("Fone"));
                tabela.addCell(rs.getString("Email"));

                quantidade++;
            }

            documento.add(tabela);

            documento.add(new Paragraph(" "));

            Font fonteTotal = new Font(Font.getFamilyIndex("Helvetica"), 10, Font.BOLD);

            Paragraph total = new Paragraph("Total de fornecedores: " + quantidade, fonteTotal);
            total.setAlignment(Element.ALIGN_RIGHT);

            documento.add(total);

            documento.close();

            rs.close();
            stmt.close();
            con.close();

            // ABRIR O PDF AUTOMATICAMENTE
            File arquivo = new File(caminho);
            Desktop.getDesktop().open(arquivo);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    // ======================
    // EXCLUIR CLIENTES
    // ======================
    
    public void excluir(int idCliente) {
		try {
			String sql = """
					delete from clientes
					where idCliente = ?
					""";
			Connection con = database.conectar();
			PreparedStatement stmt = con.prepareStatement(sql);
			
			stmt.setInt(1, idCliente);
			stmt.executeUpdate();
			stmt.close();
			con.close();
		} catch (Exception e) {
			System.out.println(e);
		}
	}
    
}