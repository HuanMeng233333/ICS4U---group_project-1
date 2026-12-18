/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350332828
 */
public class PrivacyCase extends EthicsCase{ 
    
    private String dataType;
    
    
    /**
     * 
     * @param caseTitle
     * @param description
     * @param dataType 
     */
    public PrivacyCase(String caseTitle, String description, String dataType){
        super(caseTitle, description, "PrivacyCase");
        this.dataType = dataType;
    }
    
    
    /**
     * 
     * @return 
     */
    public String getDataType(){
        return dataType;
    }
    
    @Override
    public void ohhhh(){
        System.out.println("Let's gooo");
    }
    
    public String toString(){
        return "Title: " + getCaseTitle() + "\n" 
            + "Description: " + getCaseDescription() + "\n" 
            + "Data type: " + dataType + "\n"; 
    }
}