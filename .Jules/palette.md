## 2024-04-21 - Standardize Form Submit Buttons

**Learning:** This app uses custom CSS classes like `.aqua-btn` for buttons (in `/layout/layout.css`), rather than inline styles or ad-hoc classes. Several form pages (Login, Register, Create Topic, New Post, Create Board, New Private Message) were missing this class on their `<input type="submit">` buttons, falling back to default browser styles which break visual consistency.
**Action:** Always ensure new `<input type="submit">` or `<button>` elements in Qute templates use the existing `.aqua-btn` class for visual consistency, as instructed by the repository's styling guidelines.
