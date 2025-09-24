package DAO;

import DTO.ClienteDTO;
import VIEWS.TelaCliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ClienteDAO {

    Connection conexao = null;
    PreparedStatement pst = null;
    ResultSet rs = null;

    public void inserirUsuario(ClienteDTO objClienteDTO) {
        String sql = "insert into tb_Cliente(nome_cliente, cpf_cliente, fone_cliente, email_cliente)"
                + " values (?, ?, ?, ?)";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, objClienteDTO.getNome_cliente());
            pst.setString(2, objClienteDTO.getCpf_cliente());
            pst.setString(3, objClienteDTO.getFone_cliente());
            pst.setString(4, objClienteDTO.getEmail_cliente());
            int add = pst.executeUpdate();
            if (add > 0) {
//                pesquisaAuto();
                pst.close();
                limparCampos();
                JOptionPane.showMessageDialog(null, "Cliente inserido com sucesso! ");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null, " Método Inserir " + e);
        }
    }

    public void pesquisar(ClienteDTO objClienteDTO) {
        String sql = "select * from tb_cliente where id_cliente = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objClienteDTO.getId_cliente());
            rs = pst.executeQuery();

            if (rs.next()) {
                TelaCliente.txtNome.setText(rs.getString(2));
                TelaCliente.txtCPFCliente.setText(rs.getString(3));
                TelaCliente.txtFoneCliente.setText(rs.getString(4));
                TelaCliente.txtEmail.setText(rs.getString(5));

                conexao.close();
            } else {
                JOptionPane.showMessageDialog(null, "Cliente não cadastrado!");
                limparCampos();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Método Pesquisar cliente" + e);
        }
    }

    public void editar(ClienteDTO objClienteDTO) {
        String sql = "update tb_cliente set nome_cliente = ?, cpf_cliente = ?, fone_cliente = ?, email_cliente = ? where id_cliente = ?";
        conexao = ConexaoDAO.conector();
        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(5, objClienteDTO.getId_cliente());
            pst.setString(1, objClienteDTO.getNome_cliente());
            pst.setString(2, objClienteDTO.getCpf_cliente());
            pst.setString(3, objClienteDTO.getFone_cliente());
            pst.setString(4, objClienteDTO.getEmail_cliente());

            int add = pst.executeUpdate();

            if (add > 0) {
                JOptionPane.showMessageDialog(null, "Cliente editado com sucesso!");
//                pesquisaAuto();
                conexao.close();
                limparCampos();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Método editar " + e);
        }
    }
     public void deletar(ClienteDTO objClienteDTO) {
        String sql = "delete from tb_usuarios where id_usuario = ?";
        conexao = ConexaoDAO.conector();

        try {
            pst = conexao.prepareStatement(sql);
            pst.setInt(1, objClienteDTO.getId_cliente());
            int del = pst.executeUpdate();
            if (del > 0) {
                JOptionPane.showMessageDialog(null, " Cliente deletado com sucesso!");
//                pesquisaAuto();
                conexao.close();
                limparCampos();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Método deletar " + e);
        }
    }

    public void limparCampos() {
        TelaCliente.txtIdCliente.setText(null);
        TelaCliente.txtNome.setText(null);
        TelaCliente.txtCPFCliente.setText(null);
        TelaCliente.txtFoneCliente.setText(null);
        TelaCliente.txtEmail.setText(null);

    }
}