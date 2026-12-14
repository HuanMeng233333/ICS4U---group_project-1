/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350332828
 */
public class IntellectualPropertyCase extends EthicsCase{ 
    
    private String ipType;
    
    public IntellectualPropertyCase(String caseTitle, String description, String dataType){
        super(caseTitle, description, "IntellectualPropertyCase");
        this.ipType = ipType;
    }
    
    public String getIpType(){
        return ipType;
    }
    
    public String toString(){
        return "Title: " + getCaseTitle() + "\n" 
            + "Description: " + getCaseDescription() + "\n" 
            + "IP type: " + ipType + "\n"; 
    }
}