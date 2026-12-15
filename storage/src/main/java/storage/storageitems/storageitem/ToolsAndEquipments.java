package storage.storageitems.storageitem;
import storage.storageitems.Storageitems;

public class ToolsAndEquipments extends Storageitems {
    private String owner;
    private String maintenanceSchedule;
    private String usageInstructions;

    public ToolsAndEquipments(String name, String owner, String maintenanceSchedule, 
        String usageInstructions, String storageLocation) {
        super(name, storageLocation);
        this.owner = owner;
        this.maintenanceSchedule = maintenanceSchedule;
        this.usageInstructions = usageInstructions;
    }

    @Override
    public String getItem() {

        return "\n"  
            + "----------------------------------------- \n"
            + "Tools and Equipments: " + name +"\n"
            + "Owner: " + owner + "\n"
            + "Maintenance Schedule: " + maintenanceSchedule + "\n"
            + "Usage Instructions: " + usageInstructions + "\n"
            + "Storage Location: " + storageLocation + "\n"
            + "-----------------------------------------";
    }
}
