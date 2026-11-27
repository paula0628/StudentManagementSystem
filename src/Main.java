import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Main extends JFrame implements ActionListener
{
    JButton addButton, searchButton, saveButton;
    JButton findButton, updateButton, closeButton;

    JTextField id, name, major, gpa;
    JTextField searchID, showID, showName, showMajor, showGPA;

    JFrame optionWindow, secondWindow;
    ArrayList<String> students = new ArrayList<String>();

    public Main()
    {
        loadFile();

        optionWindow = this;
        setTitle("Student Management System");
        setSize(500, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Student Management System");
        title.setBounds(110, 50, 300, 40);
        add(title);

        addButton = new JButton("Add New Student");
        addButton.setBounds(130, 130, 230, 50);
        addButton.addActionListener(this);
        add(addButton);

        searchButton = new JButton("Search Student");
        searchButton.setBounds(130, 200, 230, 50);
        searchButton.addActionListener(this);
        add(searchButton);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void loadFile()
    {
        try
        {
            File f = new File("students.txt");

            if (f.exists())
            {
                Scanner sc = new Scanner(f);

                while (sc.hasNextLine())
                    students.add(sc.nextLine());

                sc.close();
            }
        }
        catch (IOException ex)
        {
            System.out.println(ex.getMessage());
        }
    }

    public void addWindow()
    {
        secondWindow = new JFrame("Add New Student");
        secondWindow.setSize(550, 350);
        secondWindow.setLayout(null);
        secondWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] labels = {"Student ID:", "Student Name:", "Major:", "GPA:"};
        JTextField[] fields = new JTextField[4];

        for (int i = 0; i < 4; i++)
        {
            JLabel l = new JLabel(labels[i]);
            l.setBounds(30, 40 + i * 50, 130, 30);
            secondWindow.add(l);

            fields[i] = new JTextField();
            fields[i].setBounds(170, 40 + i * 50, 300, 30);
            secondWindow.add(fields[i]);
        }

        id = fields[0];
        name = fields[1];
        major = fields[2];
        gpa = fields[3];

        saveButton = new JButton("Save");
        saveButton.setBounds(170, 250, 100, 40);
        saveButton.addActionListener(this);
        secondWindow.add(saveButton);

        closeButton = new JButton("Close");
        closeButton.setBounds(290, 250, 100, 40);
        closeButton.addActionListener(this);
        secondWindow.add(closeButton);

        optionWindow.setEnabled(false);
        secondWindow.setLocationRelativeTo(null);
        secondWindow.setVisible(true);
    }

    public void searchWindow()
    {
        secondWindow = new JFrame("Search Student");
        secondWindow.setSize(500, 400);
        secondWindow.setLayout(null);
        secondWindow.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Search Student");
        title.setBounds(170, 15, 200, 30);
        secondWindow.add(title);

        JLabel l = new JLabel("Student ID:");
        l.setBounds(30, 60, 100, 30);
        secondWindow.add(l);

        searchID = new JTextField();
        searchID.setBounds(130, 60, 180, 30);
        secondWindow.add(searchID);

        findButton = new JButton("Search");
        findButton.setBounds(320, 60, 100, 30);
        findButton.addActionListener(this);
        secondWindow.add(findButton);

        String[] labels = {"Student ID:", "Student Name:", "Major:", "GPA:"};
        JTextField[] fields = new JTextField[4];

        for (int i = 0; i < 4; i++)
        {
            JLabel label = new JLabel(labels[i]);
            label.setBounds(30, 120 + i * 40, 110, 30);
            secondWindow.add(label);

            fields[i] = new JTextField();
            fields[i].setBounds(140, 120 + i * 40, 280, 30);
            secondWindow.add(fields[i]);
        }

        showID = fields[0];
        showName = fields[1];
        showMajor = fields[2];
        showGPA = fields[3];

        updateButton = new JButton("Update");
        updateButton.setBounds(120, 300, 120, 35);
        updateButton.addActionListener(this);
        secondWindow.add(updateButton);

        closeButton = new JButton("Close");
        closeButton.setBounds(260, 300, 120, 35);
        closeButton.addActionListener(this);
        secondWindow.add(closeButton);

        optionWindow.setEnabled(false);
        secondWindow.setLocationRelativeTo(null);
        secondWindow.setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == addButton)
        {
            addWindow();
        }

        else if (e.getSource() == searchButton)
        {
            searchWindow();
        }

        else if (e.getSource() == saveButton)
        {
            try
            {
                String record = id.getText() + ";" +
                        name.getText() + ";" +
                        major.getText() + ";" +
                        gpa.getText();

                FileWriter fw = new FileWriter("students.txt", true);
                fw.write(record + "\n");
                fw.close();

                students.add(record);

                JOptionPane.showMessageDialog(secondWindow,
                        "Student saved!");

            }
            catch (IOException ex)
            {
                System.out.println(ex.getMessage());
            }
        }

        else if (e.getSource() == findButton)
        {
            boolean found = false;

            for (String s : students)
            {
                String[] data = s.split(";");

                if (data[0].equals(searchID.getText()))
                {
                    showID.setText(data[0]);
                    showName.setText(data[1]);
                    showMajor.setText(data[2]);
                    showGPA.setText(data[3]);
                    found = true;
                    break;
                }
            }

            if (!found)
                JOptionPane.showMessageDialog(secondWindow,
                        "Student not found.");
        }

        else if (e.getSource() == updateButton)
        {
            try
            {
                for (int i = 0; i < students.size(); i++)
                {
                    String[] data = students.get(i).split(";");

                    if (data[0].equals(showID.getText()))
                    {
                        students.set(i,
                                showID.getText() + ";" +
                                        showName.getText() + ";" +
                                        showMajor.getText() + ";" +
                                        showGPA.getText());

                        FileWriter fw = new FileWriter("students.txt");

                        for (String s : students)
                            fw.write(s + "\n");

                        fw.close();

                        JOptionPane.showMessageDialog(secondWindow,
                                "Student updated!");
                        break;
                    }
                }
            }
            catch (IOException ex)
            {
                System.out.println(ex.getMessage());
            }
        }

        else if (e.getSource() == closeButton)
        {
            secondWindow.dispose();
            optionWindow.setEnabled(true);
        }
    }

    public static void main(String[] args)
    {
        new Main();
    }
}