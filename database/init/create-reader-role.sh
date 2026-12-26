#!/bin/sh
set -eu

psql --set ON_ERROR_STOP=1 --set reader_password="$READER_PASSWORD" \
  --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<'SQL'
create role list_page_reader login password :'reader_password';
alter role list_page_reader set default_transaction_read_only = on;
SQL
