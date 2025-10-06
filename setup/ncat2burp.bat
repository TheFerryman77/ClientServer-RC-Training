@echo off

start /B ncat -v -k -l 127.0.0.11 9000 --sh-exec "ncat 127.0.0.1 9010"
start /B ncat -v -k -l 127.0.0.21 9000 --sh-exec "ncat 127.0.0.1 9020"
start /B ncat -v -k -l 127.0.0.31 9000 --sh-exec "ncat 127.0.0.1 9030"