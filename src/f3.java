import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class f3 extends JFrame implements ActionListener
{
    Connection con;
    Statement st, st2;
    ResultSet rs, rs2;
    JComboBox<String> cb;
    int stid, du, ad, id1, id2, fe;
    String fna, mna, lna, fatherna, m1, m2, doj, co, sq1, sq2;

    JLabel l1, l2, l3, l4, l5, l6, l7, l8, l9, l10, l11, l12, title;
    JTextField t1, t2, t3, t4, t5, t6, t7, t8, t9, t10, t11;
    JButton b1;

    public f3()
    {
        setTitle("MIIT INFO OF STUDENT");
        setSize(700, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background panel with custom painting

        JPanel bgPanel = new JPanel()
        {
            @Override
            protected void paintComponent(Graphics g)
            {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                BasicStroke thick = new BasicStroke(2.0F);
                g2.setStroke(thick);

                g2.setColor(Color.CYAN);
                g2.fillRect(30, 40, 640, 440);

                g2.setColor(Color.BLACK);
                g2.drawRect(30, 40, 640, 440);
                g2.drawLine(30, 100, 670, 100);
                g2.drawLine(30, 430, 670, 430);
            }
        };
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        Font titleFont = new Font("Arial", Font.BOLD, 20);
        Font labelFont = new Font("SansSerif", Font.BOLD, 15);

        title = new JLabel("MIIT INFO OF STUDENT");
        title.setFont(titleFont);
        title.setOpaque(true);
        title.setBackground(Color.CYAN);
        title.setBounds(230, 50, 400, 30);
        bgPanel.add(title);

        // Labels and textfields
        String[] labels = {"Student ID", "First name", "Middle name", "Last name", "Father name",
                "Date of join", "Course", "Duration", "Advance", "Mobile1", "Mobile2", "Fee"};

        JLabel[] labelArray = new JLabel[12];
        JTextField[] textArray = new JTextField[11];

        for (int i = 0; i < labels.length; i++)
        {
            labelArray[i] = new JLabel(labels[i]);
            labelArray[i].setFont(labelFont);
            labelArray[i].setOpaque(true);
            labelArray[i].setBackground(Color.CYAN);
        }

        for (int i = 0; i < 11; i++)
        {
            textArray[i] = new JTextField(20);
            textArray[i].setBackground(Color.LIGHT_GRAY);
        }

        l1 = labelArray[0]; l2 = labelArray[1]; l3 = labelArray[2]; l4 = labelArray[3];
        l5 = labelArray[4]; l6 = labelArray[5]; l7 = labelArray[6]; l8 = labelArray[7];
        l9 = labelArray[8]; l10 = labelArray[9]; l11 = labelArray[10]; l12 = labelArray[11];

        t1 = textArray[0]; t2 = textArray[1]; t3 = textArray[2]; t4 = textArray[3]; t5 = textArray[4];
        t6 = textArray[5]; t7 = textArray[6]; t8 = textArray[7]; t9 = textArray[8]; t10 = textArray[9]; t11 = textArray[10];

        cb = new JComboBox<>();
        cb.setBackground(Color.LIGHT_GRAY);

        b1 = new JButton("ADD");
        b1.setFont(labelFont);
        b1.setBackground(Color.LIGHT_GRAY);

        // Set bounds and add to panel

        l1.setBounds(60, 130, 80, 30);
        t1.setBounds(150, 130, 180, 30);

        l2.setBounds(350, 130, 80, 30);
        t2.setBounds(440, 130, 180, 30);

        l3.setBounds(50, 180, 90, 30);
        t3.setBounds(150, 180, 180, 30);

        l4.setBounds(350, 180, 80, 30);
        t4.setBounds(440, 180, 180, 30);

        l5.setBounds(50, 230, 90, 30);
        t5.setBounds(150, 230, 180, 30);

        l6.setBounds(350, 230, 80, 30);
        t6.setBounds(440, 230, 180, 30);

        l8.setBounds(80, 280, 70, 30);
        t8.setBounds(150, 280, 180, 30);

        l9.setBounds(370, 280, 70, 30);
        t9.setBounds(440, 280, 180, 30);

        l10.setBounds(80, 330, 70, 30);
        t10.setBounds(150, 330, 180, 30);

        l11.setBounds(370, 330, 70, 30);
        t11.setBounds(440, 330, 180, 30);

        l7.setBounds(80, 380, 70, 30);
        cb.setBounds(150, 380, 180, 30);

        l12.setBounds(390, 380, 50, 30);
        t7.setBounds(440, 380, 180, 30);

        b1.setBounds(250, 440, 200, 30);

        Component[] comps = {l1,t1,l2,t2,l3,t3,l4,t4,l5,t5,l6,t6,l8,t8,l9,t9,l10,t10,l11,t11,l7,cb,l12,t7,b1};
        for (Component c : comps) bgPanel.add(c);

        // Listeners remain unchanged
        t1.addFocusListener(new FocusAdapter()
        {
            public void focusLost(FocusEvent e)
            {
                try {
                    id1 = Integer.parseInt(t1.getText());
                    st = con.createStatement();
                    rs = st.executeQuery("select * from student");
                    while (rs.next()) {
                        id2 = Integer.parseInt(rs.getString("studentid"));
                        if (id1 == id2) {
                            JOptionPane.showMessageDialog(null, "ID already existed enter new one");
                            t1.requestFocus();
                        }
                    }
                } catch (SQLException ex) {}
            }
        });

        cb.addFocusListener(new FocusAdapter()
        {
            public void focusGained(FocusEvent e)
            {
                try {
                    st = con.createStatement();
                    rs = st.executeQuery("select course from feemaster");
                    while (rs.next())
                    {
                        cb.addItem(rs.getString(1));
                    }
                } catch (SQLException ee) {}
            }
        });

        cb.addActionListener(e ->
        {
            try {
                String st = (String) cb.getSelectedItem();
                sq2 = "select * from feemaster where course = '" + st + "';";
                st2 = con.createStatement();
                rs2 = st2.executeQuery(sq2);
                if (rs2.next())
                {
                    t7.setText(rs2.getString("fee"));
                }
            } catch (SQLException ee) {}
        });

        b1.addActionListener(this);
        setVisible(true);

        try {
            con = DriverManager.getConnection("JDBC:mysql://localhost:3306/studentfee", "root", "root");
        } catch (SQLException ee) {}
    }

    public void actionPerformed(ActionEvent e)
    {
        stid = Integer.parseInt(t1.getText());
        fna = t2.getText();
        mna = t3.getText();
        lna = t4.getText();
        fatherna = t5.getText();
        doj = t6.getText();
        co = (String) cb.getSelectedItem();
        fe = Integer.parseInt(t7.getText());
        du = Integer.parseInt(t8.getText());
        ad = Integer.parseInt(t9.getText());
        m1 = t10.getText();
        m2 = t11.getText();

        sq1 = "insert into student(studentid, fname, mname, lname, fathername, doj, course, duration, advance, mobile1, mobile2, fee)"
                + " values('"+stid+"','"+fna+"','"+mna+"','"+lna+"','"+fatherna+"','"+doj+"','"+co+"','"+du+"','"+ad+"','"+m1+"','"+m2+"','"+fe+"');";

        if (e.getSource() == b1)
        {
            try {
                st = con.createStatement();
                st.executeUpdate(sq1);
                JOptionPane.showMessageDialog(null, "Details Added");
            } catch (SQLException ee) {}
        }
    }

    public static void main(String[] args)
    {
        new f3();
    }

}