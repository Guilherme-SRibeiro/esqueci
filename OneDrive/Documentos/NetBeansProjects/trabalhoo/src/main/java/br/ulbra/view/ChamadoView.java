package br.ulbra.view;

import javax.swing.table.DefaultTableModel;
import br.ulbra.controller.ChamadoController;

import br.ulbra.model.Chamado;
import br.ulbra.model.Usuario;
import br.ulbra.model.Equipamento;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ChamadoView extends javax.swing.JFrame {
        private ChamadoController controller = new ChamadoController();
        private DefaultTableModel model;
        private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ChamadoView.class.getName());

    public ChamadoView() {
        initComponents();
        setLocationRelativeTo(null);
            
            model = new DefaultTableModel(new String[]{
                "ID","Usuario","Equipamento","Problema","Prioridade"
            }, 0);
        tabelaUsuario.setModel(model);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane3 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtEquipamento = new javax.swing.JTextField();
        txtPrioridade = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtProblema = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDiagnóstico = new javax.swing.JTextArea();
        btnSalvar = new javax.swing.JButton();
        btnExcluir = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tabelaUsuario = new javax.swing.JTable();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Equipamento");

        jLabel2.setText("Prioridade");

        jLabel3.setText("Problema");

        jLabel4.setText("Diagnóstico");

        txtProblema.setColumns(20);
        txtProblema.setRows(5);
        jScrollPane1.setViewportView(txtProblema);

        txtDiagnóstico.setColumns(20);
        txtDiagnóstico.setRows(5);
        jScrollPane2.setViewportView(txtDiagnóstico);

        btnSalvar.setText("Salvar");
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnExcluir.setText("Excluir");
        btnExcluir.addActionListener(this::btnExcluirActionPerformed);

        btnListar.setText("Listar");
        btnListar.addActionListener(this::btnListarActionPerformed);

        tabelaUsuario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Usuario", "Equipamento", "Problema", "Prioridade"
            }
        ));
        jScrollPane4.setViewportView(tabelaUsuario);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnListar))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnExcluir))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtPrioridade))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(18, 18, 18)
                                        .addComponent(txtEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSalvar)))
                        .addGap(88, 88, 88))))
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 521, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 43, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtEquipamento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtPrioridade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSalvar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(btnExcluir))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnListar))
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        if(txtProblema.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Digite o problema!");
            return;
        }

    Chamado c = new Chamado();

    Usuario u = new Usuario();
    u.setIdUsuario(1);
    c.setUsuario(u);

    String equipamentoDigitado = txtEquipamento.getText().trim().toUpperCase();

    Equipamento eq = new Equipamento();

    if (equipamentoDigitado.equals("PC-01")) {
    eq.setIdEquipamento(1);
    } else if (equipamentoDigitado.equals("PC-02")) {
    eq.setIdEquipamento(2);
    } else {
    JOptionPane.showMessageDialog(null, "Equipamento inválido!");
    return;
    }

c.setEquipamento(eq);

    c.setProblemaRelatado(txtProblema.getText());
    c.setDiagnosticoTecnico(txtDiagnóstico.getText());
    c.setPrioridade(txtPrioridade.getText());
    c.setStatus("PENDENTE");

    controller.salvar(c);

    listar();
    limpar();

    JOptionPane.showMessageDialog(null, "Salvo com sucesso!");
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirActionPerformed
    int linha = tabelaUsuario.getSelectedRow();

    DefaultTableModel model = (DefaultTableModel) tabelaUsuario.getModel();

    if (linha != -1){
        Long idLong = (Long) model.getValueAt(linha, 0);
        controller.excluir(idLong.intValue());
        btnListarActionPerformed(null);
    } else {
        JOptionPane.showMessageDialog(null, "Selecione uma linha!");
    }
    }//GEN-LAST:event_btnExcluirActionPerformed

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListarActionPerformed
    model.setRowCount(0);

    List<Chamado> lista = controller.listar();

    for(Chamado c : lista){
        model.addRow(new Object[]{
            c.getId(),
            c.getUsuario().getNome(),
            c.getEquipamento().getTagPatrimonio(),
            c.getProblemaRelatado(),
            c.getPrioridade()
        });
    }
    }//GEN-LAST:event_btnListarActionPerformed

    private void limpar() {
        txtProblema.setText("");
        txtDiagnóstico.setText("");
        txtEquipamento.setText("");
        txtPrioridade.setText("");
}
    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new ChamadoView().setVisible(true));
    }
    
    private void listar() {
    model.setRowCount(0);

    List<Chamado> lista = controller.listar();

    for (Chamado c : lista) {
        model.addRow(new Object[]{
            c.getId(),
            c.getUsuario().getNome(),
            c.getEquipamento().getTagPatrimonio(),
            c.getProblemaRelatado(),
            c.getPrioridade()
        });
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExcluir;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tabelaUsuario;
    private javax.swing.JTextArea txtDiagnóstico;
    private javax.swing.JTextField txtEquipamento;
    private javax.swing.JTextField txtPrioridade;
    private javax.swing.JTextArea txtProblema;
    // End of variables declaration//GEN-END:variables
}
