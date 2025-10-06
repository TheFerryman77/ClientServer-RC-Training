@echo off

start /B ncat -v -k -l 127.0.0.1 7002 --sh-exec "ncat 127.0.0.2 9000"
start /B ncat -v -k -l 127.0.0.1 7010 --sh-exec "ncat 127.0.0.10 9000"
start /B ncat -v -k -l 127.0.0.1 7020 --sh-exec "ncat 127.0.0.20 9000"
start /B ncat -v -k -l 127.0.0.1 7030 --sh-exec "ncat 127.0.0.30 9000"