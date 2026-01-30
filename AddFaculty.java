package university.management.system;
import com.toedter.calendar.JCalendar;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddFaculty extends JFrame implements ActionListener {
    JTextField textName,textfName,textAddress,textPhone,textMail,textM10,textM12,textAdhar,textQualif;
    JLabel empText;
    JDateChooser cdob;
    JComboBox coursebox,deptbox;
    JButton submit,cancel;
    Random rand=new Random();
    long f4=Math.abs((rand.nextLong()%9000L)+1000L);

    AddFaculty(){

        getContentPane().setBackground(new Color(166,164,252));


        JLabel heading=new JLabel("New Faculty Details");
        heading.setBounds(310,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,30));
        add(heading);

        JLabel name =new JLabel("Name");
        name.setBounds(50,150,100,30);
        name.setFont(new Font("serif",Font.BOLD,20));
        add(name);

        textName=new JTextField();
        textName.setBounds(180,150,200,30);
        add(textName);

        JLabel fname =new JLabel("Father Name");
        fname.setBounds(400,150,200,30);
        fname.setFont(new Font("serif",Font.BOLD,20));
        add(fname);

        textfName=new JTextField();
        textfName.setBounds(580,150,200,30);
        add(textfName);

        JLabel empid =new JLabel("Employee ID");
        empid.setBounds(50,200,200,30);
        empid.setFont(new Font("serif",Font.BOLD,20));
        add(empid);

        empText=new JLabel("1409"+f4);
        empText.setBounds(200,200,200,30);
        empText.setFont(new Font("serif",Font.BOLD,20));
        add(empText);

        JLabel dob =new JLabel("Date Of Birth");
        dob.setBounds(400,200,200,30);
        dob.setFont(new Font("serif",Font.BOLD,20));
        add(dob);
        cdob= new JDateChooser();
        cdob.setBounds(580,200,150,30);
        add(cdob);

        JLabel address =new JLabel("Address");
        address.setBounds(50,250,200,30);
        address.setFont(new Font("serif",Font.BOLD,20));
        add(address);

        textAddress=new JTextField();
        textAddress.setBounds(180,250,200,30);
        add(textAddress);

        JLabel phone =new JLabel("Phone No");
        phone.setBounds(400,250,200,30);
        phone.setFont(new Font("serif",Font.BOLD,20));
        add(phone);

        textPhone=new JTextField();
        textPhone.setBounds(580,250,200,30);
        add(textPhone);

        JLabel email=new JLabel("E Mail");
        email.setBounds(50,300,200,30);
        email.setFont(new Font("serif",Font.BOLD,20));
        add(email);

        textMail=new JTextField();
        textMail.setBounds(180,300,200,30);
        add(textMail);

        JLabel m10=new JLabel("Class X(%)");
        m10.setBounds(380,300,200,30);
        m10.setFont(new Font("serif",Font.BOLD,20));
        add(m10);

        textM10=new JTextField();
        textM10.setBounds(580,300,200,30);
        add(textM10);

        JLabel m12=new JLabel("Class XII(%)");
        m12.setBounds(50,350,200,30);
        m12.setFont(new Font("serif",Font.BOLD,20));
        add(m12);

        textM12=new JTextField();
        textM12.setBounds(180,350,200,30);
        add(textM12);

        JLabel adhar=new JLabel("Adhar Number)");
        adhar.setBounds(400,350,200,30);
        adhar.setFont(new Font("serif",Font.BOLD,20));
        add(adhar);

        textAdhar=new JTextField();
        textAdhar.setBounds(580,350,200,30);
        add(textAdhar);

        JLabel qualif=new JLabel("Qualification");
        qualif.setBounds(50,400,200,30);
        qualif.setFont(new Font("serif",Font.BOLD,20));
        add(qualif);

        String course[] ={"B Tech","BBA","BCA","BSC","MSC","Mcom","MA","BA"};
        coursebox=new JComboBox(course);
        coursebox.setBounds(180,400,150,30);
        coursebox.setBackground(Color.WHITE);
        add(coursebox);

        JLabel dept=new JLabel("Department");
        dept.setBounds(380,400,200,30);
        dept.setFont(new Font("serif",Font.BOLD,20));
        add(dept);

        String department[] ={"Computer Sciece","Electronics","Mechanical","IT","Civil"};
        deptbox=new JComboBox(department);
        deptbox.setBounds(580,400,150,30);
        deptbox.setBackground(Color.WHITE);
        add(deptbox);

        submit=new JButton("Submit");
        submit.setBounds(250,550,120,30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        add(submit);

        cancel=new JButton("Cancel");
        cancel.setBounds(450,550,120,30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        add(cancel);






        setSize(900,700);
        setLocation(350,50);
        setLayout(null);
        setVisible(true);


    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==submit){
            String name=textName.getText();
            String fname=textfName.getText();
            String empid=empText.getText();
            String dob=((JTextField)cdob.getDateEditor().getUiComponent()).getText();
            String address=textAddress.getText();
            String phone=textPhone.getText();
            String email=textMail.getText();
            String x=textM10.getText();
            String xii=textM12.getText();
            String aadhar=textAdhar.getText();
            String course=(String)coursebox.getSelectedItem();
            String department=(String)deptbox.getSelectedItem();
            try{
               String q="insert into teacher values('"+name+"','"+fname+"','"+empid+"','"+dob+"','"+address+"','"+phone+"','"+email+"','"+x+"','"+xii+"','"+aadhar+"','"+course+"','"+department+"')";
               Conn c=new Conn();
               c.statement.executeUpdate(q);
               JOptionPane.showMessageDialog(null,"Details Submitted :)");
            }catch (Exception E){
                E.printStackTrace();
            }

        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new AddFaculty();
    }
}