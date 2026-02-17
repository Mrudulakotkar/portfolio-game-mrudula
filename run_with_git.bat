@echo off
REM Call the upgrade plan generation with Git in PATH
setlocal enabledelayedexpansion
set "GIT_PATH=C:\Program Files\Git\cmd"
set "PATH=!GIT_PATH!;!PATH!"
%*
