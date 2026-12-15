package storage.storageitems;
import storage.storageitems.storageitem.HazardousMaterials;
import storage.storageitems.storageitem.ToolsAndEquipments; 

public class ItemFactory {

    public static Storageitems createStorageItem(StorageItemType itemType) {
        return switch (itemType) {
            case HazardousMaterials -> new HazardousMaterials(
                "mustard gas",
                "A12",
                "6",
                "Keep in a sealed container, away from heat and sunlight",
                "Handle with care, wear protective gear, do not come into contact with skin or eyes, and avoid inhalation"
            );
            case ToolsAndEquipments -> new ToolsAndEquipments(
            "Drill", 
            "Company property", 
            "yearly", 
            "Use with caution, follow safety guidelines, and wear protective gear", 
            "Tool Shed"
            );
        };

    }

}
