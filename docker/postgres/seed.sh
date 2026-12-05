#!/bin/bash

set -euo pipefail

export PGPASSWORD="${DB_PASSWORD}"

wait_for_table() {
    DB="$1"
    TABLE="$2"

    echo "Waiting for $DB.$TABLE..."

    until psql -h postgres -U postgres -d "$DB" \
        -tAc "SELECT to_regclass('public.$TABLE')" | grep -q "$TABLE"; do
        sleep 2
    done

    echo "$DB.$TABLE is ready."
}

seed_if_empty() {
    DB="$1"
    TABLE="$2"
    FILE="$3"

    COUNT=$(psql -h postgres -U postgres -d "$DB" \
        -tAc "SELECT COUNT(*) FROM public.$TABLE")

    if [ "$COUNT" -eq 0 ]; then
        echo "Importing $FILE..."

        psql -h postgres -U postgres -d "$DB" \
            -v ON_ERROR_STOP=1 -f "/seed/$FILE"
    else
        echo "Skipping $TABLE: existing records found."
    fi
}

wait_for_table bond_master_db bonds
wait_for_table cash_flow_db cash_flows
wait_for_table market_data_db market_snapshots
wait_for_table market_data_db market_quotes

seed_if_empty bond_master_db bonds seed-bond-master.sql
seed_if_empty cash_flow_db cash_flows seed-cash-flow.sql
seed_if_empty market_data_db market_snapshots seed-market-snapshots.sql
seed_if_empty market_data_db market_quotes seed-market-quotes.sql

echo "Sample database initialization completed."