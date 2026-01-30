package university.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class FacultyLeave extends JFrame implements ActionListener {
    Choice choicerollno,choicetime;
    JDateChooser seldate;
    JButton submit,cancel;

    FacultyLeave(){
        getContentPane().setBackground(new Color(210, 232, 252));
        JLabel heading=new JLabel("Apply Leave(Faculty)");
        heading.setBounds(40,50,300,30);
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        add(heading);

        JLabel rollnose=new JLabel("Search by Employee ID");
        rollnose.setBounds(60,100,200,20);
        rollnose.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(rollnose);

        choicerollno=new Choice();
        choicerollno.setBounds(60,130,200,20);
        add(choicerollno);

        try {
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("select * from teacher");
            while (resultSet.next()) {
                choicerollno.add(resultSet.getString("empID"));
            }

        }catch (Exception e) {
            e.printStackTrace();
        }

        JLabel lbldate=new JLabel("Date");
        lbldate.setBounds(60,180,200,20);
        lbldate.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(lbldate);
        seldate=new JDateChooser();
        seldate.setBounds(60,210,200,25);
        add(seldate);

        JLabel time=new JLabel("Time Duration");
        time.setBounds(60,260,200,30);
        time.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(time);

        choicetime=new Choice();
        choicetime.setBounds(60,290,200,20);
        choicetime.add("Full Day");
        choicetime.add("Half Day");
        add(choicetime);

        submit=new JButton("Submit");
        submit.setBounds(60,350,100,25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        add(submit);

        cancel=new JButton("Cancel");
        cancel.setBounds(200,350,100,25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        add(cancel);



        setSize(500,550);
        setLocation(550,100);
        setLayout(null);
        setVisible(true);

    }
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==submit){
            String rollno=choicerollno.getSelectedItem();
            String date=((JTextField)seldate.getDateEditor().getUiComponent()).getText();
            String time=choicetime.getSelectedItem();
            String Q="insert into teacherleave values('"+rollno+"','"+date+"','"+time+"')";
            try{
                Conn c =new Conn();
                c.statement.executeUpdate(Q);
                JOptionPane.showMessageDialog(null,"Leave Confirmed");
                setFocusable(false);


            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else{
            setVisible(false);

        }

    }

    public static void main(String[] args) {
        new FacultyLeave();
    }
}
