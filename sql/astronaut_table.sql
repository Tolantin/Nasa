-- Table Astronaut (SQL Server)
-- A exécuter dans la même base que TPSecurity (par défaut : icecream)

IF OBJECT_ID('dbo.astronaut', 'U') IS NULL
BEGIN
    CREATE TABLE dbo.astronaut (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        firstname NVARCHAR(100) NOT NULL,
        lastname NVARCHAR(100) NOT NULL,
        birthday DATE NULL,
        missions NVARCHAR(500) NULL
    );
END
