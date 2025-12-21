package model;


public class Appointment {
    private String patientEmail,doctor,date,status;

    public String getPatientEmail(){return patientEmail;}
    public void setPatientEmail(String e){patientEmail=e;}

    public String getDoctor(){return doctor;}
    public void setDoctor(String d){doctor=d;}

    public String getDate(){return date;}
    public void setDate(String d){date=d;}

    public String getStatus(){return status;}
    public void setStatus(String s){status=s;}
}
