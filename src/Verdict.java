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
    private static int count = 0;
    private static final String DEFAULT = "Empty";
    
    
    /**
     * 
     */
    public Verdict(){
        this.caseTitle = DEFAULT;
        this.studentVerdict = DEFAULT;
        this.reason = DEFAULT;
        this.count++;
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
        this.count++;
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
    
    public static int getCount(){
        return count;
    }
    
    public String toString(){
        return "CaseTitle: " + caseTitle + "\n" 
            + "Student Verdict: " + studentVerdict + "\n" 
            + "Reason: " + reason + "\n"; 
    }
}
