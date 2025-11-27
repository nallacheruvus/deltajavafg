package co.sa.cls;

import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MyFrame extends JFrame {
	public MyFrame() {
		DbClass cls=new DbClass();
		Vector<String> vec=new Vector<String>();
		JComboBox<String> box=null;
		cls.retProds().stream().forEach(n->{
			vec.add(n.id()+" "+n.name());
		});
		box=new JComboBox<String>(vec);
		box.addActionListener((e)->{
			JOptionPane.showMessageDialog(null, e.getSource().toString());
		});
		Container cont=this.getContentPane();
		cont.add(box);
	}
}
