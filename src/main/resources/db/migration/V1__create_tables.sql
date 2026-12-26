create table components (
  id text primary key,
  name text not null,
  description text not null,
  category text not null check (category in ('forms', 'navigation', 'feedback', 'data-display', 'overlays')),
  framework text not null check (framework in ('react', 'vue', 'svelte', 'angular')),
  status text not null check (status in ('stable', 'beta', 'deprecated')),
  updated_at date not null,
  display_order integer not null unique
);

create table assignees (
  id text primary key,
  name text not null,
  initials text not null
);

create table issues (
  id text primary key,
  number integer not null unique,
  title text not null,
  status text not null check (status in ('open', 'in_progress', 'closed')),
  priority text not null check (priority in ('high', 'medium', 'low')),
  label text not null check (label in ('bug', 'enhancement', 'ux', 'content', 'docs', 'performance')),
  assignee_id text references assignees (id),
  created_at date not null,
  updated_at date not null,
  display_order integer not null unique
);

create table deployments (
  id text primary key,
  branch text not null,
  commit_message text not null,
  environment text not null check (environment in ('production', 'preview', 'staging')),
  status text not null check (status in ('queued', 'building', 'ready', 'failed', 'canceled')),
  age_minutes integer not null check (age_minutes >= 0),
  display_order integer not null unique
);

create table packages (
  id text primary key,
  name text not null,
  description text not null,
  version text not null check (version ~ '^\d+(\.\d+)*$'),
  latest_version text check (latest_version ~ '^\d+(\.\d+)*$'),
  dependency_type text not null check (dependency_type in ('dependency', 'devDependency')),
  update_status text not null check (update_status in ('up-to-date', 'minor-update', 'outdated')),
  display_order integer not null unique
);
