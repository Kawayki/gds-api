#!/bin/bash
nohup java -jar eaflow-api.jar --file.encoding=UTF-8 --spring.profiles.active=dev2  >logs/eaflow_api.log 2>&1 &

