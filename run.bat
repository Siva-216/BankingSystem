@echo off
javac -d out src/com/bank/model/*.java src/com/bank/service/*.java src/com/bank/*.java
if %ERRORLEVEL% equ 0 (
    echo Compilation successful. Starting application...
    java -cp out com.bank.Main
) else (
    echo Compilation failed.
)
pause
