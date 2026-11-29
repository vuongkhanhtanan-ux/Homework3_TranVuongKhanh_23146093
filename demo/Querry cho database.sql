CREATE DATABASE demo_auth;
GO

ALTER LOGIN sa WITH PASSWORD = N'Admin@123';
GO
ALTER LOGIN sa ENABLE;
GO



USE demo_auth;
GO
SELECT 
    name AS LogicalName,
    physical_name AS PhysicalFilePath,
    type_desc AS FileType
FROM sys.database_files;