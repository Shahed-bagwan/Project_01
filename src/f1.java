import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class f1 extends JFrame implements ActionListener   // Menu File
{
    MenuBar mb;
    Menu m1,m2,m3;
    MenuItem i1,i2,i3,i4,i5,i6,i7,i8;

    public f1()
    {
        mb = new MenuBar();
        m1 = new Menu("Fee");
        m2 = new Menu("Student");
        m3 = new Menu("Admin");

        i1 = new MenuItem("New Fee");
        i2 = new MenuItem("Change");
        i3 = new MenuItem("Add");
        i4 = new MenuItem("List");
        i5 = new MenuItem("Edit");
        i6 = new MenuItem("Delete");
        i7 = new MenuItem("Fee Setting");
        i8 = new MenuItem("User Setting");

        m1.add(i1);
        m1.add(i2);
        m2.add(i3);
        m2.add(i4);
        m2.add(i5);
        m2.add(i6);
        m3.add(i7);
        m3.add(i8);
        mb.add(m1);
        mb.add(m2);
        mb.add(m3);

        setMenuBar(mb);
        setSize(800,600);
        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        i7.addActionListener(this);
        i3.addActionListener(this);
        i1.addActionListener(this);
        i2.addActionListener(this);
        i5.addActionListener(this);
        i6.addActionListener(this);
        i8.addActionListener(this);
        i4.addActionListener(this);

    }

    public void actionPerformed(ActionEvent e)
    {

//        if (e.getSource() == i7)
//            new f2();

        if (e.getSource() == i3)
            new f3();

        if (e.getSource() == i1)
            new f4();

        if (e.getSource() == i2)
            new f5();

        if (e.getSource() == i5)
            new f6();

        if (e.getSource() == i6)
            new f7();

        if (e.getSource() == i4)
            new f9();

        if (e.getSource() == i8)
            new f8();
    }

    public static void main(String[] args)
    {
        new f1();
    }
}