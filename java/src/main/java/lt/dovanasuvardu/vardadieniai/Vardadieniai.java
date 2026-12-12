package lt.dovanasuvardu.vardadieniai;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.time.LocalDate;
import java.time.MonthDay;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Lithuanian name day calendar (vardadieniai): the names celebrated on each of
 * the 366 days of the year, the days of a given name and the names celebrated
 * today in Lithuania.
 *
 * <p>The calendar with all twelve months, today's names and greetings is published at
 * <a href="https://dovanasuvardu.lt/vardadieniai/">dovanasuvardu.lt/vardadieniai</a>;
 * the names of the day at
 * <a href="https://dovanasuvardu.lt/vardadieniai-siandien/">dovanasuvardu.lt/vardadieniai-siandien</a>.
 * The same data as CSV and JSON (CC BY-SA 4.0):
 * <a href="https://dovanasuvardu.lt/duomenys/vardadieniai.csv">vardadieniai.csv</a>,
 * <a href="https://dovanasuvardu.lt/duomenys/vardadieniai.json">vardadieniai.json</a>.
 *
 * <pre>{@code
 * Vardadieniai.namesOn(11, 9);      // [..., Teodoras, ...]
 * Vardadieniai.daysFor("azuolas");  // case and diacritics are ignored
 * Vardadieniai.formatDate(11, 9);   // "lapkričio 9 d."
 * Vardadieniai.today();             // names celebrated today in Lithuania
 * }</pre>
 */
public final class Vardadieniai {

    /** The online Lithuanian name day calendar. */
    public static final String HOMEPAGE = "https://dovanasuvardu.lt/vardadieniai/";

    /** Lithuanian month names in the genitive case ({@code sausio} … {@code gruodžio}). */
    public static final List<String> MONTHS_LT = List.of("sausio", "vasario", "kovo", "balandžio",
            "gegužės", "birželio", "liepos", "rugpjūčio", "rugsėjo", "spalio", "lapkričio", "gruodžio");

    private static final ZoneId VILNIUS = ZoneId.of("Europe/Vilnius");
    private static final Map<MonthDay, List<String>> BY_DAY = new LinkedHashMap<>();
    private static final Map<String, List<MonthDay>> BY_NAME = new HashMap<>();

    static {
        try (InputStream in = Vardadieniai.class.getResourceAsStream("vardadieniai.csv")) {
            if (in == null) {
                throw new IllegalStateException("vardadieniai.csv is missing");
            }
            BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            reader.readLine(); // header: data,vardai
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                int comma = line.indexOf(',');
                String key = line.substring(0, comma);
                MonthDay day = MonthDay.of(Integer.parseInt(key.substring(0, 2)), Integer.parseInt(key.substring(3, 5)));
                List<String> names = new ArrayList<>();
                for (String name : line.substring(comma + 1).replace("\"", "").split(";")) {
                    String n = name.trim();
                    if (!n.isEmpty()) {
                        names.add(n);
                        BY_NAME.computeIfAbsent(fold(n), k -> new ArrayList<>()).add(day);
                    }
                }
                BY_DAY.put(day, Collections.unmodifiableList(names));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private Vardadieniai() {
    }

    /**
     * Lowercases the text and removes diacritics ({@code "Ąžuolas"} becomes {@code "azuolas"}).
     *
     * @param text a name
     * @return the folded name
     */
    public static String fold(String text) {
        String lower = text.trim().toLowerCase(Locale.ROOT).replace('ł', 'l');
        return Normalizer.normalize(lower, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
    }

    /**
     * Names celebrated on the given day.
     *
     * @param month month 1–12
     * @param day day of the month 1–31
     * @return the names, or an empty list for a date that is not in the calendar
     */
    public static List<String> namesOn(int month, int day) {
        if (month < 1 || month > 12 || day < 1 || day > 31) {
            return List.of();
        }
        try {
            return namesOn(MonthDay.of(month, day));
        } catch (java.time.DateTimeException e) {
            return List.of();
        }
    }

    /**
     * Names celebrated on the given day.
     *
     * @param day the day
     * @return the names, or an empty list
     */
    public static List<String> namesOn(MonthDay day) {
        return BY_DAY.getOrDefault(day, List.of());
    }

    /**
     * Days on which the name is celebrated. Case and diacritics are ignored,
     * so {@code "azuolas"} finds Ąžuolas.
     *
     * @param name a first name
     * @return the days in calendar order, or an empty list
     */
    public static List<MonthDay> daysFor(String name) {
        return Collections.unmodifiableList(BY_NAME.getOrDefault(fold(name), List.of()));
    }

    /**
     * All days of a month with their names, in calendar order.
     *
     * @param month month 1–12
     * @return day of the month mapped to the names
     */
    public static Map<Integer, List<String>> month(int month) {
        Map<Integer, List<String>> out = new LinkedHashMap<>();
        BY_DAY.forEach((d, names) -> {
            if (d.getMonthValue() == month) {
                out.put(d.getDayOfMonth(), names);
            }
        });
        return out;
    }

    /**
     * All 366 days of the calendar (February 29 included) with their names.
     *
     * @return the calendar in order
     */
    public static Map<MonthDay, List<String>> calendar() {
        return Collections.unmodifiableMap(BY_DAY);
    }

    /**
     * Names celebrated today in Lithuania (Europe/Vilnius time).
     *
     * @return today's names
     */
    public static List<String> today() {
        return namesOn(MonthDay.from(LocalDate.now(VILNIUS)));
    }

    /**
     * Names celebrated tomorrow in Lithuania (Europe/Vilnius time).
     *
     * @return tomorrow's names
     */
    public static List<String> tomorrow() {
        return namesOn(MonthDay.from(LocalDate.now(VILNIUS).plusDays(1)));
    }

    /**
     * Lithuanian date label, e.g. {@code formatDate(11, 9)} is {@code "lapkričio 9 d."}.
     *
     * @param month month 1–12
     * @param day day of the month
     * @return the label
     */
    public static String formatDate(int month, int day) {
        if (month < 1 || month > 12) {
            return month + "-" + day;
        }
        return MONTHS_LT.get(month - 1) + " " + day + " d.";
    }

    /**
     * Command line: no arguments prints today's names, {@code MM-DD} prints the names
     * of that day and a name prints its days.
     *
     * @param args optional date or name
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println(String.join(", ", today()));
            return;
        }
        String arg = String.join(" ", args);
        if (arg.matches("\\d{1,2}-\\d{1,2}")) {
            String[] p = arg.split("-");
            System.out.println(String.join(", ", namesOn(Integer.parseInt(p[0]), Integer.parseInt(p[1]))));
            return;
        }
        List<String> labels = new ArrayList<>();
        for (MonthDay d : daysFor(arg)) {
            labels.add(formatDate(d.getMonthValue(), d.getDayOfMonth()));
        }
        System.out.println(labels.isEmpty() ? "-" : String.join(", ", labels));
    }
}
