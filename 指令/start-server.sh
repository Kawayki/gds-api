#!/bin/bash
nohup java -jar grid-api.jar --file.encoding=UTF-8 --spring.profiles.active=prod  >logs/grid-api.log 2>&1 &

