import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class f5 extends Frame implements ActionListener  // Change File
{
    Label l1,l2,l3,l4,l5,l6;
    TextField t1,t2,t3,t4,t5;
    Button b1,b2,b3,b4;

    Connection con;
    Statement st;
    ResultSet rs;

    String na,pdate,sq1,pass1,pass2;
    int id,amt;
    Panel p1,p2;

    String a,d;
    int b,c;

    public f5()
    {
        setLayout(null);
        setSize(500,410);
        setVisible(true);

        t1 =new TextField(20);
        t2 =new TextField(20);
        t3 =new TextField(20);
        t4 =new TextField(20);
        t5 =new TextField(20);

        l1 = new Label("Fee change");
        l2 = new Label("Password");
        l3 = new Label("Name");
        l4 = new Label("ID");
        l5 = new Label("Amount");
        l6 = new Label("Pay date");

        b1 = new Button("OK");
        b2 = new Button("First");
        b3 = new Button("Next");
        b4 = new Button("Update");

        t1.setEchoChar('*');
        setLocationRelativeTo(null);

        p1 = new Panel()
        {
            public void paint(Graphics g)
            {
                l1.setBackground(Color.cyan);
                l2.setBackground(Color.cyan);

                Graphics2D g2 = (Graphics2D)g;
                BasicStroke thick = new BasicStroke(1.5F);
                g2.setStroke(thick);

                Font font = new Font("Arial",Font.BOLD,20);
                l1.setFont(font);

                Font font1 = new Font("SansSerif",Font.TRUETYPE_FONT,18);
                l2.setFont(font1);
                b1.setFont(font1);

                t1.setBackground(Color.lightGray);
                b1.setBackground(Color.lightGray);

                g2.setColor(Color.cyan);
                g2.fillRect(30,50,440,320);

                g2.setColor(Color.BLACK);
                g2.drawRect(30,50,440,320);
                g2.drawLine(30,120,470,120);
            }
        };

        p1.setVisible(true);
        p1.setLayout(null);
        p1.setBounds(0,0,500,400);

        l1.setBounds(200,70,200,30);
        p1.add(l1);

        l2.setBounds(40,140,80,30);
        t1.setBounds(130,140,150,30);
        b1.setBounds(290,140,150,30);

        p1.add(l2);
        p1.add(t1);
        p1.add(b1);

        add(p1);

        p2 = new Panel(){
            public void paint(Graphics g)
            {
                Graphics2D g2 = (Graphics2D)g;
                BasicStroke thick = new BasicStroke(1.5F);
                g2.setStroke(thick);

                Font font = new Font("Arial",Font.BOLD,20);
                l1.setFont(font);

                l1.setBackground(Color.cyan);
                l3.setBackground(Color.cyan);
                l4.setBackground(Color.cyan);
                l5.setBackground(Color.cyan);
                l6.setBackground(Color.cyan);

                Font font1 = new Font("SansSerif",Font.TRUETYPE_FONT,15);
                l2.setFont(font1);
                l3.setFont(font1);
                l4.setFont(font1);
                l5.setFont(font1);
                l6.setFont(font1);
                b2.setFont(font1);
                b3.setFont(font1);
                b4.setFont(font1);

                t2.setBackground(Color.lightGray);
                t3.setBackground(Color.lightGray);
                t4.setBackground(Color.lightGray);
                t5.setBackground(Color.lightGray);
                b2.setBackground(Color.lightGray);
                b3.setBackground(Color.lightGray);
                b4.setBackground(Color.lightGray);

                g2.setColor(Color.cyan);
                g2.fillRect(30,50,440,320);

                g2.setColor(Color.BLACK);
                g2.drawRect(30,50,440,320);
                g2.drawLine(30,120,470,120);
            }
        };

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}
    }


    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == b1)
        {
            pass1 = t1.getText();
            try {

                st = con.createStatement();
                rs = st.executeQuery("select * from admin");
                rs.next();
                pass2 = rs.getString("adminpass");

                if (pass1.compareTo(pass2) == 0)
                {
                    p2.setBounds(0,0,470,370);
                    p2.setVisible(true);

                    p2.add(l1);
                    l3.setBounds(40,160,60,30);
                    t2.setBounds(110,160,120,30);
                    p2.add(l3);
                    p2.add(t2);

                    l4.setBounds(260,160,50,30);
                    t3.setBounds(310,160,140,30);
                    p2.add(l4);
                    p2.add(t3);

                    l5.setBounds(40,210,70,30);
                    t4.setBounds(110,210,120,30);
                    p2.add(l5);
                    p2.add(t4);

                    l6.setBounds(240,210,70,30);
                    t5.setBounds(320,210,120,30);
                    p2.add(l6);
                    p2.add(t5);

                    b2.setBounds(150,260,100,30);
                    b3.setBounds(260,260,100,30);
                    b4.setBounds(180,300,150,30);

                    p2.add(b2);
                    p2.add(b3);
                    p2.add(b4);
                    add(p2);
                    p1.setVisible(false);
                }
                else {
                    JOptionPane.showMessageDialog(null,"Wrong PassWord");
                    t1.requestFocus();
                }

            }catch (SQLException ee){
                System.out.println(ee);
            }
        }
        else
        if (e.getSource() == b2)
        {
            try{
                st = con.createStatement();
                rs = st.executeQuery("select * from dailyfee");
                rs.next();

                t2.setText(rs.getString(1));
                t3.setText(rs.getString(2));
                t4.setText(rs.getString(3));
                t5.setText(rs.getString(4));

                na = rs.getString(1);
                id = Integer.parseInt(rs.getString(2));
                amt = Integer.parseInt(rs.getString(3));
                pdate = rs.getString(4);

            }catch (SQLException ee){
                System.out.println(ee);
            }
        }
        else
        if (e.getSource() == b3)
        {
            try{
                rs.next();
                t2.setText(rs.getString(1));
                t3.setText(rs.getString(2));
                t4.setText(rs.getString(3));
                t5.setText(rs.getString(4));

                na = rs.getString(1);
                id = Integer.parseInt(rs.getString(2));
                amt = Integer.parseInt(rs.getString(3));
                pdate = rs.getString(4);

            }catch (SQLException ee){
                System.out.println(ee);
            }
        }
        if (e.getSource() == b4)
        {
            a = t2.getText();
            b = Integer.parseInt(t3.getText());
            c = Integer.parseInt(t4.getText());
            d = t5.getText();

            try {
                sq1 = "update dailyfee set name = '"+a+"', id = '"+b+"' ,amount = '"+c+"',paydate = '"+d+"' where name = '"+na+"' and id = '"+id+"' and amount = '"+amt+"' and paydate = '"+pdate+"';";

                st = con.createStatement();
                st.executeUpdate(sq1);

            }catch (SQLException ee){
                System.out.println(ee);
            }
            JOptionPane.showMessageDialog(null,"Record Updated");
        }
    }

    public static void main(String[] args)
    {
        new f5();
    }
}
