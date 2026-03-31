import javax.swing.*;

public class Code2 {

    public static void main(String[] args) {
        JFrame j = new JFrame();
        j.setSize(400,300);
        
        JPanel jp = new JPanel();
        j.add(jp);
        jp.setLayout(new BoxLayout(jp,BoxLayout.Y_AXIS));
        JTextField name = new JTextField();
        JTextField roll = new JTextField();
        JTextField address = new JTextField();
        String branch[]={"A","B","C"};
        JComboBox<String> dept = new JComboBox<>(branch);

        JRadioButton male = new JRadioButton("male");
        JRadioButton female = new JRadioButton("female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(female);
        bg.add(male);

        JCheckBox h2=new JCheckBox("Sports");
        JCheckBox h3=new JCheckBox("Music");
        JCheckBox h1=new JCheckBox("Reading");

        JButton submit = new JButton("submit");

        jp.add(name);
        jp.add(roll);
        jp.add(address);
        jp.add(male);
        jp.add(female);
        jp.add(h1);
        jp.add(h2);
        jp.add(h3);
        jp.add(dept);

        submit.addActionListener(e->{
            String n = name.getText();
            String r = roll.getText();
            String ad = address.getText();
            String dep = (String)dept.getSelectedItem();
            String gender;
            String hobby = "";
            if(male.isSelected()){
                gender="male";
            }else{
                gender="female";
            }

            if(h1.isSelected())hobby+="reading";
            if(h2.isSelected())hobby+="sport";
            if(h3.isSelected())hobby+="music";

            JOptionPane.showMessageDialog(j, 
                "name:"+n+
                "roll:"+r+
                "gender:"+gender+
                "hobbies:"+hobby

            );
        });
        jp.add(submit);
        JScrollPane jsp = new JScrollPane(jp);
        j.add(jsp);
        j.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        j.setVisible(true);
    }
}