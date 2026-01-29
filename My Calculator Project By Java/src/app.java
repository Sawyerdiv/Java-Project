import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class app implements ActionListener {
    JFrame frame;
    JTextField box;

    JButton b1;
    JButton b2;
    JButton b3;
    JButton bp;

    JButton b4;
    JButton b5;
    JButton b6;
    JButton bzarb;

    JButton b7;
    JButton b8;
    JButton b9;
    JButton bt;

    JButton b10;
    JButton b11;
    JButton b12;
    JButton bm;

    JButton clear;
    JButton delete;

    String operation;
    double first=0.0;
    double second=0.0;

    public app() {

    }

    public void creat(){

        frame = new JFrame("My Calculator Project By Java");
        frame.setVisible(true);

        frame.setSize(500,700);
        frame.getContentPane().setBackground(Color.DARK_GRAY);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);

    }

    public void button(){
        frame.setVisible(true);
        //text field
        box = new JTextField();
        box.setBounds(60,80,350,40);
        frame.add(box);

        //1-2-3-+
        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        bp = new JButton("+");

        b1.setBounds(50,150,70,70);
        b2.setBounds(150,150,70,70);
        b3.setBounds(250,150,70,70);
        bp.setBounds(350,150,70,70);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        bp.addActionListener(this);

        frame.add(b1);
        frame.add(b2);
        frame.add(b3);
        frame.add(bp);

        //3-4-5-*
        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        bzarb = new JButton("*");

        b4.setBounds(50,250,70,70);
        b5.setBounds(150,250,70,70);
        b6.setBounds(250,250,70,70);
        bzarb.setBounds(350,250,70,70);

        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        bzarb.addActionListener(this);

        frame.add(b4);
        frame.add(b5);
        frame.add(b6);
        frame.add(bzarb);

        //7-8-9-/
        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");
        bt = new JButton("/");

        b7.setBounds(50,350,70,70);
        b8.setBounds(150,350,70,70);
        b9.setBounds(250,350,70,70);
        bt.setBounds(350,350,70,70);

        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        bt.addActionListener(this);

        frame.add(b7);
        frame.add(b8);
        frame.add(b9);
        frame.add(bt);

        //. 0 = -
        b10 = new JButton(".");
        b11 = new JButton("0");
        b12 = new JButton("=");
        bm = new JButton("-");

        b10.setBounds(50,450,70,70);
        b11.setBounds(150,450,70,70);
        b12.setBounds(250,450,70,70);
        bm.setBounds(350,450,70,70);

        b10.addActionListener(this);
        b11.addActionListener(this);
        b12.addActionListener(this);
        bm.addActionListener(this);

        frame.add(b10);
        frame.add(b11);
        frame.add(b12);
        frame.add(bm);

        // clear delete
        clear = new JButton("clear");
        delete = new JButton("delete");

        clear.setBounds(150,550,70,50);
        delete.setBounds(250,550,70,50);

        clear.addActionListener(this);
        delete.addActionListener(this);

        frame.add(clear);
        frame.add(delete);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1)
        {
            box.setText(box.getText().concat("1"));
        }
        if(e.getSource()==b2)
        {
            box.setText(box.getText().concat("2"));
        }
        if(e.getSource()==b3)
        {
            box.setText(box.getText().concat("3"));
        }
        if(e.getSource()==bp)
        {
            first=Double.parseDouble(box.getText());
            operation="+";
            box.setText("");
        }
        if(e.getSource()==b4)
        {
            box.setText(box.getText().concat("4"));
        }
        if(e.getSource()==b5)
        {
            box.setText(box.getText().concat("5"));
        }
        if(e.getSource()==b6)
        {
            box.setText(box.getText().concat("6"));
        }
        if(e.getSource()==bzarb)
        {
            first=Double.parseDouble(box.getText());
            operation="*";
            box.setText("");
        }
        if(e.getSource()==b7)
        {
            box.setText(box.getText().concat("7"));
        }
        if(e.getSource()==b8)
        {
            box.setText(box.getText().concat("8"));
        }
        if(e.getSource()==b9)
        {
            box.setText(box.getText().concat("9"));
        }
        if(e.getSource()==bt)
        {
            first=Double.parseDouble(box.getText());
            operation="/";
            box.setText("");
        }
        if(e.getSource()==b10)
        {
            box.setText(box.getText().concat("."));
        }
        if(e.getSource()==b11)
        {
            box.setText(box.getText().concat("0"));
        }
        if(e.getSource()==b12)
        { second=Double.parseDouble(box.getText());
            if(operation.equals("+")) {
             double result=first+second;
             box.setText(result+"");
            }
            if(operation.equals("-")) {
                double result=first-second;
                box.setText(result+"");
            }
            if(operation.equals("*")) {
                double result=first*second;
                box.setText(result+"");
            }
            if(operation.equals("/")) {
                double result=first/second;
                box.setText(result+"");
            }
        }
        if(e.getSource()==bm)
        {
            first=Double.parseDouble(box.getText());
            operation="-";
            box.setText("");
        }
        if(e.getSource()==clear)
        {
            box.setText("");
            operation="";
        }
        if(e.getSource()==delete)
        {
        }

    }
}
