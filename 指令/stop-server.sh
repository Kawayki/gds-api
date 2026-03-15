#!/bin/bash
PIDS=`ps -ef|grep grid-api|grep -v grep|awk '{print $2}'`
if [ "$PIDS" ]; then
  echo $PIDS Stoping
  kill -15 $PIDS
fi
