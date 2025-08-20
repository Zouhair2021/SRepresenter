@echo off
setlocal ENABLEDELAYEDEXPANSION

rem === CONFIG ===
set "FX=lib\javafx-sdk-24.0.2\lib"
set "MAIN=SRepresenter"

rem === Vérifs ===
if not exist "src" (
  echo [ERREUR] Dossier "src" introuvable. Place ce .bat a la racine (au-dessus de src\).
  exit /b 1
)
if not exist "%FX%" (
  echo [ERREUR] Dossier JavaFX introuvable: "%FX%"
  echo Place le SDK JavaFX sous lib\javafx-sdk-24.0.2\lib\ ou modifie la variable FX ci-dessus.
  exit /b 1
)

rem === Nettoyage/Prep ===
if exist out rd /s /q out
md out 1>nul 2>nul
if exist build rd /s /q build
md build 1>nul 2>nul
if exist sources.txt del /q sources.txt

rem === Collecte des sources ===
for /r "src" %%f in (*.java) do echo %%f>>sources.txt
if not exist sources.txt (
  echo [ERREUR] Aucun .java trouve sous src\
  exit /b 1
)

echo === Compilation ===
javac --module-path "%FX%" --add-modules javafx.controls,javafx.fxml ^
      -d out @sources.txt
if errorlevel 1 (
  echo [ERREUR] Echec compilation.
  exit /b 1
)

rem === Manifest ===
>build\manifest.txt echo Main-Class: %MAIN%
>>build\manifest.txt echo.

rem === Creation JAR ===
if exist MonApp.jar del /q MonApp.jar
jar cfm MonApp.jar build\manifest.txt -C out .
if errorlevel 1 (
  echo [ERREUR] Echec creation JAR.
  exit /b 1
)

echo.
echo JAR cree: MonApp.jar
echo.

echo === Lancement ===
java --module-path "%FX%" --add-modules javafx.controls,javafx.fxml -jar MonApp.jar

endlocal
