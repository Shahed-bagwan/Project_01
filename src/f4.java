import org.xml.sax.helpers.ParserAdapter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class f4 extends JFrame implements ActionListener  // New Fee File
{
    Connection con;
    Statement st,st2,st3;
    ResultSet rs,rs2,rs3;
    JComboBox<String> cb;

    String na,pdate,sq1,sq2,id1,id2;
    int fe,ba1,fdeposit,balance;

    JTextField t1,t2,t3,t4,t5,t6;
    JLabel l1,l2,l3,l4,l5,l6,l7;
    JButton b1;
    JLabel title1,title2;


    public f4()
    {
        setSize(600,570);
        setLayout(null);
        setResizable(false);

        cb =  new JComboBox<>();

        t1 = new JTextField(20);
        t2 = new JTextField(20);
        t3 = new JTextField(20);
        t4 = new JTextField(20);
        t5 = new JTextField(20);
        t6 = new JTextField(20);

        l1 = new JLabel("Select ID");
        l2 = new JLabel("Name");
        l3 = new JLabel("Course");
        l4 = new JLabel("Fee");
        l5 = new JLabel("Balance Left To Pay");
        l6 = new JLabel("Pay Date");
        l7 = new JLabel("Fee Deposit");
        b1 = new JButton("Save");

        title1 = new JLabel("Student Fee Record");
        title2 = new JLabel("Add Fee");

        JPanel p1 = new JPanel()
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D)g;
                BasicStroke thick = new BasicStroke(2.0F);
                g2.setStroke(thick);

                Font font1 = new Font("Arial",Font.BOLD,23);
                title1.setFont(font1);
                title2.setFont(font1);

                Font font = new Font("SansSerif",Font.BOLD,18);
                l1.setFont(font);
                l2.setFont(font);
                l3.setFont(font);
                l4.setFont(font);
                l5.setFont(font);
                l6.setFont(font);
                l7.setFont(font);
                b1.setFont(font);

                title1.setBackground(Color.cyan);
                title2.setBackground(Color.cyan);
                l1.setBackground(Color.cyan);
                l2.setBackground(Color.cyan);
                l3.setBackground(Color.cyan);
                l4.setBackground(Color.cyan);
                l5.setBackground(Color.cyan);
                l6.setBackground(Color.cyan);
                l7.setBackground(Color.cyan);

                g2.setColor(Color.cyan);
                g2.fillRect(30,40,540,240);

                g2.setColor(Color.black);
                g2.drawRect(30,40,540,240);

                g2.setColor(Color.cyan);
                g2.fillRect(30,300,540,200);

                g2.setColor(Color.black);
                g2.drawRect(30,300,540,200);

                g2.drawLine(30,360,570,360);
                g2.drawLine(30,100,570,100);
            }
        };
        p1.setLayout(null);
        setContentPane(p1);

        title1.setBounds(200,60,250,30);
        p1.add(title1);

        l1.setBounds(50,120,100,30);
        cb.setBounds(150,120,150,30);
        p1.add(l1);
        p1.add(cb);

        l2.setBounds(310,120,60,30);
        t1.setBounds(380,120,150,30);
        p1.add(l2);
        p1.add(t1);

        l3.setBounds(70,170,70,30);
        t2.setBounds(150,170,150,30);
        p1.add(l3);
        p1.add(t2);

        l4.setBounds(310,170,60,30);
        t3.setBounds(380,170,150,30);
        p1.add(l4);
        p1.add(t3);

        l5.setBounds(150,220,150,30);
        t4.setBounds(320,220,150,30);
        p1.add(l5);
        p1.add(t4);

        title2.setBounds(250,310,250,30);
        p1.add(title2);

        l6.setBounds(50,380,80,30);
        t5.setBounds(150,380,120,30);
        p1.add(l6);
        p1.add(t5);

        l7.setBounds(280,380,120,30);
        t6.setBounds(400,380,140,30);
        p1.add(l7);
        p1.add(t6);

        b1.setBounds(225,450,150,30);
        p1.add(b1);

        b1.addActionListener(this);
        setLocationRelativeTo(null);
        setVisible(true);

        cb.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e)
            {
                try {
                    sq1 = "select * from student";
                    st = con.createStatement();
                    rs = st.executeQuery(sq1);

                    while (rs.next())
                    {
                        id1 = rs.getString("studentid");
                        cb.addItem(id1);
                    }
                }catch (SQLException ee){}
            }

            @Override
            public void focusLost(FocusEvent e)
            {
            }
        });

            cb.addActionListener(this);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}

    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == cb)
        {
            try{
                id2 = (String) cb.getSelectedItem();

                sq2 = "select * from student where studentid = '"+id2+"'";
                st2 = con.createStatement();
                rs2 = st2.executeQuery(sq2);
                rs2.next();

                na = rs2.getString("fname");
                fe = Integer.parseInt(rs2.getString("fee"));

                t1.setText(rs2.getString("fname"));
                t2.setText(rs2.getString("course"));
                t3.setText(String.valueOf(rs2.getString("fee")));

                t1.setEditable(false);
                t2.setEditable(false);
                t3.setEditable(false);

                st3 = con.createStatement();
                rs3 = st3.executeQuery("select sum(amount) AS total_amount from dailyfee where id = '"+id2+"'");
                rs3.next();
                ba1 = Integer.parseInt(rs3.getString("total_amount"));
                balance = fe - ba1;
                t4.setText(String.valueOf(balance));

            }catch (SQLException ee){
                System.out.println(ee);
            }
        }
        else
        if (e.getSource() == b1)
        {
            pdate = t5.getText();
            fdeposit = Integer.parseInt(t6.getText());

            try{
                st = con.createStatement();
                st.executeUpdate("insert into dailyfee (name,id,amount,paydate)values('"+na+"','"+id2+"','"+fdeposit+"','"+pdate+"')");

                JOptionPane.showMessageDialog(null,"Fee Added");
            }catch (SQLException ee){}
        }
    }

    public static void main(String[] args) {
        new f4();
    }
}
