# Report screenshots

Captured from the `Pixel_9` emulator (1080 x 2424) running the debug build on
2 December 2026. They are embedded in
`docs/report/AMCS2194 Mini Project Report - Test Cases.docx`; the PNGs are kept
here so they can be re-used or replaced.

| File | Screen | Used by |
| --- | --- | --- |
| `TC001_before_login.png` | Login screen | TC001, TC002, TC003, TC004 (Before) |
| `TC001_after_student_home.png` | Student home after sign-in | TC001 (After) |
| `TC002_after_invalid_email.png` | "Enter a valid email address." | TC002 (After) |
| `TC003_after_wrong_password.png` | "Email or password is incorrect." | TC003 (After) |
| `TC004_after_register_errors.png` | Register required-field errors | TC004 (After) |
| `Module2_student_sessions.png` | Sessions (Upcoming/Past/Cancelled) | TC007 (Before) |
| `Module2_booking_concern.png` | Booking step 1 (concern) | TC005 (Before) |
| `Module2_smart_match.png` | Smart Match + "Other counsellors" | TC005 (After) |
| `Module2_slot_step.png` | Available times | TC006 (Before) |
| `Module2_booking_success.png` | "Appointment confirmed" | TC006 (After) |
| `TC006_after_booking_cap.png` | Greyed booking + 2-session notice | TC007 (After) |
| `Module6_enquiries.png` | Student enquiries + code lookup | TC008/009/019 |
| `TC007_after_enquiry_errors.png` | Category/message validation errors | TC008 (After) |
| `Module5_resources.png` | Self-help library | TC011/TC013 |
| `TC012_after_record_errors.png` | Record validation errors | TC014 (After) |
| `Module1_profile.png` | Profile screen | TC017 (Before) |
| `TC015_after_password_errors.png` | Weak/mismatched password errors | TC017 (After) |

## Rebuilding the report

The report was generated from the supplied `.docx` with a Python script using
`python-docx`: it keeps TC001, replaces the two blank master-page templates with
TC002–TC019, fills every cell, splits the vertically merged step cells and
inserts the PNGs into the Screenshots Evidence tables. Keep the original
document if the test cases need to be regenerated.
