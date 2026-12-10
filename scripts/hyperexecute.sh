#!/usr/bin/env bash
# Downloads the HyperExecute CLI (once) and runs hyperexecute.yaml.
# Needs LT_USERNAME and LT_ACCESS_KEY in the environment. Windows: see RUNBOOK.md.
set -euo pipefail

: "${LT_USERNAME:?Set LT_USERNAME}"
: "${LT_ACCESS_KEY:?Set LT_ACCESS_KEY}"

if [ ! -x ./hyperexecute ]; then
  case "$(uname -s)" in
    Darwin) os=darwin ;;
    *)      os=linux ;;
  esac
  curl -fsSL -o hyperexecute "https://downloads.lambdatest.com/hyperexecute/${os}/hyperexecute"
  chmod u+x ./hyperexecute
fi

./hyperexecute --user "$LT_USERNAME" --key "$LT_ACCESS_KEY" \
  --config hyperexecute.yaml --download-artifacts
