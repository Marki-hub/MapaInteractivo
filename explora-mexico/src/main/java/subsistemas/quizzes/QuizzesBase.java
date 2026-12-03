package subsistemas.quizzes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Pregunta;
import model.Quiz;
import model.Respuesta;
import org.bson.types.ObjectId;

/**
 * Quizzes básicos que trae cada región. Todas las preguntas salen de la
 * información que muestra FrmEstadoDetalle (Información, Clima, Animales y
 * Plantas), así el estudiante puede contestarlas después de leer la región.
 * <p>
 * Cada región tiene dos quizzes: uno de información y clima, y otro de fauna y
 * flora. {@link QuizBO} los guarda en MongoDB la primera vez que una región no
 * tiene ningún quiz.
 * </p>
 */
final class QuizzesBase {

    private QuizzesBase() {
    }

    /**
     * Devuelve los quizzes básicos de una región.
     *
     * @param nombreRegion nombre exacto de la región (ej. "Región Norte")
     * @return lista de quizzes nuevos; vacía si la región no tiene quizzes base
     */
    static List<Quiz> paraRegion(String nombreRegion) {
        List<Quiz> quizzes = new ArrayList<>();
        if (nombreRegion == null) {
            return quizzes;
        }
        switch (nombreRegion) {
            case "Región Norte" -> {
                quizzes.add(quiz("Información y clima de la Región Norte",
                        pregunta("¿Cuál de estos estados pertenece a la Región Norte?",
                                "Sonora", "Chiapas", "Quintana Roo"),
                        pregunta("¿Qué paisaje destaca en la Región Norte?",
                                "Extensos desiertos", "Selvas altas", "Cenotes y plataforma calcárea"),
                        pregunta("¿Cómo es el clima predominante de la Región Norte?",
                                "Seco y extremo", "Cálido húmedo con abundantes lluvias", "Templado subhúmedo con lluvias en verano"),
                        pregunta("¿Qué temperatura pueden superar los veranos en las zonas desérticas del norte?",
                                "Más de 40 °C", "Cerca de 20 °C", "Menos de 10 °C"),
                        pregunta("¿En qué sierra hay inviernos fríos dentro de la Región Norte?",
                                "Sierra Madre Occidental", "Sierra Madre del Sur", "Sierra de Chiapas")));
                quizzes.add(quiz("Fauna y flora de la Región Norte",
                        pregunta("¿Qué animal es una subespecie en peligro crítico de extinción, emblemática del Desierto de Sonora?",
                                "Berrendo Sonorense", "Borrego Cimarrón", "Tapir Centroamericano"),
                        pregunta("¿Dónde es famoso el Borrego Cimarrón?",
                                "Isla Tiburón y Sierra del Pinacate", "Celestún y Ría Lagartos", "Canales de Xochimilco"),
                        pregunta("¿Qué planta puede superar los 10 metros de altura y vivir más de 150 años?",
                                "Saguaro", "Agave", "Pitahaya"),
                        pregunta("¿De qué planta es base el bacanora, bebida típica de Sonora?",
                                "Agave", "Saguaro", "Ceiba")));
            }
            case "Región Centro" -> {
                quizzes.add(quiz("Información y clima de la Región Centro",
                        pregunta("¿Cuál de estos estados pertenece a la Región Centro?",
                                "Guanajuato", "Sonora", "Tabasco"),
                        pregunta("¿Qué caracteriza a los estados de la Región Centro?",
                                "Valles fértiles y bosques templados", "Extensos desiertos", "Plataforma calcárea y cenotes"),
                        pregunta("¿Cómo es el clima de la Región Centro?",
                                "Templado subhúmedo con lluvias en verano", "Seco y extremo", "Cálido húmedo con abundantes lluvias"),
                        pregunta("¿En qué temporada llueve en la Región Centro?",
                                "Verano", "Invierno", "No llueve durante el año")));
                quizzes.add(quiz("Fauna y flora de la Región Centro",
                        pregunta("¿Qué anfibio endémico de Xochimilco tiene una capacidad única de regeneración?",
                                "Ajolote Mexicano", "Águila Real", "Tortuga Carey"),
                        pregunta("¿Qué ave rapaz es emblemática del Altiplano Central?",
                                "Águila Real", "Flamenco Rosado", "Quetzal Mesoamericano"),
                        pregunta("¿Qué árbol milenario es considerado el árbol nacional de México?",
                                "Ahuehuete", "Ceiba", "Mangle Rojo"),
                        pregunta("¿Qué flor nativa se usa desde la época prehispánica?",
                                "Cempasúchil", "Mangle Rojo", "Agave")));
            }
            case "Región Sur" -> {
                quizzes.add(quiz("Información y clima de la Región Sur",
                        pregunta("¿Cuál de estos estados pertenece a la Región Sur?",
                                "Oaxaca", "Chihuahua", "Quintana Roo"),
                        pregunta("¿Por qué destaca la Región Sur?",
                                "Es una de las zonas con mayor biodiversidad biológica y cultural de México",
                                "Tiene los desiertos más extensos del país",
                                "Tiene el Sistema Arrecifal Mesoamericano"),
                        pregunta("¿Cómo es el clima de la Región Sur?",
                                "Cálido húmedo y subhúmedo con abundantes lluvias", "Seco y extremo", "Templado subhúmedo con lluvias en verano"),
                        pregunta("¿Cuál de estos ecosistemas se menciona en la Región Sur?",
                                "Bosques de niebla", "Dunas desérticas", "Cenotes")));
                quizzes.add(quiz("Fauna y flora de la Región Sur",
                        pregunta("¿Qué ave de plumaje iridiscente habita los bosques de montaña de Chiapas y Oaxaca?",
                                "Quetzal Mesoamericano", "Águila Real", "Flamenco Rosado"),
                        pregunta("¿Qué mamífero herbívoro es clave para dispersar semillas en las selvas húmedas del sur?",
                                "Tapir Centroamericano", "Borrego Cimarrón", "Berrendo Sonorense"),
                        pregunta("¿Qué árbol sagrado de gran altura y copa frondosa vive en las selvas tropicales del sur?",
                                "Ceiba", "Ahuehuete", "Saguaro"),
                        pregunta("¿Qué especie epífita es característica de los bosques de niebla de Chiapas?",
                                "Orquídea Monja Blanca", "Saguaro", "Mangle Rojo")));
            }
            case "Región Península" -> {
                quizzes.add(quiz("Información y clima de la Región Península",
                        pregunta("¿Qué estados forman la Península de Yucatán?",
                                "Campeche, Yucatán y Quintana Roo", "Sonora, Chihuahua y Coahuila", "Oaxaca, Chiapas y Tabasco"),
                        pregunta("¿Sobre qué tipo de plataforma se encuentra la península?",
                                "Calcárea", "Volcánica", "Granítica"),
                        pregunta("¿Qué sistema arrecifal se encuentra en la Región Península?",
                                "Sistema Arrecifal Mesoamericano", "Gran Barrera de Coral", "Arrecife de las Islas Marietas"),
                        pregunta("¿Qué mares influyen en el clima de la península?",
                                "Golfo de México y Mar Caribe", "Mar de Cortés y Océano Pacífico", "Mar Báltico y Mar del Norte")));
                quizzes.add(quiz("Fauna y flora de la Región Península",
                        pregunta("¿Qué ave habita los humedales y rías de Celestún y Ría Lagartos?",
                                "Flamenco Rosado", "Quetzal Mesoamericano", "Águila Real"),
                        pregunta("¿Qué especie marina protegida anida en las playas de Campeche y Quintana Roo?",
                                "Tortuga Carey", "Ajolote Mexicano", "Tapir Centroamericano"),
                        pregunta("¿Qué ecosistema costero protege a la península contra huracanes?",
                                "Mangle Rojo", "Ceiba", "Saguaro"),
                        pregunta("¿Qué palma nativa protegida vive en las selvas bajas y dunas costeras del Caribe mexicano?",
                                "Palma Chit", "Ahuehuete", "Agave")));
            }
            default -> {
                // Región sin quizzes base
            }
        }
        return quizzes;
    }

    /** Arma un quiz con título y preguntas. */
    private static Quiz quiz(String titulo, Pregunta... preguntas) {
        return new Quiz(new ObjectId(), titulo, new ArrayList<>(Arrays.asList(preguntas)));
    }

    /**
     * Arma una pregunta de opción múltiple.
     *
     * @param enunciado   texto de la pregunta
     * @param correcta    respuesta correcta
     * @param incorrectas opciones incorrectas
     */
    private static Pregunta pregunta(String enunciado, String correcta, String... incorrectas) {
        List<String> opciones = new ArrayList<>();
        opciones.add(correcta);
        opciones.addAll(Arrays.asList(incorrectas));

        Respuesta respuesta = new Respuesta();
        respuesta.setEnunciado(correcta);
        respuesta.setEstadoRespuesta(true);
        respuesta.setOpciones(opciones);

        Pregunta pregunta = new Pregunta();
        pregunta.setEnunciado(enunciado);
        pregunta.setRespuestaCorrecta(respuesta);
        return pregunta;
    }
}
