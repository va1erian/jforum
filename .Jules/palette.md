## 2024-05-18 - Missing class on submit buttons
**Learning:** Submit buttons in forms currently use raw HTML `<input type="submit">` without applying the standard UI button class. This makes them look visually distinct from normal interaction buttons and can feel inconsistent or broken in the UI. They should use the existing `.aqua-btn` class to be styled consistently.
**Action:** Add `class="aqua-btn"` to all submit inputs to improve visual consistency and UX.
