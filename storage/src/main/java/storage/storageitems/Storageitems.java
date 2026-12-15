package storage.storageitems;

public abstract class Storageitems {
    protected String name;
    protected String storageLocation;

    public Storageitems(String name, String storageLocation) {
        this.name = name;
        this.storageLocation = storageLocation;
    }

    public abstract String getItem();

    public String getName() {
        return name;
    }

    public String getStorageLocation() {
        return storageLocation;
    }
}
