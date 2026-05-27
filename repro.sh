#!/usr/bin/env bash
set -euo pipefail

git checkout main
./mill --no-server clean consumer
./mill --no-server consumer.compile

git checkout feature-add-sealed-cases
./mill --no-server consumer.compile
./mill --no-server clean consumer
./mill --no-server consumer.compile
