import javax.xml.transform.Result;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RectangularShape;
import java.sql.*;

public class f9 extends Frame implements ActionListener  // List file 1
{
    Connection con;
    Statement st;
    ResultSet rs;
    String pass1,pass2;
    TextField t1;
    Label l1;
    Button b1;

    public f9()
    {
        t1 = new TextField(20);
        l1 = new Label("Enter Password");
        b1 = new Button("OK");

        setSize(300,300);
        setVisible(true);
        setLayout(null);

        t1.setEchoChar('*');
        setLocationRelativeTo(null);

        l1.setBounds(30,100,100,30);
        t1.setBounds(140,100,130,30);
        b1.setBounds(120,150,60,30);

        add(l1);
        add(t1);
        add(b1);
        b1.addActionListener(this);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}

    }

    public void paint(Graphics g)
    {
        Graphics2D g2 = (Graphics2D)g;
        BasicStroke thick = new BasicStroke(1.5F);
        g2.setStroke(thick);

        Font font = new Font("Arial", Font.BOLD, 13);

        l1.setFont(font);
        l1.setBackground(Color.cyan);

        g2.setColor(Color.cyan);
        g2.fillRect(20,50,260,220);

        g2.setColor(Color.black);
        g2.drawRect(20,50,260,220);
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == b1)
        {
            try {
                pass1 = t1.getText();
                st = con.createStatement();
                rs = st.executeQuery("select * from admin");
                rs.next();
                pass2 = rs.getString("password");

                if (pass1.compareTo(pass2) == 0)
                {
                    new f10();
                }
            }catch (SQLException ee){}
        }
    }

    public static void main(String[] args) {
        new f9();
    }
}
