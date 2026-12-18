/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350332828
 */
public class AlgorithmCase extends EthicsCase{
    
    private String biasType;
    
    public AlgorithmCase(String caseTitle, String description, String biasType){
        super(caseTitle, description,"AlgorithmCase");
        this.biasType = biasType;
    }
    
    public String getBiasType(){
        return biasType;
    }
    
    @Override
    public void ohhhh(){
        System.out.println("N1ceeeee");
    }
    
    public String toString(){
        return "Title: " + getCaseTitle() + "\n" 
            + "Description: " + getCaseDescription() + "\n" 
            + "Bias type: " + biasType + "\n"; 
    }
}

