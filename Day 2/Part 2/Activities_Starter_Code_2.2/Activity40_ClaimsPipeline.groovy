// Activity40_ClaimsPipeline.groovy
// Activity 40: Expense claims pipeline: check the rules, validate, de-duplicate,
// cap at configured limits, route for approval, and write the results.
// Arguments (optional): [claimsFile] [limitsFile] [outputFolder]
import java.time.DayOfWeek
import java.time.LocalDate

// Step 1: Configuration and loading, with clear exit codes
// TODO: claimsFile, limitsFile, outDir from args with defaults; exit 1 if a file is missing
// TODO: load the limits map (as in Activity 39) and the claims (fields trimmed)


// Step 2: The routing rule, checked against known examples before any data is processed
// TODO: def approverFor = { c, BigDecimal amt -> switch (true) { case <condition>: return '...' ... } }
// TODO: a list of [claim map, amount, expected approver] examples; if any fails, exit 2


// Step 3: Validate each claim; de-duplicate; decide the status and payable amount
def seen = [] as Set
def results = []
// TODO: problems: ERROR amount missing / unknown category / duplicate / receipt missing,
//       WARN capped at limit / weekend
// TODO: status REJECT / REVIEW / APPROVE; payable (0.00 when rejected, else capped);
//       approver ('' when rejected); results << c + [status:, payable:, approver:, problems:]


// Step 4: Write one CSV per status: claims_approve.csv, claims_review.csv, claims_reject.csv
// TODO


// Step 5: Summary: count per status, claims and payable per approver,
//         rejects on System.err, and the total payable
// TODO

