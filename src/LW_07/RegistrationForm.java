package LW_07;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationForm extends JFrame implements ActionListener {
    private final int FRAME_WIDTH = 775;
    private final int FRAME_HEIGHT = 500;
    private final int FRAME_X = 550;
    private final int FRAME_Y = 150;

    private JTextField nameText, mobileText;
    private JTextArea addressText, outputTxt;
    private JCheckBox termCheckBox;
    private JRadioButton male, female;
    private JComboBox<String> dayBox, monthBox, yearBox;
    private JButton submitButton, resetButton;

    final String[] dates = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
    final String[] months = new String[]{"January", "February", "march", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
    final String[] years = new String[]{"1980", "1981", "1982", "1983", "1984", "1985", "1986", "1987", "1988", "1989", "1990", "1991", "1992", "1993", "1994", "1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005", "2006", "2007", "2008", "2009", "2010", "2011", "2012", "2013", "2014", "2015", "2016", "2017", "2018", "2019", "2020", "2021", "2022", "2023", "2024", "2025", "2026", "2027", "2028", "2029", "2030"};

    RegistrationForm() {
        setSize(FRAME_WIDTH, FRAME_HEIGHT);
        setResizable(false);
        setLocation(550, 150);
        setTitle("Registration Form");
        Container container = getContentPane();
        container.setBackground(Color.WHITE);
        container.setLayout(null);

        JLabel titleLbl = new JLabel("Registration Form");
        titleLbl.setSize(200, 25);
        titleLbl.setLocation(310, 20);
        titleLbl.setFont(new Font("Arial", Font.BOLD, 20));
        titleLbl.setForeground(Color.BLACK);
        container.add(titleLbl);

        JLabel nameLbl = new JLabel("Name");
        nameLbl.setSize(100, 25);
        nameLbl.setLocation(50, 70);
        nameLbl.setFont(new Font("Arial", Font.PLAIN, 15));
        nameLbl.setForeground(Color.BLACK);
        container.add(nameLbl);

        nameText = new JTextField();
        nameText.setFont(new Font("Arial", Font.PLAIN, 15));
        nameText.setSize(200, 25);
        nameText.setLocation(150, 70);
        nameText.setForeground(Color.BLACK);
        nameText.setBackground(Color.LIGHT_GRAY);
        container.add(nameText);

        JLabel mobileLbl = new JLabel("Mobile");
        mobileLbl.setSize(100, 25);
        mobileLbl.setLocation(50, 110);
        mobileLbl.setFont(new Font("Arial", Font.PLAIN, 15));
        mobileLbl.setForeground(Color.BLACK);
        container.add(mobileLbl);

        mobileText = new JTextField();
        mobileText.setFont(new Font("Arial", Font.PLAIN, 15));
        mobileText.setSize(200, 25);
        mobileText.setLocation(150, 110);
        mobileText.setForeground(Color.BLACK);
        mobileText.setBackground(Color.LIGHT_GRAY);
        container.add(mobileText);

        male = new JRadioButton("Male");
        male.setFont(new Font("Arial", Font.PLAIN, 15));
        male.setSelected(true);
        male.setSize(75, 20);
        male.setLocation(150, 150);
        male.setForeground(Color.BLACK);
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setFont(new Font("Arial", Font.PLAIN, 15));
        female.setSelected(true);
        female.setSize(100, 20);
        female.setLocation(250, 150);
        female.setForeground(Color.BLACK);
        female.setBackground(Color.WHITE);
        add(female);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JLabel genderLbl = new JLabel("Gender");
        genderLbl.setSize(100, 25);
        genderLbl.setLocation(50, 150);
        genderLbl.setFont(new Font("Arial", Font.PLAIN, 15));
        container.add(genderLbl);

        JLabel DOBLbl = new JLabel("DOB");
        DOBLbl.setSize(100, 25);
        DOBLbl.setLocation(50, 190);
        DOBLbl.setFont(new Font("Arial", Font.PLAIN, 15));
        DOBLbl.setForeground(Color.BLACK);
        container.add(DOBLbl);

        JLabel addressLbl = new JLabel("Address");
        addressLbl.setSize(100, 25);
        addressLbl.setLocation(50, 230);
        addressLbl.setFont(new Font("Arial", Font.PLAIN, 15));
        addressLbl.setForeground(Color.BLACK);
        container.add(addressLbl);

        addressText = new JTextArea();
        addressText.setFont(new Font("Arial", Font.PLAIN, 15));
        addressText.setSize(200, 75);
        addressText.setLocation(150, 230);
        addressText.setForeground(Color.BLACK);
        addressText.setBackground(Color.LIGHT_GRAY);
        addressText.setLineWrap(true);
        container.add(addressText);

        dayBox = new JComboBox<>(dates);
        dayBox.setFont(new Font("Arial", Font.PLAIN, 15));
        dayBox.setSize(50, 25);
        dayBox.setLocation(150, 190);
        dayBox.setForeground(Color.BLACK);
        dayBox.setBackground(Color.WHITE);
        container.add(dayBox);

        monthBox = new JComboBox<>(months);
        monthBox.setFont(new Font("Arial", Font.PLAIN, 15));
        monthBox.setSize(70, 25);
        monthBox.setLocation(200, 190);
        monthBox.setForeground(Color.BLACK);
        monthBox.setBackground(Color.WHITE);
        container.add(monthBox);

        yearBox = new JComboBox<>(years);
        yearBox.setFont(new Font("Arial", Font.PLAIN, 15));
        yearBox.setSize(75, 25);
        yearBox.setLocation(275, 190);
        yearBox.setForeground(Color.BLACK);
        yearBox.setBackground(Color.WHITE);
        container.add(yearBox);

        termCheckBox = new JCheckBox("Accept Terms And Conditions.");
        termCheckBox.setFont(new Font("Arial", Font.PLAIN, 15));
        termCheckBox.setSize(300, 20);
        termCheckBox.setLocation(80, 330);
        termCheckBox.setBackground(Color.WHITE);
        termCheckBox.setForeground(Color.BLACK);
        container.add(termCheckBox);

        submitButton = new JButton("Submit");
        submitButton.setFont(new Font("Arial", Font.PLAIN, 15));
        submitButton.setSize(120, 25);
        submitButton.setLocation(80, 370);
        submitButton.setBackground(Color.WHITE);
        submitButton.setForeground(Color.BLACK);
        submitButton.addActionListener(this);
        container.add(submitButton);

        resetButton = new JButton("Reset");
        resetButton.setFont(new Font("Arial", Font.PLAIN, 15));
        resetButton.setSize(120, 25);
        resetButton.setLocation(225, 370);
        resetButton.setBackground(Color.WHITE);
        resetButton.setForeground(Color.BLACK);
        resetButton.addActionListener(this);
        container.add(resetButton);

        outputTxt = new JTextArea();
        outputTxt.setFont(new Font("Arial", Font.PLAIN, 15));
        outputTxt.setSize(250, 350);
        outputTxt.setLocation(450, 70);
        outputTxt.setForeground(Color.BLACK);
        outputTxt.setBackground(Color.LIGHT_GRAY);
        outputTxt.setLineWrap(true);
        container.add(outputTxt);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = nameText.getText();
        String mobile = mobileText.getText();
        String genderTxt = "";
        if (male.isSelected()) {
            genderTxt = "Male";
        } else if (female.isSelected()) {
           genderTxt = "Female";
        }
        String dayTxt = dayBox.getSelectedItem().toString();
        String monthTxt = monthBox.getSelectedItem().toString();
        String yearTxt = yearBox.getSelectedItem().toString();
        String address = addressText.getText();

        JButton selectedButton = (JButton) e.getSource();
        if (selectedButton == submitButton) {
            if (termCheckBox.isSelected()) {
                System.out.println("Printing details.");
                outputTxt.setText("Name: " +name+ "\nMobile: " +mobile+ "\nGender: " +genderTxt+ "\nDOB: "+dayTxt+"."+monthTxt+"."+yearTxt+ "\nAddress: " +address);
            } else {
                JOptionPane.showMessageDialog(this, "Please accept terms & conditions to submit.");
            }
        } else if (selectedButton == resetButton) {
            System.out.println("Resetting everything");
            nameText.setText("");
            mobileText.setText("");
            mobileText.setText("");
            male.setSelected(false);
            female.setSelected(false);
            dayBox.setSelectedIndex(0);
            monthBox.setSelectedIndex(0);
            yearBox.setSelectedIndex(0);
            addressText.setText("");
            termCheckBox.setSelected(false);
            outputTxt.setText("");

        }
    }
}
