/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350332828
 */
public class IntellectualPropertyCase extends EthicsCase{ 
    
    
    /**
     * @param ipType
     */
    private String ipType;
    
    
    /**
     * 
     * @param caseTitle
     * @param description
     * @param dataType 
     */
    public IntellectualPropertyCase(String caseTitle, String description, String dataType){
        super(caseTitle, description, "IntellectualPropertyCase");
        this.ipType = ipType;
    }
    
    
    /**
     * 
     * @return 
     */
    public String getIpType(){
        return ipType;
    }
    
    
    /**
     * 
     * @return 
     */
    public String toString(){
        return "Title: " + getCaseTitle() + "\n" 
            + "Description: " + getCaseDescription() + "\n" 
            + "IP type: " + ipType + "\n"; 
    }
}