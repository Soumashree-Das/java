import javax.swing.*;

public class Code1 {

    public static void main(String[] args) {
        JFrame j = new JFrame("user records table");
        j.setSize(400,200);
        String col[] = {"Fn","Ln","Age"};

        String[][] data = {
            {"Fn1","Ln1","21"},
            {"Fn2","Ln2","22"},
            {"Fn3","Ln3","23"},
            {"Fn4","Ln4","24"},
            {"Fn5","Ln5","25"},
        };

        JTable table = new JTable(data,col);
        JScrollPane sp = new JScrollPane(table);
        j.add(sp);
        j.setVisible(true);
    }
}