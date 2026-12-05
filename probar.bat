@echo off
if not exist out mkdir out
javac -encoding UTF-8 -d out srclmacen\*.java testlmacen\*.java || exit /b 1
java -Dstdout.encoding=UTF-8 -cp out almacen.PruebasAlmacen
