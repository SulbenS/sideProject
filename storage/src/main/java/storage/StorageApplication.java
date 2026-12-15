package storage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import storage.storageitems.ItemFactory;
import storage.storageitems.StorageItemType;
import storage.storageitems.Storageitems;

@SpringBootApplication
public class StorageApplication {

	public static void main(String[] args) {
		SpringApplication.run(StorageApplication.class, args);

		Storageitems hazardousItem = ItemFactory.createStorageItem(StorageItemType.HazardousMaterials);
		Storageitems toolsItem = ItemFactory.createStorageItem(StorageItemType.ToolsAndEquipments);

		System.out.println(hazardousItem.getItem());
		System.out.println(toolsItem.getItem());
	}

}
