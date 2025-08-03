import sun.java2d.loops.DrawLine;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.sql.*;

public class f6 extends Frame implements ActionListener // Edit File
{

    Label l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, l13, L_pass;
    TextField t1, t2, t3, t4, t5, t6, t7, t8, t9, t10, t11, t12, T_pass;
    Button b1, b2, b3, b4;

    Connection con;
    Statement st;
    ResultSet rs;

    Panel p1;
    String pass1, pass2, sq1, sq2;

    String fna,mna,lna,fatherna,doj,co,mo1,mo2;
    int du,ad,fe,id;

    String fna1,mna1,lna1,fatherna1,doj1,co1,mo11,mo21;
    int du1,ad1,fe1,id1;


    public f6()
    {
       setLayout(null);
       setSize(850, 500);
       setVisible(true);

        t1 = new TextField(20);
        t2 = new TextField(20);
        t3 = new TextField(20);
        t4 = new TextField(20);
        t5 = new TextField(20);
        t6 = new TextField(20);
        t7 = new TextField(20);
        t8 = new TextField(20);
        t9 = new TextField(20);
        t10 = new TextField(20);
        t11 = new TextField(20);
        t12 = new TextField(20);

        l1 = new Label("Edit Record");
        l2 = new Label("Student ID");
        l3 = new Label("First Name");
        l4 = new Label("Middle Name");
        l5 = new Label("Last Name");
        l6 = new Label("Father Name");
        l7 = new Label("Date of Join");
        l8 = new Label("Course");
        l9 = new Label("Duration");
        l10 = new Label("Advance");
        l11 = new Label("Mobile1");
        l12 = new Label("Mobile2");
        l13 = new Label("Fee");

        L_pass = new Label("Enter Password");
        T_pass = new TextField(20);

        b1 = new Button("OK");
        b2 = new Button("First");
        b3 = new Button("Next");
        b4 = new Button("Update");

        p1 = new Panel()
        {
            public void paint(Graphics g)
            {
                Graphics2D g2 = (Graphics2D) g;
                BasicStroke thick = new BasicStroke(1.5F);
                g2.setStroke(thick);

                Font font = new Font("Arial", Font.BOLD, 25);
                l1.setFont(font);

                g2.setColor(Color.cyan);
                g2.fillRect(30,40,790,430);

                g2.setColor(Color.BLACK);
                g2.drawRect(30,40,790,430);
                g2.drawLine(30,120,820,120);

                l1.setBackground(Color.cyan);
                L_pass.setBackground(Color.cyan);
            }
        };
        p1.setVisible(true);
        p1.setLayout(null);

        p1.setBounds(0,0,900,500);
        l1.setBounds(350,70,300,30);

        L_pass.setBounds(150,150,150,30);
        T_pass.setBounds(320,150,200,30);
        b1.setBounds(550,150,150,30);
        T_pass.setEchoChar('*');

        p1.add(l1);
        p1.add(L_pass);
        p1.add(T_pass);
        p1.add(b1);
        add(p1);

        setLocationRelativeTo(null);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}

    }

    public void paint(Graphics g)
    {
        Graphics2D g2 = (Graphics2D) g;
        BasicStroke thick = new BasicStroke(1.5F);
        g2.setStroke(thick);

        Font font = new Font("Arial", Font.BOLD, 25);
        l1.setFont(font);

        Font font1 = new Font("SansSerif",Font.BOLD,18);
        L_pass.setFont(font1);

        Font font2 = new Font("SansSerif",Font.BOLD,16);
        l2.setFont(font2);
        l3.setFont(font2);
        l4.setFont(font2);
        l5.setFont(font2);
        l6.setFont(font2);
        l7.setFont(font2);
        l8.setFont(font2);
        l9.setFont(font2);
        l10.setFont(font2);
        l11.setFont(font2);
        l12.setFont(font2);
        l13.setFont(font2);

        b1.setFont(font2);
        b2.setFont(font2);
        b3.setFont(font2);
        b4.setFont(font2);

        l1.setBackground(Color.cyan);
        l2.setBackground(Color.cyan);
        l3.setBackground(Color.cyan);
        l4.setBackground(Color.cyan);
        l5.setBackground(Color.cyan);
        l6.setBackground(Color.cyan);
        l7.setBackground(Color.cyan);
        l8.setBackground(Color.cyan);
        l9.setBackground(Color.cyan);
        l10.setBackground(Color.cyan);
        l11.setBackground(Color.cyan);
        l12.setBackground(Color.cyan);
        l13.setBackground(Color.cyan);

        g2.setColor(Color.cyan);
        g2.fillRect(30,40,790,430);

        g2.setColor(Color.BLACK);
        g2.drawRect(30,40,790,430);
        g2.drawLine(30,120,820,120);
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == b1)
        {
            try{
                pass1 = T_pass.getText();
                st = con.createStatement();
                rs = st.executeQuery("select * from admin");
                rs.next();
                pass2 = rs.getString("password");

                if (pass1.compareTo(pass2) == 0)
                {
                    p1.setVisible(false);
                    add(l1);

                    l2.setBounds(50,150,80,30);
                    t1.setBounds(150,150,130,30);
                    add(l2);
                    add(t1);

                    l3.setBounds(300,150,80,30);
                    t2.setBounds(400,150,130,30);
                    add(l3);
                    add(t2);

                    l4.setBounds(540,150,100,30);
                    t3.setBounds(660,150,140,30);
                    add(l4);
                    add(t3);

                    l5.setBounds(50,200,80,30);
                    t4.setBounds(150,200,130,30);
                    add(l5);
                    add(t4);

                    l6.setBounds(300,200,100,30);
                    t5.setBounds(400,200,130,30);
                    add(l6);
                    add(t5);

                    l7.setBounds(540,200,100,30);
                    t6.setBounds(660,200,140,30);
                    add(l7);
                    add(t6);

                    l8.setBounds(50,250,80,30);
                    t7.setBounds(150,250,130,30);
                    add(l8);
                    add(t7);

                    l9.setBounds(300,250,80,30);
                    t8.setBounds(400,250,130,30);
                    add(l9);
                    add(t8);

                    l10.setBounds(560,250,80,30);
                    t9.setBounds(660,250,140,30);
                    add(l10);
                    add(t9);

                    l11.setBounds(50,300,80,30);
                    t10.setBounds(150,300,130,30);
                    add(l11);
                    add(t10);

                    l12.setBounds(300,300,80,30);
                    t11.setBounds(400,300,130,30);
                    add(l12);
                    add(t11);

                    l13.setBounds(580,300,70,30);
                    t12.setBounds(660,300,140,30);
                    add(l13);
                    add(t12);

                    b2.setBounds(200,370,150,50);
                    b3.setBounds(360,370,150,50);
                    b4.setBounds(520,370,150,50);
                    add(b3);
                    add(b4);
                    add(b2);

                }
                else {
                    JOptionPane.showMessageDialog(null,"Wrong PassWord");
                }
            }catch (SQLException ee){}
        }
        else

        if (e.getSource() == b2)
        {
            try{

                st = con.createStatement();
                sq2 = "select  * from student";
                rs = st.executeQuery(sq2);

                rs.next();
                t1.setText(String.valueOf(rs.getString("studentid")));
                t2.setText(rs.getString("fname"));
                t3.setText(rs.getString("mname"));
                t4.setText(rs.getString("lname"));
                t5.setText(rs.getString("fathername"));
                t6.setText(rs.getString("doj"));
                t7.setText(rs.getString("course"));
                t8.setText(String.valueOf(rs.getString("duration")));
                t9.setText(String.valueOf(rs.getString("advance")));
                t10.setText(rs.getString("mobile1"));
                t11.setText(rs.getString("mobile2"));
                t12.setText(String.valueOf(rs.getInt("fee")));

                id = Integer.parseInt(rs.getString("studentid"));
                fna = (rs.getString("fname"));
                mna = (rs.getString("mname"));
                lna = (rs.getString("lname"));
                fatherna = (rs.getString("fathername"));
                doj = (rs.getString("doj"));
                co = (rs.getString("course"));
                du = Integer.parseInt((rs.getString("duration")));
                ad = Integer.parseInt((rs.getString("advance")));
                mo1 = (rs.getString("mobile1"));
                mo2 = (rs.getString("mobile2"));
                fe = Integer.parseInt((rs.getString("fee")));


            }catch (SQLException ee){}
        }
        else

       if (e.getSource() == b3)
       {
           try {

               rs.next();
               t1.setText(String.valueOf(rs.getString("studentid")));
               t2.setText(rs.getString("fname"));
               t3.setText(rs.getString("mname"));
               t4.setText(rs.getString("lname"));
               t5.setText(rs.getString("fathername"));
               t6.setText(rs.getString("doj"));
               t7.setText(rs.getString("course"));
               t8.setText(String.valueOf(rs.getString("duration")));
               t9.setText(String.valueOf(rs.getString("advance")));
               t10.setText(rs.getString("mobile1"));
               t11.setText(rs.getString("mobile2"));
               t12.setText(String.valueOf(rs.getInt("fee")));

               id = Integer.parseInt(rs.getString("studentid"));
               fna = (rs.getString("fname"));
               mna = (rs.getString("mname"));
               lna = (rs.getString("lname"));
               fatherna = (rs.getString("fathername"));
               doj = (rs.getString("doj"));
               co = (rs.getString("course"));
               du = Integer.parseInt((rs.getString("duration")));
               ad = Integer.parseInt((rs.getString("advance")));
               mo1 = (rs.getString("mobile1"));
               mo2 = (rs.getString("mobile2"));
               fe = Integer.parseInt((rs.getString("fee")));

           }catch (SQLException ee){}
       }
       else

        if (e.getSource() ==  b4)
        {

                id1 = Integer.parseInt(t1.getText());
                fna1 = t2.getText();
                mna1 = t3.getText();
                lna1 = t4.getText();
                fatherna1 = t5.getText();
                doj1 = t6.getText();
                co1 = t7.getText();
                du1 = Integer.parseInt(t8.getText());
                ad1 = Integer.parseInt(t9.getText());
                mo11 = t10.getText();
                mo21 = t11.getText();
                fe1 = Integer.parseInt(t12.getText());

            try{

                sq1 = "update student set studentid = '"+id1+"', fname = '"+fna1+"', mname = '"+mna1+"', lname = '"+lna1+"', fathername = '"+fatherna1+"', doj = '"+doj1+"', course = '"+co1+"',  duration = '"+du1+"', advance = '"+ad1+"', mobile1 = '"+mo11+"', mobile2 = '"+mo21+"', fee = '"+fe1+"' where studentid = '"+id+"' and fname = '"+fna+"' and mname = '"+mna+"' and lname = '"+lna+"' and fathername = '"+fatherna+"' and doj = '"+doj+"' and course = '"+co+"' and  duration = '"+du+"' and advance = '"+ad+"' and mobile1 = '"+mo1+"' and mobile2 = '"+mo2+"' and fee = '"+fe+"' ";
                st = con.createStatement();
                st.executeUpdate(sq1);

            }catch (SQLException ee){
                System.out.println(ee);
            }

            JOptionPane.showMessageDialog(null,"Record Updated");

        }

    }

    public static void main(String[] args) {
        new f6();
    }
}
