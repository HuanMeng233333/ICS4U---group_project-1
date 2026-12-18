/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 350332828
 */
public class Verdict{
    
    private String caseTitle;
    private String studentVerdict;
    private String reason;
    
    
    /**
     * 
     */
    public Verdict(){
        this.caseTitle = "Empty";
        this.studentVerdict = "Empty";
        this.reason = "Empty";
    }
    
    
    /**
     * 
     * @param caseTitle
     * @param studentVerdict
     * @param reason 
     */
    public Verdict(String caseTitle,String studentVerdict, String reason){
        this.caseTitle = caseTitle;
        this.studentVerdict = studentVerdict;
        this.reason = reason;
    }
    
    
    /**
     * 
     * @param caseTitle 
     */
    public void setCaseTitle(String caseTitle){
        this.caseTitle = caseTitle;
    }
    
    
    
   /**
    * 
    * @return 
    */
    public String getCaseTitle(){
        return caseTitle;
    }
    
    
    /**
     * 
     * @param reason 
     */
    public void setReason(String reason){
        this.reason = reason;
    }
    
    
    /**
     * 
     * @return 
     */
    public String getReason(){
        return reason;
    }
    
    
    /**
     * 
     * @param studentVerdict 
     */
    public void setStudentVerdict(String studentVerdict){
        this.studentVerdict = studentVerdict;
    }
    
    
    /**
     * 
     * @return 
     */
    public String getStudentVerdict(){
        return studentVerdict;
    }
    
    
    /**
     * 
     * @return 
     */
    public String toString(){
        return "CaseTitle: " + caseTitle + "\n" 
            + "Student Verdict: " + studentVerdict + "\n" 
            + "Reason: " + reason + "\n"; 
    }
}
