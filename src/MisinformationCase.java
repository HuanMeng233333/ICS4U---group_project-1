/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350332828
 */
public class MisinformationCase extends EthicsCase{ 
    
    private String mediaType;
    
    
    /**
     * 
     * @param caseTitle
     * @param description
     * @param dataType 
     */
    public MisinformationCase(String caseTitle, String description, String dataType){
        super(caseTitle, description, "MisinformationCase");
        this.mediaType = mediaType;
    }
    
    
    /**
     * 
     * @return 
     */
    public String getMediaType(){
        return mediaType;
    }
    
    
    /**
     * 
     * @return 
     */
    public String toString(){
        return "Title: " + getCaseTitle() + "\n" 
            + "Description: " + getCaseDescription() + "\n" 
            + "Media type: " + mediaType + "\n"; 
    }
}