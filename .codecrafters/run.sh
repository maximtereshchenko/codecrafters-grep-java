#!/usr/bin/env bash

set -Eeuo pipefail

java -jar ./target/codecrafters-grep.jar "$@"
