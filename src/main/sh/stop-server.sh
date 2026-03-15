#!/bin/bash
#判断进程是否存在
PIDS=`ps -ef|grep eaflow-api|grep -v grep|awk '{print $2}'`
if [ "$PIDS" ]; then
  echo $PIDS Stoping
  kill -15 $PIDS
fi
