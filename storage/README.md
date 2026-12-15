# Storage

A small Java application for modeling different kinds of storage items. It currently demonstrates creating hazardous-material and tool/equipment items and printing their details.

The application uses Spring Boot to start, while the example items are created in `StorageApplication` and displayed in the console. It does not currently provide storage-management API endpoints or persist item data.

## Requirements

- Java 25

## Run the application

From this directory, run the Maven wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

The application starts a web server on port `8080` and prints the example item details to the console. If port `8080` is already in use, stop the other process or configure a different port with `server.port` in `src/main/resources/application.properties`.

## Build and test

Build the project:

```powershell
.\mvnw.cmd package
```

Run the tests:

```powershell
.\mvnw.cmd test
```

Use `./mvnw` instead of `.\mvnw.cmd` on macOS or Linux.

## Project structure

- `src/main/java/storage/StorageApplication.java` — application entry point and console demonstration.
- `src/main/java/storage/storageitems/Storageitems.java` — abstract base class for storage items.
- `src/main/java/storage/storageitems/StorageItemType.java` — supported item types.
- `src/main/java/storage/storageitems/ItemFactory.java` — creates an item for a given type.
- `src/main/java/storage/storageitems/storageitem/` — concrete item classes, including `HazardousMaterials` and `ToolsAndEquipments`.