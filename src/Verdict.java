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
    
    public Verdict(){
        this.caseTitle = "Empty";
        this.studentVerdict = "Empty";
        this.reason = "Empty";
    }
    
    public Verdict(String caseTitle,String studentVerdict, String reason){
        this.caseTitle = caseTitle;
        this.studentVerdict = studentVerdict;
        this.reason = reason;
    }
    
    public void setCaseTitle(String caseTitle){
        this.caseTitle = caseTitle;
    }
    
    public String getCaseTitle(){
        return caseTitle;
    }
    
    public void setReason(String reason){
        this.reason = reason;
    }
    
    public String getReason(){
        return reason;
    }
    
    public void setStudentVerdict(String studentVerdict){
        this.studentVerdict = studentVerdict;
    }
    
    public String getStudentVerdict(){
        return studentVerdict;
    }
    
    public String toString(){
        return "CaseTitle: " + caseTitle + "\n" 
            + "Student Verdict: " + studentVerdict + "\n" 
            + "Reason: " + reason + "\n"; 
    }
}
