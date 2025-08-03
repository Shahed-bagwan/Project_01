import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class f8 extends Frame implements ActionListener  // User Setting
{
    Connection con;
    Statement st;
    ResultSet rs;
    TextField T_pass1,T_pass2;
    Label L_pass1,L_pass2,title;
    Button b1,b2;

    String pass1,pass2,pas1,sq1;
    Panel p1;

    public f8()
    {
        setSize(500,300);
        setVisible(true);
        setLayout(null);

        T_pass1 = new TextField(20);
        T_pass2 = new TextField(20);

        L_pass1 = new Label("Enter current password");
        L_pass2 = new Label("Enter new password");
        title = new Label("User Setting");

        b1 = new Button("OK");
        b2 = new Button("Confirm");

        p1 = new Panel()
        {
            public void paint(Graphics g)
            {


            Graphics2D g2 = (Graphics2D) g;
            BasicStroke thick = new BasicStroke(1.5F);
            g2.setStroke(thick);

            Font font = new Font("Arial", Font.BOLD, 18);
            title.setFont(font);
            title.setBackground(Color.cyan);
            L_pass1.setBackground(Color.cyan);

            g2.setColor(Color.cyan);
            g2.fillRect(30,40,440,220);

            g2.setColor(Color.black);
            g2.drawRect(30,40,440,220);

            g2.drawLine(30,90,470,90);

            }
        };

        p1.setVisible(true);
        p1.setBounds(0,0,500,300);
        p1.setLayout(null);

        title.setBounds(200,50,200,30);
        p1.add(title);

        L_pass1.setBounds(50,100,180,30);
        T_pass1.setBounds(240,100,180,30);
        b1.setBounds(200,150,100,30);
        p1.add(L_pass1);
        p1.add(T_pass1);
        p1.add(b1);
        add(p1);

        setLocationRelativeTo(null);

        b1.addActionListener(this);
        b2.addActionListener(this);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}
    }

    public void paint(Graphics g)
    {
        Graphics2D g2 = (Graphics2D) g;
        BasicStroke thick = new BasicStroke(1.5F);
        g2.setStroke(thick);

        Font font = new Font("SansSerif",Font.TRUETYPE_FONT,17);
        L_pass1.setFont(font);
        L_pass2.setFont(font);

        T_pass1.setBackground(Color.lightGray);
        T_pass2.setBackground(Color.lightGray);
        b1.setBackground(Color.lightGray);
        b2.setBackground(Color.lightGray);

        title.setBackground(Color.cyan);
        L_pass2.setBackground(Color.cyan);

        g2.setColor(Color.cyan);
        g2.fillRect(30,40,440,220);

        g2.setColor(Color.black);
        g2.drawRect(30,40,440,220);

        g2.drawLine(30,90,470,90);
    }



    public void actionPerformed(ActionEvent e)
    {

        if (e.getSource() == b1)
        {
            try {
                pass1 = T_pass1.getText();
                st = con.createStatement();
                rs = st.executeQuery("select * from admin");
                rs.next();
                pass2 = rs.getString("password");

                if (pass1.compareTo(pass2) == 0)
                {
                    p1.setVisible(false);
                    add(title);

                    L_pass2.setBounds(50,100,150,30);
                    T_pass2.setBounds(220,100,200,30);
                    b2.setBounds(200,150,100,30);
                    add(L_pass2);
                    add(T_pass2);
                    add(b2);

                }
            } catch (Exception ex){}
        }
        else
        if (e.getSource() == b2)
        {
            pas1 = T_pass2.getText();
            try{
                st = con.createStatement();
                sq1 = "update admin set password = '"+pas1+"' where password = '"+pass2+"'";
                st.executeUpdate(sq1);

                JOptionPane.showMessageDialog(null,"Password Changed");

            }catch (SQLException ee){}
        }
    }

    public static void main(String[] args) {
        new f8();
    }
}
