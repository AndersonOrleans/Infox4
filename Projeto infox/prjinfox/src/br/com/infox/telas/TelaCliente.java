package br.com.infox.telas;

import java.awt.EventQueue;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.sql.*;
import br.com.infox.dal.ModuloConexao;
import net.proteanit.sql.DbUtils;
import javax.swing.JTable;
import javax.swing.JScrollPane;

public class TelaCliente extends JInternalFrame {

    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    private static final long serialVersionUID = 1L;
    private JTextField txtCliPesquisar;
    private JTextField txtCliNome;
    private JTextField txtCliEndereco;
    private JTextField txtCliFone;
    private JTextField txtCliEmail;
    private JTable tblClientes;

    public TelaCliente() {

        conexao = ModuloConexao.conector();

        setTitle("SUL TECH - Clientes");
        setBounds(10, 11, 806, 657);

        JLabel btnAdicionar = new JLabel("");
        btnAdicionar.setIcon(new ImageIcon("C:\\Users\\ander\\OneDrive\\Área de Trabalho\\Projeto infox\\Imgens\\create.png"));
        btnAdicionar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                adicionar();
            }
        });

        JLabel btnAlterar = new JLabel("");
        btnAlterar.setIcon(new ImageIcon("C:\\Users\\ander\\OneDrive\\Área de Trabalho\\Projeto infox\\Imgens\\update.png"));

        JLabel btnRemover = new JLabel("");
        btnRemover.setIcon(new ImageIcon("C:\\Users\\ander\\OneDrive\\Área de Trabalho\\Projeto infox\\Imgens\\delete.png"));

        JLabel lblObrigatorio = new JLabel("* Campo obrigatório");
        lblObrigatorio.setForeground(new Color(255, 0, 0));
        lblObrigatorio.setFont(new Font("Arial", Font.PLAIN, 13));

        txtCliPesquisar = new JTextField();
        txtCliPesquisar.setColumns(10);

        // Evento para pesquisar enquanto digita
        txtCliPesquisar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                pesquisar_cliente();
            }
        });

        JLabel lblPesquisarIcon = new JLabel("");
        lblPesquisarIcon.setIcon(new ImageIcon("C:\\Users\\ander\\OneDrive\\Área de Trabalho\\Projeto infox\\Imgens\\search.png"));

        JLabel lblNome = new JLabel("* Nome:");
        lblNome.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel lblEndereco = new JLabel("Endereço:");
        lblEndereco.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel lblTelefone = new JLabel("* Telefone:");
        lblTelefone.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel lblEmail = new JLabel("E-mail:");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 14));

        txtCliNome = new JTextField();
        txtCliEndereco = new JTextField();
        txtCliFone = new JTextField();
        txtCliEmail = new JTextField();

        // ===== TABELA =====
        tblClientes = new JTable();
        JScrollPane scrollPane = new JScrollPane(tblClientes);
        
     // Evento para clicar na tabela
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                setar_campos();
            }
        });

        GroupLayout groupLayout = new GroupLayout(getContentPane());
        groupLayout.setHorizontalGroup(
        	groupLayout.createParallelGroup(Alignment.LEADING)
        		.addGroup(groupLayout.createSequentialGroup()
        			.addGap(97)
        			.addComponent(btnAdicionar)
        			.addContainerGap(629, Short.MAX_VALUE))
        		.addGroup(groupLayout.createSequentialGroup()
        			.addGap(40)
        			.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
        				.addGroup(groupLayout.createSequentialGroup()
        					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
        						.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 710, GroupLayout.PREFERRED_SIZE)
        						.addGroup(groupLayout.createSequentialGroup()
        							.addGroup(groupLayout.createParallelGroup(Alignment.TRAILING)
        								.addComponent(lblEndereco)
        								.addComponent(lblNome)
        								.addComponent(lblTelefone)
        								.addComponent(lblEmail))
        							.addPreferredGap(ComponentPlacement.RELATED)
        							.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
        								.addComponent(txtCliFone, GroupLayout.PREFERRED_SIZE, 150, GroupLayout.PREFERRED_SIZE)
        								.addComponent(txtCliEndereco)
        								.addComponent(txtCliNome, GroupLayout.DEFAULT_SIZE, 482, Short.MAX_VALUE)
        								.addGroup(groupLayout.createSequentialGroup()
        									.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
        										.addGroup(groupLayout.createSequentialGroup()
        											.addComponent(txtCliEmail, GroupLayout.PREFERRED_SIZE, 250, GroupLayout.PREFERRED_SIZE)
        											.addPreferredGap(ComponentPlacement.RELATED, 191, Short.MAX_VALUE))
        										.addGroup(Alignment.TRAILING, groupLayout.createSequentialGroup()
        											.addComponent(btnAlterar)
        											.addGap(165)))
        									.addComponent(btnRemover)
        									.addGap(132)))))
        					.addContainerGap(40, Short.MAX_VALUE))
        				.addGroup(groupLayout.createSequentialGroup()
        					.addPreferredGap(ComponentPlacement.RELATED)
        					.addComponent(txtCliPesquisar, GroupLayout.PREFERRED_SIZE, 359, GroupLayout.PREFERRED_SIZE)
        					.addGap(18)
        					.addComponent(lblPesquisarIcon)
        					.addPreferredGap(ComponentPlacement.RELATED, 174, Short.MAX_VALUE)
        					.addComponent(lblObrigatorio)
        					.addGap(53))))
        );
        groupLayout.setVerticalGroup(
        	groupLayout.createParallelGroup(Alignment.LEADING)
        		.addGroup(groupLayout.createSequentialGroup()
        			.addGroup(groupLayout.createParallelGroup(Alignment.LEADING, false)
        				.addGroup(Alignment.TRAILING, groupLayout.createSequentialGroup()
        					.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        					.addComponent(lblObrigatorio)
        					.addGap(26))
        				.addGroup(groupLayout.createSequentialGroup()
        					.addGap(21)
        					.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
        						.addComponent(txtCliPesquisar, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        						.addComponent(lblPesquisarIcon))
        					.addGap(18)))
        			.addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 94, GroupLayout.PREFERRED_SIZE)
        			.addGap(50)
        			.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(lblNome)
        				.addComponent(txtCliNome, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(18)
        			.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(txtCliEndereco, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
        				.addComponent(lblEndereco))
        			.addGap(18)
        			.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(lblTelefone)
        				.addComponent(txtCliFone, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(18)
        			.addGroup(groupLayout.createParallelGroup(Alignment.BASELINE)
        				.addComponent(lblEmail)
        				.addComponent(txtCliEmail, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        			.addGap(97)
        			.addGroup(groupLayout.createParallelGroup(Alignment.LEADING)
        				.addComponent(btnAdicionar)
        				.addComponent(btnRemover)
        				.addComponent(btnAlterar))
        			.addGap(117))
        );

        getContentPane().setLayout(groupLayout);
    }

    private void adicionar() {
        String sql = "insert into tbclientes (nomeCli, endCli, foneCli, emailCli) values (?, ?, ?, ?)";

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtCliNome.getText());
            pst.setString(2, txtCliEndereco.getText());
            pst.setString(3, txtCliFone.getText());
            pst.setString(4, txtCliEmail.getText());

            if (txtCliNome.getText().isEmpty() || txtCliFone.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha todos os campos obrigatórios!");
            } else {
                int adicionado = pst.executeUpdate();
                if (adicionado > 0) {
                    JOptionPane.showMessageDialog(null, "Cliente adicionado com sucesso");
                    txtCliNome.setText(null);
                    txtCliEndereco.setText(null);
                    txtCliFone.setText(null);
                    txtCliEmail.setText(null);
                    pesquisar_cliente();
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private void pesquisar_cliente() {
    	
    	 if (txtCliPesquisar.getText().isEmpty()) {
    	     txtCliNome.setText(null);
    	      txtCliEndereco.setText(null);
    	      txtCliFone.setText(null);
    	      txtCliEmail.setText(null);
    	    }

        String sql = "select idCli as ID, " +
                     "nomeCli as 'Nome do cliente', " +
                     "endCli as Endereço, " +
                     "foneCli as Telefone, " +
                     "emailCli as 'E-mail' " +
                     "from tbclientes where nomeCli like ?";

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, txtCliPesquisar.getText() + "%");
            rs = pst.executeQuery();

            tblClientes.setModel(DbUtils.resultSetToTableModel(rs));

            // Ajuste de largura
            tblClientes.getColumnModel().getColumn(0).setPreferredWidth(40);
            tblClientes.getColumnModel().getColumn(1).setPreferredWidth(200);
            tblClientes.getColumnModel().getColumn(2).setPreferredWidth(200);
            tblClientes.getColumnModel().getColumn(3).setPreferredWidth(120);
            tblClientes.getColumnModel().getColumn(4).setPreferredWidth(200);

            // Altura das linhas (opcional mas recomendado)
            tblClientes.setRowHeight(25);

            // Somente leitura
            tblClientes.setDefaultEditor(Object.class, null);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
    
    public void setar_campos() {
        int setar = tblClientes.getSelectedRow();

        if (setar != -1) {
            txtCliNome.setText(tblClientes.getModel().getValueAt(setar, 1).toString());
            txtCliEndereco.setText(tblClientes.getModel().getValueAt(setar, 2).toString());
            txtCliFone.setText(tblClientes.getModel().getValueAt(setar, 3).toString());
            txtCliEmail.setText(tblClientes.getModel().getValueAt(setar, 4).toString());
        }
    }
    
}







