package presentacion;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import dto.UsuarioDTO;

/**
 * Pantalla del mapa de México por regiones (diseño "Mapa" de Figma).
 * <p>
 * El diseño (barra superior, menú lateral y mapa) se edita con el diseñador
 * visual de NetBeans (pestaña Design de FrmMapa.form). El mapa es un
 * {@link PanelMapa}: al pasar el mouse resalta la región y al hacer clic abre
 * su información. El botón de las tres rayas muestra u oculta el menú.
 * </p>
 */
public class FrmMapa extends javax.swing.JFrame {

    /**
     * Crea la pantalla con el menú oculto.
     */
    public FrmMapa() {
        initComponents();
        aplicarEstilos();
        panelMapa.setAlSeleccionarRegion(this::abrirRegion);
        pnlMenu.setVisible(false);
        btnAdmin.setVisible(ControladorMediator.getInstancia().esAdministrador());
        setLocationRelativeTo(null);
    }

    /**
     * Aplica lo que el diseñador no puede poner: bordes, iconos dibujados,
     * fuente manuscrita de la marca y eventos de la leyenda.
     */
    private void aplicarEstilos() {
        pnlBarra.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Estilos.VERDE_BORDE));
        pnlMenu.setBorder(BorderFactory.createLineBorder(Estilos.VERDE_BORDE, 3));
        lblMarca.setFont(Estilos.fuenteManuscrita(17));
        btnMenu.setIcon(new IconoMenu());
        btnMenu.setText("");

        JButton[] opciones = {btnPerfil, btnInicio, btnOrganizaciones, btnExperiencias, btnQuizz, btnAdmin};
        for (JButton opcion : opciones) {
            opcion.setBorder(BorderFactory.createLineBorder(Estilos.VERDE_BORDE, 3));
            opcion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        btnMenu.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRegresar.setIcon(new IconoSalir());
        btnRegresar.setIconTextGap(8);
        btnRegresar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnRegresar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        configurarLeyenda(lblNorte, Estilos.REGION_NORTE, 1);
        configurarLeyenda(lblCentro, Estilos.REGION_CENTRO, 2);
        configurarLeyenda(lblSur, Estilos.REGION_SUR, 3);
        configurarLeyenda(lblPeninsula, Estilos.REGION_PENINSULA, 4);
    }

    /**
     * Pone el círculo de color a un elemento de la leyenda y hace que, al pasar
     * el mouse, resalte la región en el mapa; con clic la abre.
     *
     * @param etiqueta etiqueta de la leyenda
     * @param color    color de la región
     * @param region   número de región (1 Norte, 2 Centro, 3 Sur, 4 Península)
     */
    private void configurarLeyenda(JLabel etiqueta, Color color, int region) {
        etiqueta.setIcon(new IconoCirculo(color));
        etiqueta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        etiqueta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                panelMapa.resaltarRegion(region);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                panelMapa.resaltarRegion(0);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                abrirRegion(PanelMapa.REGIONES[region]);
            }
        });
    }

    /**
     * Abre la pantalla de información de una región.
     * Si el menú está abierto, solo lo cierra.
     *
     * @param nombreRegion nombre de la región, por ejemplo "Región Norte"
     */
    private void abrirRegion(String nombreRegion) {
        if (pnlMenu.isVisible()) {
            pnlMenu.setVisible(false);
            return;
        }
        ControladorMediator.getInstancia().seleccionarEstado(nombreRegion);
        ControladorMediator.getInstancia().mostrarVentana(new FrmEstadoDetalle());
    }

    /**
     * Avisa que esa pantalla aún no existe y oculta el menú.
     *
     * @param opcion nombre de la opción elegida
     */
    private void avisarEligeRegion(String opcion) {
        JOptionPane.showMessageDialog(this,
                "Elige una región del mapa para ver sus " + opcion.toLowerCase() + ".");
        pnlMenu.setVisible(false);
    }

    /**
     * Muestra los datos del usuario que inició sesión.
     */
    private void mostrarPerfil() {
        UsuarioDTO usuario = ControladorMediator.getInstancia().getUsuarioActual();
        String texto = "Sin sesión";
        if (usuario != null) {
            texto = "Usuario: " + usuario.getNombreUsuario()
                    + "\nTipo de cuenta: " + usuario.getRolUsuario();
            if (usuario.getPuntuacionQuizzes() != null) {
                texto += "\nPuntuación en quizzes: " + usuario.getPuntuacionQuizzes();
            }
        }
        JOptionPane.showMessageDialog(this, texto, "Perfil", JOptionPane.PLAIN_MESSAGE);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMenu = new javax.swing.JPanel();
        btnPerfil = new javax.swing.JButton();
        btnInicio = new javax.swing.JButton();
        btnOrganizaciones = new javax.swing.JButton();
        btnExperiencias = new javax.swing.JButton();
        btnQuizz = new javax.swing.JButton();
        btnAdmin = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        pnlBarra = new javax.swing.JPanel();
        btnMenu = new javax.swing.JButton();
        lblMarca = new javax.swing.JLabel();
        lblNorte = new javax.swing.JLabel();
        lblCentro = new javax.swing.JLabel();
        lblSur = new javax.swing.JLabel();
        lblPeninsula = new javax.swing.JLabel();
        panelMapa = new presentacion.PanelMapa();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setTitle("Conociendo México");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlMenu.setBackground(new java.awt.Color(139, 177, 143));
        pnlMenu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnPerfil.setBackground(new java.awt.Color(139, 177, 143));
        btnPerfil.setFont(new java.awt.Font("Serif", 2, 20)); // NOI18N
        btnPerfil.setForeground(new java.awt.Color(255, 255, 255));
        btnPerfil.setBorderPainted(true);
        btnPerfil.setFocusPainted(false);
        btnPerfil.setOpaque(true);
        btnPerfil.setText("Perfil");
        btnPerfil.addActionListener(this::btnPerfilActionPerformed);
        pnlMenu.add(btnPerfil, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 2, 229, 58));

        btnInicio.setBackground(new java.awt.Color(139, 177, 143));
        btnInicio.setFont(new java.awt.Font("Serif", 2, 20)); // NOI18N
        btnInicio.setForeground(new java.awt.Color(255, 255, 255));
        btnInicio.setBorderPainted(true);
        btnInicio.setFocusPainted(false);
        btnInicio.setOpaque(true);
        btnInicio.setText("Inicio");
        btnInicio.addActionListener(this::btnInicioActionPerformed);
        pnlMenu.add(btnInicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 229, 58));

        btnOrganizaciones.setBackground(new java.awt.Color(139, 177, 143));
        btnOrganizaciones.setFont(new java.awt.Font("Serif", 2, 20)); // NOI18N
        btnOrganizaciones.setForeground(new java.awt.Color(255, 255, 255));
        btnOrganizaciones.setBorderPainted(true);
        btnOrganizaciones.setFocusPainted(false);
        btnOrganizaciones.setOpaque(true);
        btnOrganizaciones.setText("Organizaciones");
        btnOrganizaciones.addActionListener(this::btnOrganizacionesActionPerformed);
        pnlMenu.add(btnOrganizaciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 118, 229, 58));

        btnExperiencias.setBackground(new java.awt.Color(139, 177, 143));
        btnExperiencias.setFont(new java.awt.Font("Serif", 2, 20)); // NOI18N
        btnExperiencias.setForeground(new java.awt.Color(255, 255, 255));
        btnExperiencias.setBorderPainted(true);
        btnExperiencias.setFocusPainted(false);
        btnExperiencias.setOpaque(true);
        btnExperiencias.setText("Experiencias");
        btnExperiencias.addActionListener(this::btnExperienciasActionPerformed);
        pnlMenu.add(btnExperiencias, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 176, 229, 58));

        btnQuizz.setBackground(new java.awt.Color(139, 177, 143));
        btnQuizz.setFont(new java.awt.Font("Serif", 2, 20)); // NOI18N
        btnQuizz.setForeground(new java.awt.Color(255, 255, 255));
        btnQuizz.setBorderPainted(true);
        btnQuizz.setFocusPainted(false);
        btnQuizz.setOpaque(true);
        btnQuizz.setText("Quizz");
        btnQuizz.addActionListener(this::btnQuizzActionPerformed);
        pnlMenu.add(btnQuizz, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 234, 229, 58));

        btnAdmin.setBackground(new java.awt.Color(139, 177, 143));
        btnAdmin.setFont(new java.awt.Font("Serif", 2, 20)); // NOI18N
        btnAdmin.setForeground(new java.awt.Color(255, 255, 255));
        btnAdmin.setBorderPainted(true);
        btnAdmin.setFocusPainted(false);
        btnAdmin.setOpaque(true);
        btnAdmin.setText("Administrar");
        btnAdmin.addActionListener(this::btnAdminActionPerformed);
        pnlMenu.add(btnAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 292, 229, 58));

        btnRegresar.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        btnRegresar.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresar.setBorderPainted(false);
        btnRegresar.setContentAreaFilled(false);
        btnRegresar.setFocusPainted(false);
        btnRegresar.setText("regresar");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);
        pnlMenu.add(btnRegresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 392, 190, 40));
        getContentPane().add(pnlMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 235, 449));

        pnlBarra.setBackground(new java.awt.Color(65, 119, 72));
        pnlBarra.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnMenu.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        btnMenu.setForeground(new java.awt.Color(255, 255, 255));
        btnMenu.setBorderPainted(false);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setFocusPainted(false);
        btnMenu.setText(" ");
        btnMenu.addActionListener(this::btnMenuActionPerformed);
        pnlBarra.add(btnMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(8, 4, 44, 38));

        lblMarca.setFont(new java.awt.Font("Segoe Script", 0, 17)); // NOI18N
        lblMarca.setForeground(new java.awt.Color(255, 255, 255));
        lblMarca.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblMarca.setText("Conociendo México");
        pnlBarra.add(lblMarca, new org.netbeans.lib.awtextra.AbsoluteConstraints(63, 12, 200, 24));

        lblNorte.setFont(new java.awt.Font("Serif", 0, 17)); // NOI18N
        lblNorte.setForeground(new java.awt.Color(255, 255, 255));
        lblNorte.setIconTextGap(12);
        lblNorte.setText("Norte");
        pnlBarra.add(lblNorte, new org.netbeans.lib.awtextra.AbsoluteConstraints(348, 8, 130, 32));

        lblCentro.setFont(new java.awt.Font("Serif", 0, 17)); // NOI18N
        lblCentro.setForeground(new java.awt.Color(255, 255, 255));
        lblCentro.setIconTextGap(12);
        lblCentro.setText("Centro");
        pnlBarra.add(lblCentro, new org.netbeans.lib.awtextra.AbsoluteConstraints(462, 8, 130, 32));

        lblSur.setFont(new java.awt.Font("Serif", 0, 17)); // NOI18N
        lblSur.setForeground(new java.awt.Color(255, 255, 255));
        lblSur.setIconTextGap(12);
        lblSur.setText("Sur");
        pnlBarra.add(lblSur, new org.netbeans.lib.awtextra.AbsoluteConstraints(595, 8, 130, 32));

        lblPeninsula.setFont(new java.awt.Font("Serif", 0, 17)); // NOI18N
        lblPeninsula.setForeground(new java.awt.Color(255, 255, 255));
        lblPeninsula.setIconTextGap(12);
        lblPeninsula.setText("Península");
        pnlBarra.add(lblPeninsula, new org.netbeans.lib.awtextra.AbsoluteConstraints(709, 8, 130, 32));
        getContentPane().add(pnlBarra, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1040, 48));

        getContentPane().add(panelMapa, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 48, 1040, 451));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPerfilActionPerformed
        mostrarPerfil();
    }//GEN-LAST:event_btnPerfilActionPerformed

    private void btnInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInicioActionPerformed
        pnlMenu.setVisible(false);
    }//GEN-LAST:event_btnInicioActionPerformed

    private void btnOrganizacionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrganizacionesActionPerformed
        avisarEligeRegion("Organizaciones");
    }//GEN-LAST:event_btnOrganizacionesActionPerformed

    private void btnExperienciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExperienciasActionPerformed
        avisarEligeRegion("Experiencias");
    }//GEN-LAST:event_btnExperienciasActionPerformed

    private void btnQuizzActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuizzActionPerformed
        avisarEligeRegion("Quizzes");
    }//GEN-LAST:event_btnQuizzActionPerformed

    private void btnAdminActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdminActionPerformed
        ControladorMediator.getInstancia().mostrarVentana(new FrmAdmin());
    }//GEN-LAST:event_btnAdminActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        ControladorMediator.getInstancia().mostrarVentana(new FrmInicio());
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuActionPerformed
        pnlMenu.setVisible(!pnlMenu.isVisible());
    }//GEN-LAST:event_btnMenuActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdmin;
    private javax.swing.JButton btnExperiencias;
    private javax.swing.JButton btnInicio;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnOrganizaciones;
    private javax.swing.JButton btnPerfil;
    private javax.swing.JButton btnQuizz;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel lblCentro;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblNorte;
    private javax.swing.JLabel lblPeninsula;
    private javax.swing.JLabel lblSur;
    private presentacion.PanelMapa panelMapa;
    private javax.swing.JPanel pnlBarra;
    private javax.swing.JPanel pnlMenu;
    // End of variables declaration//GEN-END:variables

    /**
     * Icono de las tres rayas del botón de menú.
     */
    private static class IconoMenu implements Icon {

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            g.setColor(new Color(30, 30, 30));
            for (int i = 0; i < 3; i++) {
                g.fillRect(x, y + i * 8, 40, 3);
            }
        }

        @Override
        public int getIconWidth() {
            return 40;
        }

        @Override
        public int getIconHeight() {
            return 19;
        }
    }

    /**
     * Círculo de color de la leyenda.
     */
    private static class IconoCirculo implements Icon {

        private final Color color;

        IconoCirculo(Color color) {
            this.color = color;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillOval(x, y, 32, 32);
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 32;
        }

        @Override
        public int getIconHeight() {
            return 32;
        }
    }

    /**
     * Icono verde de "salir" (corchete con flecha) del botón regresar.
     */
    private static class IconoSalir implements Icon {

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Estilos.VERDE_BOTON);
            g2.setStroke(new java.awt.BasicStroke(3f));
            g2.drawPolyline(new int[]{x + 9, x, x, x + 9}, new int[]{y, y, y + 24, y + 24}, 4);
            g2.drawLine(x + 6, y + 12, x + 26, y + 12);
            g2.drawPolyline(new int[]{x + 19, x + 26, x + 19}, new int[]{y + 5, y + 12, y + 19}, 3);
            g2.dispose();
        }

        @Override
        public int getIconWidth() {
            return 28;
        }

        @Override
        public int getIconHeight() {
            return 26;
        }
    }
}
