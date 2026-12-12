@echo off
rem Green Tower Farms: create the GreenTowerFarms database and load the demo data.
rem Uses Windows authentication (-E): no login and no password. Safe to run again.
sqlcmd -E -S localhost -b -i "%~dp0db\schema.sql" -i "%~dp0db\seed.sql"
if errorlevel 1 (echo Database setup failed. & exit /b 1)
echo Database GreenTowerFarms is ready.
