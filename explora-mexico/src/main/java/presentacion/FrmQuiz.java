/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion;

import dto.EstadoDTO;
import dto.QuizDTO;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import model.Pregunta;
import model.Respuesta;

public class FrmQuiz extends JFrame {

    private final ControladorMediator mediator;
    private EstadoDTO regionActual;
    private QuizDTO quizActual;
    private int indicePregunta = 0;
    private final List<Respuesta> respuestasUsuario = new ArrayList<>();

    private JLabel lblTituloQuiz;
    private JLabel lblProgreso;
    private JTextArea txtEnunciado;
    private ButtonGroup grupoOpciones;
    private JPanel pnlOpciones;
    private JButton btnSiguiente;

    /**
     * Crea la pantalla del quiz que se va a contestar.
     *
     * @param quiz quiz elegido en FrmEstadoDetalle (de la región actual)
     */
    public FrmQuiz(QuizDTO quiz) {
        this.mediator = ControladorMediator.getInstancia();
        this.regionActual = mediator.getEstadoActual();
        this.quizActual = quiz;
        configurarVentana();
        inicializarComponentes();
        cargarQuizDeRegion();
    }

    private void configurarVentana() {
        setTitle("Explora México - Evaluación de Conocimientos");
        setSize(820, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        JPanel pnlPrincipal = new JPanel(new BorderLayout(15, 15));
        pnlPrincipal.setBackground(new Color(245, 248, 242));
        pnlPrincipal.setBorder(new EmptyBorder(0, 0, 20, 0));
        setContentPane(pnlPrincipal);

        // --- BARRA SUPERIOR ---
        JPanel pnlSuperior = new JPanel(new BorderLayout());
        pnlSuperior.setBackground(new Color(34, 78, 44));
        pnlSuperior.setBorder(new EmptyBorder(14, 25, 14, 25));

        lblTituloQuiz = new JLabel("QUIZ ECOLÓGICO");
        lblTituloQuiz.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTituloQuiz.setForeground(Color.WHITE);

        JButton btnCancelar = new JButton("← Volver a la Región");
        btnCancelar.setBackground(new Color(235, 115, 45));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnCancelar.setFocusPainted(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(e -> mediator.mostrarVentana(new FrmEstadoDetalle()));

        pnlSuperior.add(lblTituloQuiz, BorderLayout.WEST);
        pnlSuperior.add(btnCancelar, BorderLayout.EAST);
        pnlPrincipal.add(pnlSuperior, BorderLayout.NORTH);

        // --- TARJETA CENTRAL DE PREGUNTA ---
        JPanel pnlTarjeta = new JPanel(new BorderLayout(10, 15));
        pnlTarjeta.setBackground(Color.WHITE);
        pnlTarjeta.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(15, 35, 10, 35),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(60, 110, 71), 2),
                        new EmptyBorder(20, 25, 20, 25)
                )
        ));

        lblProgreso = new JLabel("Pregunta 1 de 1");
        lblProgreso.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblProgreso.setForeground(new Color(60, 110, 71));

        txtEnunciado = new JTextArea();
        txtEnunciado.setEditable(false);
        txtEnunciado.setLineWrap(true);
        txtEnunciado.setWrapStyleWord(true);
        txtEnunciado.setFont(new Font("SansSerif", Font.BOLD, 16));
        txtEnunciado.setBackground(Color.WHITE);
        txtEnunciado.setBorder(new EmptyBorder(5, 0, 10, 0));

        JPanel pnlEncabezadoPregunta = new JPanel(new BorderLayout(0, 8));
        pnlEncabezadoPregunta.setBackground(Color.WHITE);
        pnlEncabezadoPregunta.add(lblProgreso, BorderLayout.NORTH);
        pnlEncabezadoPregunta.add(txtEnunciado, BorderLayout.CENTER);

        pnlOpciones = new JPanel();
        pnlOpciones.setLayout(new BoxLayout(pnlOpciones, BoxLayout.Y_AXIS));
        pnlOpciones.setBackground(Color.WHITE);
        grupoOpciones = new ButtonGroup();

        pnlTarjeta.add(pnlEncabezadoPregunta, BorderLayout.NORTH);
        pnlTarjeta.add(new JScrollPane(pnlOpciones), BorderLayout.CENTER);
        pnlPrincipal.add(pnlTarjeta, BorderLayout.CENTER);

        // --- BOTÓN INFERIOR ---
        JPanel pnlInferior = new JPanel(new FlowLayout(FlowLayout.RIGHT, 35, 0));
        pnlInferior.setOpaque(false);

        btnSiguiente = new JButton("Siguiente Pregunta →");
        btnSiguiente.setBackground(new Color(235, 115, 45));
        btnSiguiente.setForeground(Color.WHITE);
        btnSiguiente.setFont(new Font("SansSerif", Font.BOLD, 15));
        btnSiguiente.setFocusPainted(false);
        btnSiguiente.setPreferredSize(new Dimension(220, 42));
        btnSiguiente.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSiguiente.addActionListener(e -> accionSiguientePregunta());

        pnlInferior.add(btnSiguiente);
        pnlPrincipal.add(pnlInferior, BorderLayout.SOUTH);
    }

    private void cargarQuizDeRegion() {
        lblTituloQuiz.setText("QUIZ: " + quizActual.getTituloQuiz().toUpperCase());
        mostrarPreguntaActual();
    }

    private void mostrarPreguntaActual() {
        List<Pregunta> preguntas = quizActual.getPreguntas();
        if (preguntas == null || preguntas.isEmpty()) {
            txtEnunciado.setText("Este quiz aún no tiene preguntas configuradas.");
            btnSiguiente.setEnabled(false);
            return;
        }

        Pregunta actual = preguntas.get(indicePregunta);
        lblProgreso.setText("Pregunta " + (indicePregunta + 1) + " de " + preguntas.size());
        txtEnunciado.setText(actual.getEnunciado());

        pnlOpciones.removeAll();
        grupoOpciones = new ButtonGroup();

        List<String> opciones = new ArrayList<>();
        if (actual.getRespuestaCorrecta() != null && actual.getRespuestaCorrecta().getOpciones() != null) {
            opciones.addAll(actual.getRespuestaCorrecta().getOpciones());
        }
        // La correcta se guarda siempre primero: se revuelven para que no sea la primera opción
        Collections.shuffle(opciones);

        for (String opcionTexto : opciones) {
            JRadioButton rb = new JRadioButton(opcionTexto);
            rb.setFont(new Font("SansSerif", Font.PLAIN, 15));
            rb.setBackground(Color.WHITE);
            rb.setActionCommand(opcionTexto);
            rb.setBorder(new EmptyBorder(8, 5, 8, 5));
            rb.setCursor(new Cursor(Cursor.HAND_CURSOR));
            grupoOpciones.add(rb);
            pnlOpciones.add(rb);
        }

        btnSiguiente.setText(indicePregunta == preguntas.size() - 1 ? "Finalizar y Calificar" : "Siguiente Pregunta →");
        pnlOpciones.revalidate();
        pnlOpciones.repaint();
    }

    private void accionSiguientePregunta() {
        if (grupoOpciones.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Selecciona una respuesta antes de continuar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String elegidaTexto = grupoOpciones.getSelection().getActionCommand();
        Respuesta respuestaElegida = new Respuesta();
        respuestaElegida.setEnunciado(elegidaTexto);
        respuestasUsuario.add(respuestaElegida);

        indicePregunta++;
        if (indicePregunta < quizActual.getPreguntas().size()) {
            mostrarPreguntaActual();
        } else {
            quizActual.setRespuestasUsuario(respuestasUsuario);
            double calificacion = mediator.evaluarQuiz(quizActual);

            String mensaje = String.format("¡Has completado el quiz!\nCalificación obtenida: %.1f / 100", calificacion);
            if (mediator.getUsuarioActual() != null && !"INVITADO".equalsIgnoreCase(mediator.getUsuarioActual().getRolUsuario())) {
                mensaje += String.format("\nTu puntuación total acumulada es: %.1f pts", mediator.getUsuarioActual().getPuntuacionQuizzes());
            }

            JOptionPane.showMessageDialog(this, mensaje, "Resultado del Quiz", JOptionPane.INFORMATION_MESSAGE);
            mediator.mostrarVentana(new FrmEstadoDetalle());
        }
    }
}
