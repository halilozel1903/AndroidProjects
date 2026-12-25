#!/usr/bin/env bash
source "$(dirname "$0")/lib.sh"

launch
shot linear "2 parts"
tap "RelativeLayout"
shot relative "Bottom end"
