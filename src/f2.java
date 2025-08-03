import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class f2 extends JFrame implements ActionListener  // Fee Setting File
{
    JLabel l1,l2,l3,title;
    JTextField t1,t2,t3;
    JButton b1,b2;
    Connection con;
    Statement st;
    ResultSet rs;
    String pa1,pa2,co,sq1;
    int fee;
    JPanel p1,p2;

    public f2()
    {
        setSize(420,450);
        setLayout(null);
        setResizable(false);

        l1 = new JLabel("Enter Password");
        l2 = new JLabel("Course");
        l3 = new JLabel("Fee");

        t1 = new JPasswordField(20);
        t2 = new JTextField(17);
        t3 = new JTextField(20);

        b1 = new JButton("OK");
        b2 = new JButton("ADD");

        setLocationRelativeTo(null);

        title = new JLabel("MIIT NEW BEED");
        title.setBounds(140,50,200,50);

        Font font = new Font("Arial",Font.BOLD,16);
        title.setFont(font);

        p1 = new JPanel()
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponents(g);
                l1.setBackground(Color.cyan);
                title.setBackground(Color.cyan);

                Graphics2D g2 = (Graphics2D)g;
                BasicStroke thick = new BasicStroke(2.0F);
                g2.setStroke(thick);

                t1.setBackground(Color.lightGray);
                b1.setBackground(Color.lightGray);
                Font font1 = new Font("SansSerif",Font.TRUETYPE_FONT,18);
                l1.setFont(font1);

                g2.setColor(Color.cyan);
                g2.fillRect(20,40,360,340);

                g2.setColor(Color.black);
                g2.drawRect(20,40,360,340);

                g2.drawLine(20,110,380,110);

            }
        };

        p1.setLayout(null);
        p1.setVisible(true);
        p1.setBounds(0,0,430,450);
        add(p1);

        l1.setBounds(30,160,130,25);
        t1.setBounds(170,160,170,25);
        b1.setBounds(120,200,150,25);

        p1.add(title);
        p1.add(l1);
        p1.add(t1);
        p1.add(b1);

        p2 = new JPanel()
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                l2.setBackground(Color.cyan);
                l3.setBackground(Color.cyan);

                Graphics2D g2 = (Graphics2D)g;
                BasicStroke thick = new BasicStroke(2.0F);
                g2.setStroke(thick);

                Font font1 = new Font("SansSerif",Font.TRUETYPE_FONT,18);
                l2.setFont(font1);
                l3.setFont(font1);

                t2.setBackground(Color.lightGray);
                t3.setBackground(Color.lightGray);
                b2.setBackground(Color.lightGray);

                g2.setColor(Color.cyan);
                g2.fillRect(20,40,360,340);

                g2.setColor(Color.black);
                g2.drawRect(20,40,360,340);

                g2.drawLine(20,110,380,110);
            }
        };
        p2.setLayout(null);
        p2.setBounds(0,0,430,450);

        b1.addActionListener(this);
        b2.addActionListener(this);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}

    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == b1)
        {
            pa1 = t1.getText();

            try{
                st = con.createStatement();
                rs = st.executeQuery("select * from admin");
                rs.next();
                pa2 = rs.getString("password");

                if (pa1.compareTo(pa2)==0)
                {
                    p1.setVisible(false);
                    repaint();

                    l2.setBounds(30,160,100,25);
                    t2.setBounds(150,160,180,25);
                    l3.setBounds(30,200,100,25);
                    t3.setBounds(150,200,180,25);
                    b2.setBounds(120,260,150,25);

                    p2.add(title);
                    p2.add(l2);
                    p2.add(t2);
                    p2.add(l3);
                    p2.add(t3);
                    p2.add(b2);
                    add(p2);
                }
                else {
                    JOptionPane.showMessageDialog(null,"Wrong Password");
                }

            }catch (SQLException ee){}
        }
        else
        if (e.getSource() == b2)
        {
            try {
                co = t2.getText();
                fee = Integer.parseInt(t3.getText());
                sq1 = "insert into feemaster(course,fee)values('" + co + "','" + fee + "');";
                st = con.createStatement();
                st.executeUpdate(sq1);

                JOptionPane.showMessageDialog(null,"Successfully Added");

            } catch (SQLException ex) {}
        }
    }

    public static void main(String[] args) {
        new f2().setVisible(true);
    }
}
