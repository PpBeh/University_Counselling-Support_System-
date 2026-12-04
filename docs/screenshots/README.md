# Report screenshots

Captured from the `Pixel_9` emulator (1080 x 2424) against the live Supabase
demo. They are embedded in
`docs/report/AMCS2194 Mini Project Report - Test Cases.docx`.

The report has **49 test cases (TC001 - TC049)**, grouped by module and then by
user side (Student / Counsellor / Administrator). Combined cases are filed under
the side that owns the main action. A module keeps all three side headings; a
side with no case shows `— (covered by TCxxx)`.

Each case can carry one or more captioned evidence images. Examples:

| Case | Evidence |
| --- | --- |
| TC006 booking | concern → Smart Match → available times → confirmed (4) |
| TC026 reschedule/cancel | booking → time picker → rescheduled → cancelled (4) |
| TC027 counsellor CRUD | form → added → edit → updated → remove dialog → removed (6) |
| TC035 resource visibility | form → created → published → student sees → unpublished → student cannot see (6) |
| TC049 registration success | form → student home → profile (3) |

`TC041` (reschedule inside 12 hours) and `TC042` (decline a pending booking)
require prepared data that the demo did not have. Their evidence rows use a
clearly captioned reference screen from the same flow and the cases state that
the action was not executed.

## Demo data used

- Student: `michaelgoh0831@gmail.com` / `Demo@12345` (one upcoming appointment
  with Mr. Daniel Lim, so deactivation shows the one-appointment block).
- New student: `demo.student2026@university.edu.my` / `Demo@12345`
  (student ID `DEMO2026`, programme `Bachelor of Computer Science`, phone
  `012-3456789`), created by the registration-success case.
- Counsellor: `counsellor.daniel@university.edu.my` / `Demo@12345`.
- Administrator: `admin@university.edu.my` / `Demo@12345`.

`TC020` and `TC028` rely on the upcoming appointment created for the report.
`TC020` was captured after the "Welcome, Michael." snackbar disappeared.

## Rebuilding the report

`C:\Users\HP\AppData\Local\Temp\opencode\build_report_49.py` rebuilds the
document with `python-docx`. It reuses the report template, clones the test-case
prototype, inserts the module/side headings, fills the step and evidence tables,
scales every test-case table to the 9-inch landscape width and writes
`docs/report/AMCS2194 Mini Project Report - Test Cases.docx`.

The source template is
`C:\Users\HP\Downloads\AMCS2194 Mini Project Report (2).docx`.
