# Missing Features for AquaBoard Design implementation

Based on comparing the codebase and the design mockups/reference HTML, the following features are missing from the current implementation to fully match the design:

1. **Category Grouping**: The design groups boards (forums) into categories like "GENERAL DISCUSSION" and "TECHNICAL SUPPORT". The database currently only has a flat `Board` list without a `Category` entity or mapping.
2. **Read/Unread Tracking**: The design shows different icons based on whether a forum has unread posts. The system currently does not track which user has read which messages/topics/boards.
3. **Forum/Board Statistics**: The design displays total "Threads" and "Posts" for each board. Currently, `Board` has a list of topics, and `Topic` has a list of replies, but efficiently fetching the total post count across an entire board requires explicit JPQL aggregates or denormalized counters.
4. **Who's Online**: The footer shows active members and online user counts. The current app does not track active sessions or display online users.
5. **Global Statistics**: The design shows total threads, posts, members, and the newest member ("Welcome to our newest member..."). There are no global counters or easy way to fetch this from the current entities without full table scans or adding specific DAO methods.
6. **Last Post Details on Board List**: The design displays the title, author, and timestamp of the *last post* made in a board on the forum index. The current `Board` entity just maps to `Topic`s, requiring complex queries to find the absolute latest post across all topics in that board.
7. **Profile, Search, Member List**: The design's top navigation bar includes links for "Search", "Member List", and "Profile". While UserProfile exists, Search and Member List are not implemented.
8. **Mark All Forums Read**: Present in the footer, this requires the read tracking system mentioned in #2.
9. **Avatars/Icons**: There is no avatar support for users, nor explicit icon images (though the CSS sprite is in the mockup, the backend doesn't support assigning different images dynamically yet).
