# Report screenshots

Captured from the `Pixel_9` emulator (1080 x 2424) running the debug build on
2 December 2026. They are embedded in
`docs/report/AMCS2194 Mini Project Report - Test Cases.docx`; the PNGs are kept
here so they can be re-used or replaced.

Each test case can carry **one or more evidence images**. The booking case, for
example, has four: concern → Smart Match → available times → confirmed.

| File | Screen |
| --- | --- |
| `TC001_before_login.png` | Login screen |
| `TC001_after_student_home.png` | Student home after sign-in |
| `TC002_after_invalid_email.png` | "Enter a valid email address." |
| `TC003_after_wrong_password.png` | "Email or password is incorrect." |
| `TC004_after_register_errors.png` | Register required-field errors |
| `Module2_booking_concern.png` | Booking step 1 (concern) |
| `Module2_smart_match.png` | Smart Match + "Other counsellors" |
| `Module2_slot_step.png` | Available times |
| `Module2_booking_success.png` | "Appointment confirmed" |
| `Module2_student_sessions.png` | Sessions (Upcoming/Past/Cancelled) |
| `TC006_after_booking_cap.png` | Greyed booking + 2-session notice |
| `Module6_enquiries.png` | Student enquiries + code lookup |
| `TC007_after_enquiry_errors.png` | Category/message validation |
| `TC009_anon_code_dialog.png` | Anonymous enquiry reference code |
| `TC009_lookup_by_code.png` | Reply lookup by code |
| `Module5_resources.png` | Self-help library |
| `TC012_resource_invalid_url.png` | Invalid URL validation |
| `TC012_after_record_errors.png` | Record validation errors |
| `TC015_record_created.png` | Record created / Active records |
| `TC015_record_archived.png` | Record moved to Archived |
| `Module1_profile.png` | Profile screen |
| `TC015_after_password_errors.png` | Weak/mismatched password errors |
| `TC010_selfcheck_result.png` | Wellbeing check-in result |
| `TC018_feedback.png` | Session feedback screen |
| `TC019_counsellor_inbox.png` | Counsellor enquiry inbox |

`TC016` (availability overlap) has no dedicated screenshot: the scripted attempt
did not reach the inline overlap error. The case is still documented with its
steps and expected result.

## Rebuilding the report

The report was generated from the supplied `.docx` with a Python script using
`python-docx`: it keeps TC001, replaces the two blank master-page templates with
TC002–TC019, fills every cell, splits the vertically merged step cells, and
builds multi-image evidence tables. Keep the original document if the test cases
need to be regenerated.
