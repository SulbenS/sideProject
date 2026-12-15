package storage.storageitems.storageitem;
import storage.storageitems.Storageitems;

public class HazardousMaterials extends Storageitems {
    private String hazardLevel;
    private String storageRequirements;
    private String handlingInstructions;

    public HazardousMaterials(String name, String storageLocation, String hazardLevel, 
        String storageRequirements, String handlingInstructions) {
        super(name, storageLocation);
        this.hazardLevel = hazardLevel; // Default hazard level
        this.storageRequirements = storageRequirements; // Default storage requirements
        this.handlingInstructions = handlingInstructions; // Default handling instructions
    }

    @Override
    public String getItem() {


        return "\n"  
            + "----------------------------------------- \n"
            + "Hazardous Materials: " + name +"\n"
            + "Storage Location: " + storageLocation + "\n"
            + "Hazard Level: " + hazardLevel + "\n"
            + "Storage Requirements: " + storageRequirements + "\n"
            + "Handling Instructions: " + handlingInstructions + "\n"
            + "-----------------------------------------";
    }

}
