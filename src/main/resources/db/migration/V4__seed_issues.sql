insert into assignees (id, name, initials)
values
  ('nora-vance', 'Nora Vance', 'NV'),
  ('idris-cole', 'Idris Cole', 'IC'),
  ('priya-shah', 'Priya Shah', 'PS'),
  ('owen-baxter', 'Owen Baxter', 'OB');

insert into issues (id, number, title, status, priority, label, assignee_id, created_at, updated_at, display_order)
values
  ('issue-201', 201, 'Pagination controls jump to page 1 after a filter change', 'open', 'high', 'bug', 'nora-vance', '2026-08-29', '2026-08-31', 1),
  ('issue-200', 200, 'Add a keyboard shortcut to focus the search field', 'in_progress', 'medium', 'enhancement', 'idris-cole', '2026-08-27', '2026-08-30', 2),
  ('issue-199', 199, 'Sort menu keeps the previous label after selecting a new option', 'open', 'high', 'bug', 'priya-shah', '2026-08-25', '2026-08-30', 3),
  ('issue-198', 198, 'Bulk close should ask for confirmation before applying', 'open', 'medium', 'ux', 'nora-vance', '2026-08-24', '2026-08-29', 4),
  ('issue-197', 197, 'Empty state copy reads the same across every example page', 'closed', 'low', 'content', null, '2026-08-20', '2026-08-28', 5),
  ('issue-196', 196, 'Assignee filter has no option for unassigned issues', 'in_progress', 'medium', 'enhancement', 'owen-baxter', '2026-08-19', '2026-08-27', 6),
  ('issue-195', 195, 'Selected count is off by one right after select-all', 'closed', 'high', 'bug', 'priya-shah', '2026-08-18', '2026-08-26', 7),
  ('issue-194', 194, 'Row hover state is invisible in dark mode', 'open', 'low', 'bug', null, '2026-08-17', '2026-08-25', 8),
  ('issue-193', 193, 'Document the query-state flow for a new list page', 'in_progress', 'low', 'docs', 'idris-cole', '2026-08-15', '2026-08-24', 9),
  ('issue-192', 192, 'Large result sets cause a noticeable scroll jank', 'open', 'medium', 'performance', 'owen-baxter', '2026-08-14', '2026-08-23', 10),
  ('issue-191', 191, 'Filter chips wrap awkwardly at the tablet breakpoint', 'closed', 'low', 'ux', 'nora-vance', '2026-08-13', '2026-08-22', 11),
  ('issue-190', 190, 'Add optimistic feedback while a bulk action is pending', 'in_progress', 'medium', 'enhancement', 'priya-shah', '2026-08-12', '2026-08-21', 12),
  ('issue-189', 189, 'Retry button on the error state does not clear the old message', 'open', 'high', 'bug', 'idris-cole', '2026-08-11', '2026-08-20', 13),
  ('issue-188', 188, 'Explain the difference between search and filters in the docs', 'closed', 'low', 'docs', null, '2026-08-10', '2026-08-19', 14),
  ('issue-187', 187, 'Priority label is unreadable against the warning background', 'open', 'medium', 'bug', 'owen-baxter', '2026-08-09', '2026-08-18', 15),
  ('issue-186', 186, 'Selection banner should announce updates for screen readers', 'in_progress', 'high', 'ux', 'nora-vance', '2026-08-08', '2026-08-17', 16),
  ('issue-185', 185, 'Long issue titles overflow the label column on narrow screens', 'closed', 'low', 'bug', 'priya-shah', '2026-08-07', '2026-08-16', 17),
  ('issue-184', 184, 'Support clearing a single filter without resetting the others', 'open', 'medium', 'enhancement', 'idris-cole', '2026-08-06', '2026-08-15', 18),
  ('issue-183', 183, 'Table header checkbox does not reach indeterminate state', 'closed', 'high', 'bug', 'owen-baxter', '2026-08-05', '2026-08-14', 19),
  ('issue-182', 182, 'Add a compact card layout for narrower viewports', 'in_progress', 'low', 'enhancement', null, '2026-08-04', '2026-08-13', 20),
  ('issue-181', 181, 'Loading skeleton column widths drift from the loaded table', 'open', 'low', 'bug', 'nora-vance', '2026-08-03', '2026-08-12', 21),
  ('issue-180', 180, 'Consider a performance budget for the results view', 'closed', 'medium', 'performance', 'priya-shah', '2026-08-02', '2026-08-11', 22),
  ('issue-179', 179, 'Updated-time labels do not refresh without a page reload', 'open', 'low', 'bug', 'idris-cole', '2026-08-01', '2026-08-10', 23),
  ('issue-178', 178, 'Rename the Label filter to something less ambiguous', 'closed', 'low', 'content', null, '2026-07-30', '2026-08-09', 24),
  ('issue-177', 177, 'Focus outline is clipped on the first row after scrolling', 'open', 'high', 'bug', 'owen-baxter', '2026-07-29', '2026-08-08', 25),
  ('issue-176', 176, 'Add a Templates link from the empty results state', 'in_progress', 'low', 'ux', 'nora-vance', '2026-07-28', '2026-08-07', 26);
