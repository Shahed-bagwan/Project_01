import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class f10 extends JFrame  // List file 2
{
    Connection con;
    Statement st;
    ResultSet rs;

    public f10()
    {
        setSize(1000,800);
        setVisible(true);
        setLocationRelativeTo(null);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}
    }

    public void paint(Graphics g)
    {
        Graphics2D g2 = (Graphics2D)g;
        BasicStroke thick = new BasicStroke(1.5F);
        g2.setStroke(thick);

        int columnWidth = 80;
        int startX = 45;

        for (int x = startX; x <= startX + columnWidth * 12; x+=columnWidth)
        {
            g2.drawLine(x,0,x,800);
        }

        g2.drawLine(startX , 100,startX + columnWidth * 12,100);



        int y = 80;

        try{
            st = con.createStatement();
            rs = st.executeQuery("select * from student");

            String[] headers = {"ID","Fname","Mname","Lname","Fatherna","DOJ","Course","Duration","Advance","Mobile1","Mobile2","Fee"};
            int x = startX;

            for (int i = 0; i< headers.length; i++)
            {
                g.drawString(headers[i],x+5,50);
                x += columnWidth;
            }

            y = 120;
            while (rs.next())
            {
                x = startX;
                for (int i = 1; i <= 12; i++)
                {
                    g.drawString(rs.getString(i),x+5,y);
                    x = x + columnWidth;
                }
                y = y + 30;
            }
        }catch (SQLException ee){}

    }

    public static void main(String[] args) {
        new f10();
    }
}
