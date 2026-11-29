package com.fronz.infeel.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Minimal i18n: add languages by adding entries to [strings] and a
 * language code in the settings screen.
 */

/**
 * A localized string in all four supported languages:
 * English (en), German (de), Spanish (es) and French (fr).
 */
data class LocStr(val en: String, val de: String, val es: String, val fr: String)

val strings: Map<String, LocStr> = mapOf(
    "wheel" to LocStr("Wheel", "Rad", "Rueda", "Roue"),
    "history" to LocStr("History", "Verlauf", "Historial", "Historique"),
    "stats" to LocStr("Stats", "Statistik", "Estadísticas", "Statistiques"),
    "settings" to LocStr("Settings", "Einstellungen", "Ajustes", "Paramètres"),
    "how_do_you_feel" to LocStr("How do\nyou feel?", "Wie fühlst\ndu dich?", "¿Cómo te\nsientes?", "Comment te\nsens-tu ?"),
    "tap_outside_hint" to LocStr("Tap a feeling to dive deeper", "Tippe auf ein Gefühl, um genauer zu werden", "Toca un sentimiento para profundizar", "Touche un sentiment pour approfondir"),
    "tap_center_save" to LocStr("Tap center to save", "Tippe auf die Mitte zum Speichern", "Toca el centro para guardar", "Touche le centre pour enregistrer"),
    "back" to LocStr("Back", "Zurück", "Atrás", "Retour"),
    "saved" to LocStr("Feeling saved 🎉", "Gefühl gespeichert 🎉", "Sentimiento guardado 🎉", "Sentiment enregistré 🎉"),
    "empty_history" to LocStr("No feelings tracked yet.\nGo back to the wheel and start!", "Noch keine Gefühle getrackt.\nGeh zurück zum Rad und leg los!", "Aún no hay sentimientos registrados.\n¡Vuelve a la rueda y empieza!", "Aucun sentiment enregistré pour l'instant.\nRetourne à la roue et commence !"),
    "delete_entry" to LocStr("Delete entry", "Eintrag löschen", "Eliminar entrada", "Supprimer l'entrée"),
    "timeline" to LocStr("Timeline", "Zeitraum", "Período", "Période"),
    "d7" to LocStr("7 days", "7 Tage", "7 días", "7 jours"),
    "d30" to LocStr("30 days", "30 Tage", "30 días", "30 jours"),
    "d90" to LocStr("90 days", "90 Tage", "90 días", "90 jours"),
    "d365" to LocStr("1 year", "1 Jahr", "1 año", "1 an"),
    "all" to LocStr("All", "Gesamt", "Todo", "Tout"),
    "entries" to LocStr("Entries", "Einträge", "Entradas", "Entrées"),
    "most_frequent" to LocStr("Most frequent", "Häufigstes", "Más frecuente", "Le plus fréquent"),
    "none" to LocStr("none", "keins", "ninguno", "aucun"),
    "theme" to LocStr("Theme", "Design", "Tema", "Thème"),
    "system" to LocStr("System", "System", "Sistema", "Système"),
    "light" to LocStr("Light", "Hell", "Claro", "Clair"),
    "dark" to LocStr("Dark", "Dunkel", "Oscuro", "Sombre"),
    "material_you" to LocStr("Material You", "Material You", "Material You", "Material You"),
    "language" to LocStr("Language", "Sprache", "Idioma", "Langue"),
    "english" to LocStr("English", "Englisch", "Inglés", "Anglais"),
    "german" to LocStr("German", "Deutsch", "Alemán", "Allemand"),
    "spanish" to LocStr("Spanish", "Spanisch", "Español", "Espagnol"),
    "french" to LocStr("French", "Französisch", "Francés", "Français"),
    "wheel_label" to LocStr("Emotion wheel", "Gefühlsrad", "Rueda de emociones", "Roue des émotions"),
    "wheel_infeel" to LocStr("Feelings Wheel — Infeel, 2026", "Feelings Wheel — Infeel, 2026", "Feelings Wheel — Infeel, 2026", "Feelings Wheel — Infeel, 2026"),
    "wheel_willcox1982" to LocStr("Feeling Wheel — Gloria Willcox, 1982", "Feeling Wheel — Gloria Willcox, 1982", "Rueda de sentimientos — Gloria Willcox, 1982", "Roue des sentiments — Gloria Willcox, 1982"),
    "wheel_zeiger2026" to LocStr("Feelings Wheel — Kalen Zeiger, 2026", "Feelings Wheel — Kalen Zeiger, 2026", "Rueda de sentimientos — Kalen Zeiger, 2026", "Roue des sentiments — Kalen Zeiger, 2026"),
    "wheel_thorpe2025" to LocStr("Open Emotion Wheel — David Thorpe, 2025", "Open Emotion Wheel — David Thorpe, 2025", "Rueda abierta de emociones — David Thorpe, 2025", "Roue ouverte des émotions — David Thorpe, 2025"),
    "wheel_info" to LocStr("About this wheel", "Über dieses Rad", "Sobre esta rueda", "À propos de cette roue"),
    "wheel_sources" to LocStr("Sources", "Quellen", "Fuentes", "Sources"),
    "wheel_cores" to LocStr("Core emotions", "Kern-Emotionen", "Emociones núcleo", "Émotions principales"),
    "desc_infeel" to LocStr("The Infeel Wheel combines Gloria Willcox' classic Feeling Wheel with an additional \"Unsure\" segment, so you can log a feeling even when you're not sure what it is.  https://en.wikiversity.org/wiki/Emotion", "Das Infeel-Rad verbindet das klassische Feeling Wheel von Gloria Willcox mit einem zusätzlichen \"Unsicher\"-Segment, damit du auch dann ein Gefühl eintragen kannst, wenn du dir nicht sicher bist, was du fühlst.  https://en.wikiversity.org/wiki/Emotion", "La Rueda Infeel combina el clásico Feeling Wheel de Gloria Willcox con un segmento adicional \"Inseguro\", para que puedas registrar un sentimiento incluso cuando no estás seguro de lo que sientes.  https://en.wikiversity.org/wiki/Emotion", "La Roue Infeel combine le classique Feeling Wheel de Gloria Willcox avec un segment supplémentaire \"Incertain\", pour que tu puisses enregistrer un sentiment même lorsque tu n'es pas sûr de ce que tu ressens.  https://en.wikiversity.org/wiki/Emotion"),
    "desc_willcox1982" to LocStr("The original Feeling Wheel by Dr. Gloria Willcox, published in the Transactional Analysis Journal in 1982. Six core emotions, each with six sub-emotions and one third-level word.  https://allthefeelz.app/feeling-wheel/", "Das ursprüngliche Feeling Wheel von Dr. Gloria Willcox, veröffentlicht im Transactional Analysis Journal 1982. Sechs Kern-Emotionen, jeweils mit sechs Unter-Emotionen und einem Wort auf der dritten Ebene.  https://allthefeelz.app/feeling-wheel/", "La Rueda de Sentimientos original de la Dra. Gloria Willcox, publicada en el Transactional Analysis Journal en 1982. Seis emociones núcleo, cada una con seis subemociones y una palabra de tercer nivel.  https://allthefeelz.app/feeling-wheel/", "La Roue des Sentiments originale du Dr Gloria Willcox, publiée dans le Transactional Analysis Journal en 1982. Six émotions principales, chacune avec six sous-émotions et un mot de troisième niveau.  https://allthefeelz.app/feeling-wheel/"),
    "desc_zeiger2026" to LocStr("The Feelings Wheel by Kalen Zeiger (psychology.com, 2026). Six core emotions with two drill-down levels of three words each.  https://psychology.com/tools/feelings-wheel", "Das Feelings Wheel von Kalen Zeiger (psychology.com, 2026). Sechs Kern-Emotionen mit jeweils zwei weiteren Ebenen à drei Wörtern.  https://psychology.com/tools/feelings-wheel", "La Rueda de Sentimientos de Kalen Zeiger (psychology.com, 2026). Seis emociones núcleo con dos niveles de profundización de tres palabras cada uno.  https://psychology.com/tools/feelings-wheel", "La Roue des Sentiments de Kalen Zeiger (psychology.com, 2026). Six émotions principales avec deux niveaux d'approfondissement de trois mots chacun.  https://psychology.com/tools/feelings-wheel"),
    "desc_thorpe2025" to LocStr("The Open Emotion Wheel by David Thorpe (openemotionwheel.com, 2025). Five core emotions based on the \"select-two-emotions\" concept, with two drill-down levels.  https://openemotionwheel.com/", "Das Open Emotion Wheel von David Thorpe (openemotionwheel.com, 2025). Fünf Kern-Emotionen basierend auf dem \"wähle-zwei-Emotionen\"-Konzept, mit zwei weiteren Ebenen.  https://openemotionwheel.com/", "La Rueda Abierta de Emociones de David Thorpe (openemotionwheel.com, 2025). Cinco emociones núcleo basadas en el concepto \"elige-dos-emociones\", con dos niveles de profundización.  https://openemotionwheel.com/", "La Roue Ouverte des Émotions de David Thorpe (openemotionwheel.com, 2025). Cinq émotions principales basées sur le concept \"choisir-deux-émotions\", avec deux niveaux d'approfondissement.  https://openemotionwheel.com/"),
    "export_share" to LocStr("Export & share", "Export & Teilen", "Exportar y compartir", "Exporter et partager"),
    "export_csv" to LocStr("Export CSV (for spreadsheets)", "CSV exportieren (für Tabellen)", "Exportar CSV (para hojas de cálculo)", "Exporter en CSV (pour tableurs)"),
    "export_json" to LocStr("Export JSON (share)", "JSON exportieren (teilen)", "Exportar JSON (compartir)", "Exporter en JSON (partager)"),
    "export_txt" to LocStr("Export as plain text", "Als Klartext exportieren", "Exportar como texto sin formato", "Exporter en texte brut"),
    "backup" to LocStr("Backup", "Backup", "Copia de seguridad", "Sauvegarde"),
    "backup_save" to LocStr("Choose save location…", "Speicherort auswählen", "Elegir ubicación de guardado…", "Choisir l'emplacement…"),
    "backup_now" to LocStr("Backup now", "Backup jetzt", "Hacer copia ahora", "Sauvegarder maintenant"),
    "backup_never" to LocStr("Never", "Nie", "Nunca", "Jamais"),
    "backup_open" to LocStr("Every app open", "Bei jedem Öffnen der App", "Cada vez que se abre la app", "À chaque ouverture de l'app"),
    "backup_weekly" to LocStr("Once a week", "Einmal pro Woche", "Una vez por semana", "Une fois par semaine"),
    "backup_monthly" to LocStr("Once a month", "Einmal pro Monat", "Una vez al mes", "Une fois par mois"),
    "last_backup" to LocStr("Last backup", "Letztes Backup", "Última copia de seguridad", "Dernière sauvegarde"),
    "backup_folder" to LocStr("Backup folder", "Backup-Ordner", "Carpeta de copias de seguridad", "Dossier de sauvegarde"),
    "never" to LocStr("never", "nie", "nunca", "jamais"),
    "auto_backup_saved" to LocStr("Automatic backup saved", "Automatisches Backup gespeichert", "Copia de seguridad automática guardada", "Sauvegarde automatique enregistrée"),
    "about" to LocStr("About", "Über", "Acerca de", "À propos"),
    "about_github" to LocStr("GitHub repository (placeholder)", "GitHub-Repository (Platzhalter)", "Repositorio de GitHub (ejemplo)", "Dépôt GitHub (exemple)"),
    "add_note" to LocStr("Add note", "Notiz hinzufügen", "Añadir nota", "Ajouter une note"),
    "note_label" to LocStr("Reason / note", "Grund / Notiz", "Motivo / nota", "Raison / note"),
    "note_hint" to LocStr("e.g. what triggered this feeling…", "z.B. was dieses Gefühl ausgelöst hat…", "p. ej., qué desencadenó este sentimiento…", "p. ex. ce qui a provoqué ce sentiment…"),
    "save" to LocStr("Save", "Speichern", "Guardar", "Enregistrer"),
    "deleted_emotion" to LocStr("Entry %1s deleted", "Eintrag %1s gelöscht", "Entrada %1s eliminada", "Entrée %1s supprimée"),
    "undo" to LocStr("Undo", "Rückgängig", "Deshacer", "Annuler"),
    "why_feel" to LocStr("Why are you %1s?", "Warum bist du %1s?", "¿Por qué estás %1s?", "Pourquoi es-tu %1s ?"),
    "why_felt" to LocStr("Why were you %1s?", "Warum warst du %1s?", "¿Por qué estabas %1s?", "Pourquoi étais-tu %1s ?"),
    "trend" to LocStr("Trend", "Verlauf", "Tendencia", "Tendance"),
    "top_sub" to LocStr("Most frequent sub-emotions", "Häufigste Unter-Gefühle", "Subemociones más frecuentes", "Sous-émotions les plus fréquentes"),
    "weekday_pattern" to LocStr("Weekday pattern", "Wochentag-Muster", "Patrón por día de la semana", "Motif par jour de la semaine"),
    "time_pattern" to LocStr("Time of day", "Tageszeit", "Hora del día", "Moment de la journée"),
    "current_wheel" to LocStr("Currently selected wheel", "Aktuell eingestelltes Wheel", "Rueda actualmente seleccionada", "Roue actuellement sélectionnée"),
    "morning" to LocStr("Morning", "Morgen", "Mañana", "Matin"),
    "afternoon" to LocStr("Afternoon", "Nachmittag", "Tarde", "Après-midi"),
    "evening" to LocStr("Evening", "Abend", "Anochecer", "Soir"),
    "night" to LocStr("Night", "Nacht", "Noche", "Nuit"),
    "export_summary" to LocStr("Export summary image", "Zusammenfassung als Bild exportieren", "Exportar resumen como imagen", "Exporter le résumé en image"),
    "export_summary_desc" to LocStr("Share a summary for a therapist visit", "Zusammenfassung für einen Therapiebesuch teilen", "Comparte un resumen para una visita al terapeuta", "Partage un résumé pour une visite chez le thérapeute"),
    "summary_title" to LocStr("Infeel — Feeling Summary", "Infeel — Gefühls-Zusammenfassung", "Infeel — Resumen de Sentimientos", "Infeel — Résumé des Sentiments"),
    "summary_period" to LocStr("Period", "Zeitraum", "Período", "Période"),
    "d1" to LocStr("1 day", "1 Tag", "1 día", "1 jour"),
    "summary_period_days" to LocStr("In the last %1d days", "In den letzten %1d Tagen", "En los últimos %1d días", "Au cours des %1d derniers jours"),
    "summary_period_24h" to LocStr("In the last 24 hours", "In den letzten 24 Stunden", "En las últimas 24 horas", "Au cours des 24 dernières heures"),
    "summary_period_all" to LocStr("In total", "Insgesamt", "En total", "Au total"),
    "summary_count_zero" to LocStr("no feelings were logged", "wurden keine Gefühle eingetragen", "no se registraron sentimientos", "aucun sentiment n'a été enregistré"),
    "summary_count_one" to LocStr("one feeling was logged", "wurde ein Gefühl eingetragen", "se registró un sentimiento", "un sentiment a été enregistré"),
    "summary_count_many" to LocStr("%1d feelings were logged", "wurden %1d Gefühle eingetragen", "se registraron %1d sentimientos", "%1d sentiments ont été enregistrés"),
    "summary_top_two" to LocStr("“%1s” was logged most often, followed by “%2s”.", "Am häufigsten wurde „%1s“ eingetragen, gefolgt von „%2s“.", "El sentimiento más frecuente fue «%1s», seguido de «%2s».", "Le sentiment le plus fréquent était « %1s », suivi de « %2s »."),
    "summary_top_one" to LocStr("“%1s” was logged most often.", "Am häufigsten wurde „%1s“ eingetragen.", "El sentimiento más frecuente fue «%1s».", "Le sentiment le plus fréquent était « %1s »."),
    "backup_restore" to LocStr("Restore from backup…", "Backup wiederherstellen…", "Restaurar desde una copia…", "Restaurer depuis une sauvegarde…"),
    "backup_saved" to LocStr("Backup saved", "Backup gespeichert", "Copia de seguridad guardada", "Sauvegarde enregistrée"),
    "restore_hint" to LocStr("Pick a .json backup file saved earlier", "Wähle eine früher gespeicherte .json-Backup-Datei", "Elige un archivo de copia .json guardado antes", "Choisissez un fichier de sauvegarde .json enregistré précédemment"),
    "import_json" to LocStr("Restore from JSON backup", "Aus JSON-Backup wiederherstellen", "Restaurar desde copia JSON", "Restaurer depuis une sauvegarde JSON"),
    "restored" to LocStr("Restored %1d entries", "%1d Einträge wiederhergestellt", "%1d entradas restauradas", "%1d entrées restaurées"),
    "no_valid_file" to LocStr("Could not read this file", "Datei konnte nicht gelesen werden", "No se pudo leer este archivo", "Impossible de lire ce fichier"),
    "clear_history" to LocStr("Delete all entries", "Alle Einträge löschen", "Eliminar todas las entradas", "Supprimer toutes les entrées"),
    "confirm_clear" to LocStr("Really delete the whole history?", "Wirklich den gesamten Verlauf löschen?", "¿Seguro que quieres eliminar todo el historial?", "Vraiment supprimer tout l'historique ?"),
    "cancel" to LocStr("Cancel", "Abbrechen", "Cancelar", "Annuler"),
    "ok" to LocStr("OK", "OK", "OK", "OK"),
    "cleared" to LocStr("History deleted", "Verlauf gelöscht", "Historial eliminado", "Historique supprimé"),
    "entries_deleted" to LocStr("%1d entries deleted", "%1d Einträge gelöscht", "%1d entradas eliminadas", "%1d entrées supprimées"),
    "entry_deleted" to LocStr("1 entry deleted", "1 Eintrag gelöscht", "1 entrada eliminada", "1 entrée supprimée"),
    "default_timeline" to LocStr("Default timeline for stats", "Standard-Zeitraum für Statistik", "Período predeterminado para estadísticas", "Période par défaut pour les statistiques"),
    "about_hint" to LocStr("Feeling wheel based on Dr. Gloria Willcox' Feelings Wheel", "Gefühlsrad nach dem Feelings Wheel von Dr. Gloria Willcox", "Rueda de sentimientos basada en la Feelings Wheel de la Dra. Gloria Willcox", "Roue des sentiments basée sur la Feelings Wheel du Dr Gloria Willcox"),
    "emotion_hints" to LocStr("Emotion hints", "Emotions-Hinweise", "Pistas de emociones", "Indices sur les émotions"),
    "show_emotion_info" to LocStr("Show short description on each emotion", "Kurzbeschreibung bei jeder Emotion anzeigen", "Mostrar descripción breve en cada emoción", "Afficher une courte description pour chaque émotion"),
    "part_of" to LocStr("Part of: %1s", "Teil von: %1s", "Parte de: %1s", "Fait partie de : %1s"),

    // ---- emotion names (core) ----
    "Unsure" to LocStr("Unsure", "Unsicher", "Inseguro", "Incertain"),
    "Fearful" to LocStr("Fearful", "Ängstlich", "Temeroso", "Craintif"),
    "Angry" to LocStr("Angry", "Wütend", "Enojado", "En colère"),
    "Disgusted" to LocStr("Disgusted", "Angewidert", "Disgustado", "Dégouté"),
    "Sad" to LocStr("Sad", "Traurig", "Triste", "Triste"),
    "Happy" to LocStr("Happy", "Glücklich", "Feliz", "Heureux"),
    "Surprised" to LocStr("Surprised", "Überrascht", "Sorprendido", "Surpris"),
    "Bad" to LocStr("Bad", "Schlecht", "Mal", "Mal"),
    "Afraid" to LocStr("Afraid", "Verängstigt", "Asustado", "Effrayé"),

    // ---- emotion names (level 2) ----
    "Confused" to LocStr("Confused", "Verwirrt", "Confundido", "Confus"),
    "Embarrassed" to LocStr("Embarrassed", "Verlegen", "Avergonzado", "Gêné"),
    "Hesitant" to LocStr("Hesitant", "Zögerlich", "Indeciso", "Hésitant"),
    "Scared" to LocStr("Scared", "Erschrocken", "Asustado", "Effrayé"),
    "Anxious" to LocStr("Anxious", "Besorgt", "Ansioso", "Anxieux"),
    "Insecure" to LocStr("Insecure", "Unsicher", "Inseguro", "Peu sûr de soi"),
    "Weak" to LocStr("Weak", "Schwach", "Débil", "Faible"),
    "Rejected" to LocStr("Rejected", "Abgelehnt", "Rechazado", "Rejeté"),
    "Threatened" to LocStr("Threatened", "Bedroht", "Amenazado", "Menacé"),
    "Let down" to LocStr("Let down", "Im Stich\ngelassen", "Decepcionado", "Déçu"),
    "Humiliated" to LocStr("Humiliated", "Gedemütigt", "Humillado", "Humilié"),
    "Bitter" to LocStr("Bitter", "Verbittert", "Amargado", "Amer"),
    "Mad" to LocStr("Mad", "Böse", "Enfadado", "Fâché"),
    "Aggressive" to LocStr("Aggressive", "Aggressiv", "Agresivo", "Agressif"),
    "Frustrated" to LocStr("Frustrated", "Frustriert", "Frustrado", "Frustré"),
    "Distant" to LocStr("Distant", "Distanziert", "Distante", "Distant"),
    "Critical" to LocStr("Critical", "Kritisch", "Crítico", "Critique"),
    "Disapproving" to LocStr("Disapproving", "Missbilligend", "Desaprobador", "Désapprobateur"),
    "Disappointed" to LocStr("Disappointed", "Enttäuscht", "Decepcionado", "Déçu"),
    "Awful" to LocStr("Awful", "Scheußlich", "Horrible", "Affreux"),
    "Repelled" to LocStr("Repelled", "Abgestoßen", "Repugnado", "Repoussé"),
    "Hurt" to LocStr("Hurt", "Verletzt", "Herido", "Blessé"),
    "Depressed" to LocStr("Depressed", "Deprimiert", "Deprimido", "Déprimé"),
    "Guilty" to LocStr("Guilty", "Schuldig", "Culpable", "Coupable"),
    "Despair" to LocStr("Despair", "Verzweifelt", "Desesperado", "Désespéré"),
    "Vulnerable" to LocStr("Vulnerable", "Verwundbar", "Vulnerable", "Vulnérable"),
    "Lonely" to LocStr("Lonely", "Einsam", "Solo", "Seul"),
    "Optimistic" to LocStr("Optimistic", "Optimistisch", "Optimista", "Optimiste"),
    "Trusting" to LocStr("Trusting", "Vertrauensvoll", "Confiado", "Confiant"),
    "Peaceful" to LocStr("Peaceful", "Friedlich", "Tranquilo", "Paisible"),
    "Powerful" to LocStr("Powerful", "Mächtig", "Poderoso", "Puissant"),
    "Accepted" to LocStr("Accepted", "Akzeptiert", "Aceptado", "Accepté"),
    "Proud" to LocStr("Proud", "Stolz", "Orgulloso", "Fier"),
    "Interested" to LocStr("Interested", "Interessiert", "Interesado", "Intéressé"),
    "Content" to LocStr("Content", "Zufrieden", "Contento", "Content"),
    "Playful" to LocStr("Playful", "Verspielt", "Juguetón", "Espiègle"),
    "Excited" to LocStr("Excited", "Aufgeregt", "Emocionado", "Excité"),
    "Amazed" to LocStr("Amazed", "Erstaunt", "Asombrado", "Étonné"),
    "Startled" to LocStr("Startled", "Erschreckt", "Sobresaltado", "Sursauté"),
    "Tired" to LocStr("Tired", "Müde", "Cansado", "Fatigué"),
    "Stressed" to LocStr("Stressed", "Gestresst", "Estresado", "Stressé"),
    "Busy" to LocStr("Busy", "Beschäftigt", "Ocupado", "Occupé"),
    "Bored" to LocStr("Bored", "Gelangweilt", "Aburrido", "Ennuyé"),

    // ---- emotion names (level 3) ----
    "Perplexed" to LocStr("Perplexed", "Perplex", "Perplejo", "Perplexe"),
    "Mixed up" to LocStr("Mixed up", "Durcheinander", "Desorientado", "Désorienté"),
    "Curious" to LocStr("Curious", "Neugierig", "Curioso", "Curieux"),
    "Sceptical" to LocStr("Sceptical", "Skeptisch", "Escéptico", "Sceptique"),
    "Reserved" to LocStr("Reserved", "Zurückhaltend", "Reservado", "Réservé"),
    "Reluctant" to LocStr("Reluctant", "Widerwillig", "Reacio", "Réticent"),
    "Helpless" to LocStr("Helpless", "Hilflos", "Indefenso", "Désarmé"),
    "Frightened" to LocStr("Frightened", "Verängstigt", "Aterrorizado", "Terrifié"),
    "Overwhelmed" to LocStr("Overwhelmed", "Überfordert", "Abrumado", "Débordé"),
    "Worried" to LocStr("Worried", "Sorgenvoll", "Preocupado", "Inquiet"),
    "Inadequate" to LocStr("Inadequate", "Unzureichend", "Inadecuado", "Inadéquat"),
    "Inferior" to LocStr("Inferior", "Minderwertig", "Inferior", "Inférieur"),
    "Worthless" to LocStr("Worthless", "Wertlos", "Sin valor", "Sans valeur"),
    "Insignificant" to LocStr("Insignificant", "Unbedeutend", "Insignificante", "Insignifiant"),
    "Excluded" to LocStr("Excluded", "Ausgeschlossen", "Excluido", "Exclu"),
    "Persecuted" to LocStr("Persecuted", "Verfolgt", "Perseguido", "Persécuté"),
    "Nervous" to LocStr("Nervous", "Nervös", "Nervioso", "Nerveux"),
    "Exposed" to LocStr("Exposed", "Ausgeliefert", "Expuesto", "Exposé"),
    "Betrayed" to LocStr("Betrayed", "Verraten", "Traicionado", "Trahi"),
    "Resentful" to LocStr("Resentful", "Nachtragend", "Rancoroso", "Rancunier"),
    "Disrespected" to LocStr("Disrespected", "Missachtet", "Irrespetado", "Non respecté"),
    "Ridiculed" to LocStr("Ridiculed", "Verspottet", "Ridiculizado", "Ridiculisé"),
    "Indignant" to LocStr("Indignant", "Entrüstet", "Indignado", "Indigné"),
    "Violated" to LocStr("Violated", "Verletzt", "Violado", "Violé"),
    "Furious" to LocStr("Furious", "Rasend", "Furioso", "Furieux"),
    "Jealous" to LocStr("Jealous", "Eifersüchtig", "Celoso", "Jaloux"),
    "Provoked" to LocStr("Provoked", "Provoziert", "Provocado", "Provoqué"),
    "Hostile" to LocStr("Hostile", "Feindselig", "Hostil", "Hostile"),
    "Infuriated" to LocStr("Infuriated", "Tobend", "Enfurecido", "Enragé"),
    "Annoyed" to LocStr("Annoyed", "Verärgert", "Molesto", "Agacé"),
    "Withdrawn" to LocStr("Withdrawn", "Zurückgezogen", "Retraído", "Replié"),
    "Numb" to LocStr("Numb", "Taub", "Entumecido", "Engourdi"),
    "Skeptical" to LocStr("Skeptical", "Skeptisch", "Escéptico", "Sceptique"),
    "Dismissive" to LocStr("Dismissive", "Herablassend", "Despectivo", "Dédaigneux"),
    "Judgemental" to LocStr("Judgemental", "Verurteilend", "Prejuicioso", "Jugeant"),
    "Appalled" to LocStr("Appalled", "Entsetzt", "Consternado", "Atterré"),
    "Revolted" to LocStr("Revolted", "Ekel", "Asqueado", "Révolté"),
    "Nauseated" to LocStr("Nauseated", "Übel", "Con náuseas", "Écœuré"),
    "Detestable" to LocStr("Detestable", "Abscheulich", "Detestable", "Détestable"),
    "Horrified" to LocStr("Horrified", "Entsetzt", "Horrorizado", "Horrorisé"),
    "Disillusioned" to LocStr("Disillusioned", "Desillusioniert", "Desilusionado", "Désillusionné"),
    "Shocked" to LocStr("Shocked", "Schockiert", "Conmocionado", "Choqué"),
    "Dismayed" to LocStr("Dismayed", "Bestürzt", "Desalentado", "Consterné"),
    "Sleepy" to LocStr("Sleepy", "Schläfrig", "Somnoliento", "Endormi"),
    "Unfocused" to LocStr("Unfocused", "Unfokussiert", "Disperso", "Dissipé"),
    "Out of control" to LocStr("Out of control", "Außer Kontrolle", "Fuera de control", "Hors de contrôle"),
    "Pressured" to LocStr("Pressured", "Unter Druck", "Bajo presión", "Sous pression"),
    "Rushed" to LocStr("Rushed", "Gehetzt", "Apresurado", "Pressé"),
    "Indifferent" to LocStr("Indifferent", "Gleichgültig", "Indiferente", "Indifférent"),
    "Apathetic" to LocStr("Apathetic", "Apathisch", "Apático", "Apathique"),
    "Hopeful" to LocStr("Hopeful", "Hoffnungsvoll", "Esperanzado", "Plein d'espoir"),
    "Inspired" to LocStr("Inspired", "Inspiriert", "Inspirado", "Inspiré"),
    "Sensitive" to LocStr("Sensitive", "Sensibel", "Sensible", "Sensible"),
    "Intimate" to LocStr("Intimate", "Intim", "Íntimo", "Intime"),
    "Loving" to LocStr("Loving", "Liebevoll", "Amoroso", "Affectueux"),
    "Thankful" to LocStr("Thankful", "Erkenntlich", "Reconocido", "Obligé"),
    "Courageous" to LocStr("Courageous", "Mutig", "Valiente", "Courageux"),
    "Creative" to LocStr("Creative", "Kreativ", "Creativo", "Créatif"),
    "Respected" to LocStr("Respected", "Respektiert", "Respetado", "Respecté"),
    "Valued" to LocStr("Valued", "Geschätzt", "Valorado", "Apprécié"),
    "Successful" to LocStr("Successful", "Erfolgreich", "Exitoso", "Réussi"),
    "Confident" to LocStr("Confident", "Selbstbewusst", "Seguro de sí mismo", "Sûr de soi"),
    "Inquisitive" to LocStr("Inquisitive", "Wissbegierig", "Inquisitivo", "Curieux"),
    "Free" to LocStr("Free", "Frei", "Libre", "Libre"),
    "Joyful" to LocStr("Joyful", "Fröhlich", "Alegre", "Joyeux"),
    "Aroused" to LocStr("Aroused", "Erregt", "Excitado", "Excité"),
    "Cheeky" to LocStr("Cheeky", "Frech", "Travieso", "Coquin"),
    "Eager" to LocStr("Eager", "Begierig", "Entusiasta", "Avide"),
    "Energetic" to LocStr("Energetic", "Energiegeladen", "Energético", "Énergique"),
    "Astonished" to LocStr("Astonished", "Sprachlos", "Atónito", "Ébahi"),
    "Awe" to LocStr("Awe", "Ehrfurcht", "Asombro", "Admiration"),
    "Grief" to LocStr("Grief", "Trauer", "Duelo", "Chagrin"),
    "Powerless" to LocStr("Powerless", "Machtlos", "Impotente", "Impuissant"),
    "Victimized" to LocStr("Victimized", "Viktimisiert", "Victimizado", "Victimisé"),
    "Fragile" to LocStr("Fragile", "Zerbrechlich", "Frágil", "Fragile"),
    "Isolated" to LocStr("Isolated", "Isoliert", "Aislado", "Isolé"),
    "Abandoned" to LocStr("Abandoned", "Verlassen", "Abandonado", "Abandonné"),
    "Empty" to LocStr("Empty", "Leer", "Vacío", "Vide"),
    "Remorseful" to LocStr("Remorseful", "Reuevoll", "Arrepentido", "Plein de remords"),
    "Ashamed" to LocStr("Ashamed", "Beschämt", "Avergonzado", "Honteux"),

    // ---- Willcox 1982 additions ----
    "Rage" to LocStr("Rage", "Raserei", "Furia", "Rage"),
    "Hateful" to LocStr("Hateful", "Hasserfüllt", "Odioso", "Haineux"),
    "Selfish" to LocStr("Selfish", "Selbstsüchtig", "Egoísta", "Égoïste"),
    "Irritated" to LocStr("Irritated", "Gereizt", "Irritado", "Irrité"),
    "Bewildered" to LocStr("Bewildered", "Fassungslos", "Desconcertado", "Stupéfait"),
    "Discouraged" to LocStr("Discouraged", "Entmutigt", "Desalentado", "Découragé"),
    "Submissive" to LocStr("Submissive", "Unterwürfig", "Sumiso", "Soumis"),
    "Foolish" to LocStr("Foolish", "Töricht", "Tonto", "Insensé"),
    "Sexy" to LocStr("Sexy", "Sexy", "Sexy", "Sexy"),
    "Fascinating" to LocStr("Fascinating", "Faszinierend", "Fascinante", "Fascinant"),
    "Stimulating" to LocStr("Stimulating", "Anregend", "Estimulante", "Stimulant"),
    "Amused" to LocStr("Amused", "Amüsiert", "Divertido", "Amusé"),
    "Extravagant" to LocStr("Extravagant", "Extravagant", "Extravagante", "Extravagant"),
    "Aware" to LocStr("Aware", "Bewusst", "Consciente", "Conscient"),
    "Delightful" to LocStr("Delightful", "Erfreulich", "Encantador", "Délectable"),
    "Cheerful" to LocStr("Cheerful", "Gut gelaunt", "Alegre", "De bonne humeur"),
    "Satisfied" to LocStr("Satisfied", "Befriedigt", "Satisfecho", "Satisfait"),
    "Appreciated" to LocStr("Appreciated", "Wertgeschätzt", "Apreciado", "Apprécié"),
    "Valuable" to LocStr("Valuable", "Wertvoll", "Valioso", "Précieux"),
    "Worthwhile" to LocStr("Worthwhile", "Lohnenswert", "Vale la pena", "Qui vaut la peine"),
    "Important" to LocStr("Important", "Wichtig", "Importante", "Important"),
    "Intelligent" to LocStr("Intelligent", "Intelligent", "Inteligente", "Intelligent"),
    "Faithful" to LocStr("Faithful", "Treu", "Fiel", "Fidèle"),
    "Nurturing" to LocStr("Nurturing", "Fürsorglich", "Nutritivo", "Bienveillant"),
    "Sentimental" to LocStr("Sentimental", "Sentimental", "Sentimental", "Sentimental"),
    "Serene" to LocStr("Serene", "Gelassen", "Sereno", "Serein"),
    "Responsive" to LocStr("Responsive", "Empfänglich", "Receptivo", "Réceptif"),
    "Thoughtful" to LocStr("Thoughtful", "Nachdenklich", "Atento", "Prévenant"),
    "Relaxed" to LocStr("Relaxed", "Entspannt", "Relajado", "Détendu"),
    "Pensive" to LocStr("Pensive", "Sinnend", "Pensativo", "Pensif"),
    "Bashful" to LocStr("Bashful", "Schüchtern", "Tímido", "Pudique"),
    "Stupid" to LocStr("Stupid", "Dumm", "Estúpido", "Bête"),
    "Miserable" to LocStr("Miserable", "Elend", "Miserable", "Misérable"),
    "Daring" to LocStr("Daring", "Wagemutig", "Audaz", "Téméraire"),

    // ---- Zeiger 2026 additions ----
    "Grateful" to LocStr("Grateful", "Dankbar", "Agradecido", "Reconnaissant"),
    "Calm" to LocStr("Calm", "Ruhig", "Tranquilo", "Calme"),
    "Settled" to LocStr("Settled", "Beruhigt", "Serenado", "Apaisé"),
    "Delighted" to LocStr("Delighted", "Erfreut", "Encantado", "Ravi"),
    "Glad" to LocStr("Glad", "Froh", "Contento", "Content"),
    "Thrilled" to LocStr("Thrilled", "Begeistert", "Emocionado", "Enthousiaste"),
    "Elated" to LocStr("Elated", "Hocherfreut", "Eufórico", "Exalté"),
    "Lighthearted" to LocStr("Lighthearted", "Unbeschwert", "Despreocupado", "Sans souci"),
    "Mischievous" to LocStr("Mischievous", "Schelmisch", "Travieso", "Malicieux"),
    "Touched" to LocStr("Touched", "Berührt", "Conmovido", "Touché"),
    "Appreciative" to LocStr("Appreciative", "Wertschätzend", "Apreciativo", "Appréciatif"),
    "Accomplished" to LocStr("Accomplished", "Vollbracht", "Realizado", "Accompli"),
    "Fulfilled" to LocStr("Fulfilled", "Erfüllt", "Pleno", "Comblé"),
    "Homesick" to LocStr("Homesick", "Heimweh", "Nostálgico", "Mal du pays"),
    "Uncertain" to LocStr("Uncertain", "Zweifelnd", "Incierto", "Incertain"),
    "Disconnected" to LocStr("Disconnected", "Abgekoppelt", "Desconectado", "Déconnecté"),
    "Deflated" to LocStr("Deflated", "Mutlos", "Desinflado", "Dégonflé"),
    "Disheartened" to LocStr("Disheartened", "Niedergeschlagen", "Desanimado", "Abattu"),
    "Sorrowful" to LocStr("Sorrowful", "Trauervoll", "Doloroso", "Affligé"),
    "Heartbroken" to LocStr("Heartbroken", "Herzgebrochen", "Destrozado", "Brisé"),
    "Grieving" to LocStr("Grieving", "In Trauer", "De luto", "En deuil"),
    "Mournful" to LocStr("Mournful", "Klagend", "Luctuoso", "Funèbre"),
    "Regretful" to LocStr("Regretful", "Bedauernd", "Arrepentido", "Plein de regrets"),
    "Sorry" to LocStr("Sorry", "Sorry", "Lo siento", "Désolé"),
    "Rueful" to LocStr("Rueful", "Wehmütig", "Compungido", "Penaud"),
    "Apprehensive" to LocStr("Apprehensive", "Beunruhigt", "Aprensivo", "Appréhensif"),
    "Intimidated" to LocStr("Intimidated", "Eingeschüchtert", "Intimidado", "Intimidé"),
    "Alarmed" to LocStr("Alarmed", "Alarmiert", "Alarmado", "Alarmée"),
    "Terrified" to LocStr("Terrified", "Panisch", "Aterrorizado", "Terrorisé"),
    "Impatient" to LocStr("Impatient", "Ungeduldig", "Impaciente", "Impatient"),
    "Exasperated" to LocStr("Exasperated", "Aufgebracht", "Exasperado", "Exaspéré"),
    "Aggravated" to LocStr("Aggravated", "Genervt", "Agravado", "Exaspéré"),
    "Offended" to LocStr("Offended", "Beleidigt", "Ofendido", "Offensé"),
    "Insulted" to LocStr("Insulted", "Beschimpft", "Insultado", "Insulté"),
    "Outraged" to LocStr("Outraged", "Empört", "Indignado", "Outré"),
    "Envious" to LocStr("Envious", "Neidisch", "Envioso", "Envieux"),
    "Awestruck" to LocStr("Awestruck", "Ehrfürchtig", "Asombrado", "Émerveillé"),
    "Dazzled" to LocStr("Dazzled", "Geblendet", "Deslumbrado", "Ébloui"),
    "Jolted" to LocStr("Jolted", "Aufgeschreckt", "Sobresaltado", "Secoué"),
    "Stunned" to LocStr("Stunned", "Betäubt", "Aturdido", "Étourdi"),
    "Shaken" to LocStr("Shaken", "Erschüttert", "Sacudido", "Bouleversé"),
    "Puzzled" to LocStr("Puzzled", "Ratlos", "Perplejo", "Perplexe"),
    "Baffled" to LocStr("Baffled", "Verblüfft", "Desconcertado", "Désarçonné"),
    "Sickened" to LocStr("Sickened", "Angeekelt", "Indispuesto", "Malade"),
    "Scandalized" to LocStr("Scandalized", "Geschockt", "Escandalizado", "Scandalisé"),

    // ---- Thorpe 2025 additions ----
    "Judgmental" to LocStr("Judgmental", "Verurteilend", "Prejuicioso", "Jugeant"),
    "Loved" to LocStr("Loved", "Geliebt", "Amado", "Aimé"),
    "Wounded" to LocStr("Wounded", "Verwundet", "Herido", "Meurtri"),
    "Victimised" to LocStr("Victimised", "Viktimisiert", "Victimizado", "Victimisé"),
    "Disenchanted" to LocStr("Disenchanted", "Desillusioniert", "Desencantado", "Désenchanté"),

    // ---- emotion descriptions (short info hints, keyed "desc_<english name>") ----
    // core
    "desc_Unsure" to LocStr("Not sure what you feel; things feel unclear.", "Du bist dir nicht sicher, was du fühlst.", "No estás seguro de lo que sientes.", "Pas sûr de ce que tu ressens."),
    "desc_Fearful" to LocStr("Afraid of something; danger feels close.", "Du hast Angst; etwas fühlt sich bedrohlich an.", "Miedo a algo; el peligro se siente cerca.", "Peur de quelque chose ; le danger semble proche."),
    "desc_Angry" to LocStr("Anger at someone or something.", "Wut auf jemanden oder etwas.", "Enfado con alguien o algo.", "Colère envers quelqu'un ou quelque chose."),
    "desc_Disgusted" to LocStr("Something feels repulsive or wrong to you.", "Etwas ekelt dich oder fühlt sich falsch an.", "Algo te parece repulsivo o incorrecto.", "Quelque chose te dégoûte ou semble faux."),
    "desc_Sad" to LocStr("Down, heavy or grieving.", "Niedergeschlagen, schwer oder trauernd.", "Decaído, pesado o con duelo.", "Abattu, lourd ou en deuil."),
    "desc_Happy" to LocStr("Joyful, light and positive.", "Fröhlich, leicht und positiv.", "Alegre, ligero y positivo.", "Joyeux, léger et positif."),
    "desc_Surprised" to LocStr("Something unexpected just happened.", "Etwas Unerwartetes ist gerade passiert.", "Acaba de pasar algo inesperado.", "Quelque chose d'imprévu vient de se produire."),
    "desc_Bad" to LocStr("Simply not feeling well overall.", "Einfach nicht wohl im Allgemeinen.", "Simplemente no te sientes bien.", "Tu ne te sens simplement pas bien."),
    "desc_Afraid" to LocStr("Feeling fear; something scares you.", "Du hast Angst; etwas macht dir Angst.", "Sientes miedo; algo te asusta.", "Tu ressens de la peur ; quelque chose t'effraie."),
    // level 2
    "desc_Confused" to LocStr("Thoughts and feelings are mixed up.", "Gedanken und Gefühle sind durcheinander.", "Pensamientos y sentimientos mezclados.", "Pensées et sentiments embrouillés."),
    "desc_Embarrassed" to LocStr("Uncomfortable because of attention or a mistake.", "Unwohl wegen Aufmerksamkeit oder eines Fehlers.", "Incómodo por la atención o un error.", "Mal à l'aise à cause de l'attention ou d'une erreur."),
    "desc_Hesitant" to LocStr("Unsure whether to act or speak.", "Unsicher, ob du handeln oder sprechen sollst.", "Inseguro de si actuar o hablar.", "Hésitant à agir ou à parler."),
    "desc_Scared" to LocStr("A sudden, strong fear.", "Eine plötzliche, starke Angst.", "Un miedo repentino e intenso.", "Une peur soudaine et forte."),
    "desc_Anxious" to LocStr("Worried about what might happen.", "Sorgenvoll wegen dem, was passieren könnte.", "Preocupado por lo que pueda pasar.", "Inquiet de ce qui pourrait arriver."),
    "desc_Insecure" to LocStr("Doubting yourself or your own worth.", "Zweifel an dir selbst oder deinem Wert.", "Dudas sobre ti mismo o tu valor.", "Doute de toi-même ou de ta valeur."),
    "desc_Weak" to LocStr("Feeling without strength or power.", "Kraftlos und ohne Macht.", "Sin fuerza ni poder.", "Sans force ni pouvoir."),
    "desc_Rejected" to LocStr("Feeling left out or not accepted.", "Abgelehnt oder ausgeschlossen fühlen.", "Sentirse excluido o no aceptado.", "Se sentir exclu ou non accepté."),
    "desc_Threatened" to LocStr("Feeling that something bad could happen.", "Das Gefühl, dass etwas Schlimmes passieren könnte.", "Sensación de que algo malo puede pasar.", "Sentiment que quelque chose de grave pourrait arriver."),
    "desc_Let down" to LocStr("Someone disappointed your trust.", "Jemand hat dein Vertrauen enttäuscht.", "Alguien defraudó tu confianza.", "Quelqu'un a déçu ta confiance."),
    "desc_Humiliated" to LocStr("Made to feel ashamed in front of others.", "Vor anderen gedemütigt worden.", "Humillado delante de otros.", "Humilié devant les autres."),
    "desc_Bitter" to LocStr("Holding onto anger over a longer time.", "Anhaltende Wut und Groll.", "Amargura y rencor guardados.", "Rancœur persistante."),
    "desc_Mad" to LocStr("Very angry, close to rage.", "Sehr wütend, nahe an der Raserei.", "Muy enfadado, cerca de la ira.", "Très en colère, proche de la rage."),
    "desc_Aggressive" to LocStr("Ready to attack or confront.", "Bereit, anzugreifen oder zu konfrontieren.", "Listo para atacar o confrontar.", "Prêt à attaquer ou à confronter."),
    "desc_Frustrated" to LocStr("Blocked from reaching a goal.", "Gehindert, ein Ziel zu erreichen.", "Bloqueado para lograr una meta.", "Empêché d'atteindre un objectif."),
    "desc_Distant" to LocStr("Emotionally withdrawn from others.", "Emotional zurückgezogen von anderen.", "Emocionalmente distante de los demás.", "Émotionnellement distant des autres."),
    "desc_Critical" to LocStr("Quick to judge and find faults.", "Schnell im Verurteilen und Fehlerfinden.", "Rápido para juzgar y señalar defectos.", "Vite à juger et à trouver des défauts."),
    "desc_Disapproving" to LocStr("Not accepting something or someone.", "Etwas oder jemanden nicht gutheißen.", "No aceptar algo o a alguien.", "Ne pas approuver quelque chose ou quelqu'un."),
    "desc_Disappointed" to LocStr("Hopes were not met.", "Erwartungen wurden nicht erfüllt.", "No se cumplieron las expectativas.", "Les attentes n'ont pas été tenues."),
    "desc_Awful" to LocStr("Something feels terrible and wrong.", "Etwas fühlt sich schrecklich und falsch an.", "Algo se siente terrible y mal.", "Quelque chose semble horrible et faux."),
    "desc_Repelled" to LocStr("Strong urge to turn away.", "Starker Drang, sich abzuwenden.", "Ganas intensas de apartarse.", "Fort envie de se détourner."),
    "desc_Hurt" to LocStr("Emotionally wounded by something.", "Emotional verletzt durch etwas.", "Herido emocionalmente por algo.", "Blessé émotionnellement par quelque chose."),
    "desc_Depressed" to LocStr("Persistent sadness and emptiness.", "Anhaltende Traurigkeit und Leere.", "Tristeza y vacío persistentes.", "Tristesse et vide persistants."),
    "desc_Guilty" to LocStr("Feeling you did something wrong.", "Das Gefühl, etwas Falsches getan zu haben.", "Sentir que hiciste algo mal.", "Se sentir coupable d'avoir fait quelque chose de mal."),
    "desc_Despair" to LocStr("Feeling hopeless, without options.", "Hoffnungslos und ohne Auswege.", "Sin esperanza ni opciones.", "Sans espoir ni issue."),
    "desc_Vulnerable" to LocStr("Feeling exposed and unprotected.", "Exponiert und ungeschützt fühlen.", "Sentirse expuesto y desprotegido.", "Se sentir exposé et sans protection."),
    "desc_Lonely" to LocStr("Feeling alone, even among others.", "Allein fühlen, auch unter Menschen.", "Sentirse solo, aunque haya gente.", "Se sentir seul, même entouré."),
    "desc_Optimistic" to LocStr("Expecting things to go well.", "Erwarten, dass es gut läuft.", "Esperar que las cosas vayan bien.", "S'attendre à ce que ça aille bien."),
    "desc_Trusting" to LocStr("Feeling safe with others.", "Sich bei anderen sicher fühlen.", "Sentirse seguro con los demás.", "Se sentir en sécurité avec les autres."),
    "desc_Peaceful" to LocStr("Calm and at ease.", "Ruhig und gelassen.", "Tranquilo y en paz.", "Calme et serein."),
    "desc_Powerful" to LocStr("Feeling strong and in control.", "Stark und alles im Griff.", "Sentirse fuerte y con control.", "Se sentir fort et maître de la situation."),
    "desc_Accepted" to LocStr("Feeling that you belong.", "Das Gefühl, dazuzugehören.", "Sentir que perteneces.", "Se sentir accepté, à sa place."),
    "desc_Proud" to LocStr("Happy with yourself or an achievement.", "Stolz auf dich oder eine Leistung.", "Orgulloso de ti o de un logro.", "Fier de soi ou d'une réussite."),
    "desc_Interested" to LocStr("Curious and engaged.", "Neugierig und engagiert.", "Curioso e interesado.", "Curieux et engagé."),
    "desc_Content" to LocStr("Satisfied; nothing is missing.", "Zufrieden; es fehlt nichts.", "Satisfecho; no falta nada.", "Content ; il ne manque rien."),
    "desc_Playful" to LocStr("Light-hearted and teasing.", "Unbeschwert und neckisch.", "Juguetón y bromista.", "Ludique et taquin."),
    "desc_Excited" to LocStr("Full of anticipation and energy.", "Voller Vorfreude und Energie.", "Lleno de expectativa y energía.", "Plein d'anticipation et d'énergie."),
    "desc_Amazed" to LocStr("Struck by something impressive.", "Beeindruckt von etwas.", "Impactado por algo impresionante.", "Frappé par quelque chose d'impressionnant."),
    "desc_Startled" to LocStr("Briefly shocked by a surprise.", "Kurz erschrocken von einer Überraschung.", "Sobresaltado por una sorpresa.", "Surpris par un bref choc."),
    "desc_Tired" to LocStr("Low energy; needing rest.", "Wenig Energie; Ruhe nötig.", "Poca energía; necesitas descansar.", "Peu d'énergie ; besoin de repos."),
    "desc_Stressed" to LocStr("Under too much pressure.", "Unter zu viel Druck.", "Bajo demasiada presión.", "Sous trop de pression."),
    "desc_Busy" to LocStr("No time; always on the go.", "Keine Zeit; immer unterwegs.", "Sin tiempo; siempre ocupado.", "Pas le temps ; toujours en mouvement."),
    "desc_Bored" to LocStr("Nothing feels interesting right now.", "Gerade fühlt sich nichts interessant an.", "Nada parece interesante ahora.", "Rien ne semble intéressant en ce moment."),
    "desc_Disenchanted" to LocStr("Lost enthusiasm or faith in something.", "Begeisterung oder Vertrauen in etwas verloren.", "Perdiste el entusiasmo o la fe en algo.", "Perdu l'enthousiasme ou la foi en quelque chose."),
)

val LocalLanguage = staticCompositionLocalOf { "en" }

@Composable
fun t(key: String): String = tr(LocalLanguage.current, key)

/** Translate an emotion name; falls back to the original if not found. */
@Composable
fun te(name: String): String = tre(LocalLanguage.current, name)

/** Non-composable variant of [t] for a given language code (e.g. bitmap rendering). */
fun tr(lang: String, key: String): String {
    val s = strings[key]
    return when (lang) {
        "de" -> s?.de
        "es" -> s?.es
        "fr" -> s?.fr
        else -> s?.en
    } ?: key
}

/** Non-composable variant of [te] for a given language code. */
fun tre(lang: String, name: String): String {
    val s = strings[name]
    return when (lang) {
        "de" -> s?.de
        "es" -> s?.es
        "fr" -> s?.fr
        else -> s?.en
    } ?: name
}

/** Short description for an emotion; falls back to [fallback] (e.g. the parent emotion), then to the name. */
@Composable
fun td(name: String, fallback: String? = null): String {
    val lang = LocalLanguage.current
    val s = strings["desc_$name"] ?: fallback?.let { strings["desc_$it"] }
    return when (lang) {
        "de" -> s?.de
        "es" -> s?.es
        "fr" -> s?.fr
        else -> s?.en
    } ?: te(name)
}

@Composable
fun resolveLanguage(pref: String): String = when (pref) {
    "en", "de", "es", "fr" -> pref
    else -> {
        val tag = java.util.Locale.getDefault().language
        when {
            tag.startsWith("de") -> "de"
            tag.startsWith("es") -> "es"
            tag.startsWith("fr") -> "fr"
            else -> "en"
        }
    }
}

@Composable
fun ProvideLanguage(language: String, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalLanguage provides language) { content() }
}
