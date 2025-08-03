import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class login extends JFrame implements ActionListener
{
    JTextField t1, t2;
    JLabel l1, l2;
    JButton b1;
    Connection con;
    Statement st;
    ResultSet rs;
    String us1, us2, pa1, pa2;
    JPanel p1;
    

    public login()
    {
        setTitle("Login Form");
        setLayout(null);
        setSize(350, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        p1= new JPanel()
        {
            public void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setStroke(new BasicStroke(2.0F));

                g2.setColor(Color.cyan);
                g2.fillRect(20, 50, 300, 230);
                g2.setColor(Color.black);
                g2.drawRect(20, 50, 300, 230);
            }
        };

        p1.setLayout(null);
        p1.setBackground(Color.WHITE);
        setContentPane(p1);

        Font font = new Font("SansSerif", Font.BOLD, 15);

        l1 = new JLabel("UserName");
        l1.setBounds(50, 80, 80, 30);
        l1.setFont(font);
        p1.add(l1);

        l2 = new JLabel("PassWord");
        l2.setBounds(50, 130, 80, 30);
        l2.setFont(font);
        p1.add(l2);

        t1 = new JTextField(20);
        t1.setBounds(140, 80, 130, 30);
        t1.setFont(font);
        t1.setOpaque(true);
        p1.add(t1);

        t2 = new JPasswordField(20);
        t2.setBounds(140, 130, 130, 30);
        t2.setFont(font);
        t2.setOpaque(true);
        p1.add(t2);

        b1 = new JButton("LOGIN");
        b1.setBounds(130, 180, 100, 30);
        b1.setBackground(Color.lightGray);
        b1.setOpaque(true);
        b1.addActionListener(this);
        p1.add(b1);

        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException e) {
            System.out.println(e);
        }

        setVisible(true);
    }


    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == b1)
        {
            us1 = t1.getText();
            pa1 = t2.getText();

            try {
                st = con.createStatement();
                rs = st.executeQuery("SELECT * FROM admin");

                if (rs.next())
                {
                    us2 = rs.getString("username");
                    pa2 = rs.getString("password");

                    if (us1.equals(us2) && pa1.equals(pa2))
                    {
                        new f1();
                    } else {
                        JOptionPane.showMessageDialog(null, "Wrong UserName or PassWord");
                    }
                }

            } catch (SQLException ex) {
                System.out.println(ex);
            }
        }
    }

    public static void main(String[] args)
    {
        new login();
    }
}