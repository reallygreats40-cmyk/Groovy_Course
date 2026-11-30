// S32_ParsingMessyDates.groovy
// Real files often mix date formats. Recognise the shape, then parse.
import java.time.LocalDate
import java.time.format.DateTimeFormatter

def iso  = DateTimeFormatter.ISO_LOCAL_DATE                       // 2026-11-02
def uk   = DateTimeFormatter.ofPattern('dd/MM/yyyy')              // 02/11/2026
def text = DateTimeFormatter.ofPattern('d MMM yyyy', Locale.UK)   // 2 Nov 2026

def raw = ['2026-11-02', '02/11/2026', '3 Nov 2026', '2026-13-05', '', 'soon']
for (r in raw) {
    def v = r.trim()
    LocalDate date = null
    if (v ==~ /\d{4}-(0[1-9]|1[0-2])-\d{2}/)      date = LocalDate.parse(v, iso)
    else if (v ==~ /\d{2}\/\d{2}\/\d{4}/)          date = LocalDate.parse(v, uk)
    else if (v ==~ /\d{1,2} [A-Z][a-z]{2} \d{4}/)  date = LocalDate.parse(v, text)
    println "'${r}'".padRight(14) + "-> ${date ?: 'not recognised'}"
}

// Ambiguity warning: 02/11/2026 is 2 November in the UK, February 11 in the US.
// Agree the format with whoever produces the file.
