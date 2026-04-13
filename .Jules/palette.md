## 2024-04-13 - [Skip to Main Content Link]
**Learning:** Adding a "skip to main content" link that appears on focus is a fundamental accessibility enhancement, especially for screen reader and keyboard-only users who otherwise have to navigate through repetitive header links.
**Action:** Always ensure the main content wrapper has an `id` matching the skip link's `href`, and `tabindex="-1"` with `focus:outline-none` so it can programmatically receive focus without showing an unwanted focus ring.
