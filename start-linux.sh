#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")/backend"
exec java -cp 'runtime/classes:runtime/lib/*' com.ecofinds.EcoFinds
