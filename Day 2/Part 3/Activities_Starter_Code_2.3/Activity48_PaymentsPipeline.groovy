// Activity48_PaymentsPipeline.groovy
// Activity 48: A robust payments pipeline: reusable methods, custom exceptions
// per record, an error budget, finally for reporting, and clear exit codes.
// Arguments (optional): [paymentsFile] [ratesFile] [outputFolder] [maxErrorRate]
import java.math.RoundingMode
import java.time.LocalDate
import java.time.format.DateTimeParseException

// Step 1: Two exception classes:
//   RecordException(String id, String message, Throwable cause = null) with a recordId field
//   PipelineException(String message, int exitCode) with an exitCode field
// TODO


// Step 2: Reusable methods:
//   File requireFile(String path)          -> throws PipelineException(..., 1) if missing
//   Map loadRates(File file)
//   Map parsePayment(String[] f, Map rates) -> throws RecordException for a bad amount,
//       non-positive amount, invalid date, unknown currency or missing reference
//   void writeCsv(File file, List<String> header, List<List> rows)  (use withWriter)
// TODO


// Step 3: The run: try every record; collect RecordExceptions as [id, message]
def outDir = new File(args.length > 2 ? args[2] : 'output')
def maxErrorRate = args.length > 3 ? args[3].toBigDecimal() : 0.50
def good = [], bad = [], total = 0
int exitCode = 0
// TODO: try {
//   load rates and rows (requireFile), set total, parse each row
//   Step 4: if bad.size() / total > maxErrorRate -> throw PipelineException(..., 3);
//           otherwise write payments_gbp.csv and payments_rejected.csv and print totals per payer
// } catch (PipelineException e) { print on System.err; exitCode = e.exitCode }
//   Step 5: finally { print each reject on System.err and a one-line summary }

// TODO: if (exitCode) System.exit(exitCode)

