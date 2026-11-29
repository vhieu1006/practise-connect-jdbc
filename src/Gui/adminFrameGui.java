package Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import DAO.UserDAO;
import entity.User;

public class adminFrameGui extends JFrame {
	private UserDAO userDAO;
	private String[]country= {"Việt Nam","Indonesia","Thái Lan","Singapo","Mỹ","Anh","Đức","Pháp","Nhật Bản"};
	//Components Table
	private JTable table;
	private DefaultTableModel tableModel;//Display table in database
	private JScrollPane scrollPane;
	//Button
	private JButton btnAdd;
	private JButton btnEdit;
	private JButton btnDelete;
	private JButton btnRefresh;
	private JButton btnLogout;
	
	
public adminFrameGui() {
	userDAO=new UserDAO();
	setSize(750,600);
	setTitle("Admin-Manager");
	setDefaultCloseOperation(EXIT_ON_CLOSE);
	setLocationRelativeTo(null);
	setResizable(false);
	setLayout(new BorderLayout(10,10));
	Components();
	load();
}

public void Components() {
//TOP PANEL
	JPanel topPanel=new JPanel();
	topPanel.setBackground(Color.white);
	topPanel.setBorder(BorderFactory.createEmptyBorder(10,0,20,0));
	//Title
	JLabel title=new JLabel("Quản lí tài khoản",SwingConstants.CENTER);
	title.setFont(new Font("Arial",Font.PLAIN,23));
	//Add
	topPanel.add(title,BorderLayout.NORTH);
//Button Panel
	JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
	btnPanel.setBackground(Color.white);
	//Edit btn
	btnAdd=createButton("ADD", Color.blue, Color.white);
	btnEdit=createButton("EDIT", Color.green, Color.black);
	btnDelete=createButton("DELETE", Color.red, Color.black);
	btnRefresh=createButton("REFRESH", Color.yellow, Color.black);
	btnLogout=createButton("LOGOUT", Color.gray,Color.white);
	//Add
	btnPanel.add(btnAdd);
	btnPanel.add(btnEdit);
	btnPanel.add(btnDelete);
	btnPanel.add(btnRefresh);
	btnPanel.add(btnLogout);
	topPanel.add(btnPanel,BorderLayout.CENTER);
	this.add(topPanel,BorderLayout.NORTH);
//--TABLE
	//table model
	tableModel=new DefaultTableModel(new Object[]{"ID","Họ và tên","Tài khoản","Mật khẩu"
			,"Giới tính","Quốc gia"},0) {
		@Override
		public boolean isCellEditable(int row, int column) {
			return false;
		}
	};
	//Table
	table=new JTable(tableModel);
	table.setFont(new Font("Arial",Font.PLAIN,15));
	table.setRowHeight(28);
	table.getTableHeader().setFont(new Font("Arial",Font.PLAIN,15));
	table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	//Scroll Pane
	scrollPane=new JScrollPane(table);
	scrollPane.setBorder(BorderFactory.createEmptyBorder(5,20,20,20));
	//add into frame
	this.add(scrollPane,BorderLayout.CENTER);
//--ADD event for buttons
	//btn add
	btnAdd.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			handleAdd();
		}
	});
	//btn edit
	btnEdit.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			handleEdit();
		}
	});
	btnDelete.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			handleDelete();
		}
	});
	
	
	//btn refresh
	btnRefresh.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			load();
		}
	});
	//btn Logout
	btnLogout.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			new FaceGUI().setVisible(true);
			dispose();
		}
	});
	
	
	
}



//Create button method
public JButton createButton(String text,Color bg,Color fg) {
	JButton btn=new JButton(text);
	btn.setBackground(bg);
	btn.setForeground(fg);
	btn.setPreferredSize(new Dimension(113,50));
	return btn;
}
private void load() {
	tableModel.setRowCount(0);
	ArrayList<User>users=userDAO.getAllUsers();
	if(users!=null) {
		for(User u:users) {
			tableModel.addRow(new Object[] {
					u.getId(),
					u.getName(),
					u.getAccount(),
					u.getPassword(),
					u.getGender(),
					u.getCountry()
			});
		}
	}
	
}
//handle ADD button
private void handleAdd() {
	JTextField tfname=new JTextField(20);
	JTextField tfaccount=new JTextField(20);
	JPasswordField tfpassword=new JPasswordField(20);
//gender panel
	JPanel genderPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
	//Radio button
	JRadioButton male=new JRadioButton("Nam");
	JRadioButton female=new JRadioButton("Nữ");
	//button group
	ButtonGroup btnGroup=new ButtonGroup();
	btnGroup.add(male);
	btnGroup.add(female);
	//add into panel
	genderPanel.add(male);
	genderPanel.add(female);
//country panel

	//country box
	JComboBox<String>countryBox=new JComboBox<String>(country);
	//add
	
	
	Object[]message= {"Họ và tên",tfname,
					 "Tài khoản",tfaccount,
					 "Mật khẩu",tfpassword,
					 "Giới tính",genderPanel,
					 "Quốc gia",countryBox
			};
	int option=JOptionPane.showConfirmDialog(this, message,"Thêm tài khoản mới",JOptionPane.OK_CANCEL_OPTION);
	if(option != JOptionPane.OK_OPTION) return;
	String name=tfname.getText().trim();
	String account=tfaccount.getText().trim();
	String pass=new String(tfpassword.getPassword());
	String gender="";
	if(male.isSelected()) {
		gender="Nam";
	}else if(female.isSelected()) {
		gender="Nữ";
	}
	String country=(String)countryBox.getSelectedItem();
	if(name.isEmpty()||account.isEmpty()||pass.isEmpty()) {
		JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin");
		return;
	}
	if(gender.isEmpty()||country.isEmpty()) {
		JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính và quốc gia của bạn");
		return;
	}
	//create User
	User newUser=new User(name,account,pass,gender,country);
	//verify user via userDao
	boolean checkRegister=userDAO.doRegister(newUser);
	if(checkRegister) {
		JOptionPane.showMessageDialog(this, "Thêm thành công");
		load();
		return;
	}else {
		JOptionPane.showMessageDialog(this, "Thêm không thành công có thể tài khoản này đã tồn tại");
	}
	
}
//--HANDLE EDIT
private void handleEdit() {
	int row =table.getSelectedRow();
	if(row==-1) {
		JOptionPane.showMessageDialog(this, "Vui lòng chọn tài khoản cần sửa");
		return;
	}
	int id=(int) tableModel.getValueAt(row, 0);
	String oldName=(String) tableModel.getValueAt(row, 1);
	String oldAccount=(String) tableModel.getValueAt(row, 2);
	String oldPass=(String) tableModel.getValueAt(row, 3);
	String oldGender=(String) tableModel.getValueAt(row, 4);
	String oldCountry=(String) tableModel.getValueAt(row, 5);
	
	JTextField tfname=new JTextField(oldName);
	JTextField tfaccount=new JTextField(oldAccount);
	JPasswordField tfpassword=new JPasswordField(oldPass);
//gender panel
	JPanel genderPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
	//Radio button
	JRadioButton male=new JRadioButton("Nam");
	JRadioButton female=new JRadioButton("Nữ");
	//button group
	ButtonGroup btnGroup=new ButtonGroup();
	btnGroup.add(male);
	btnGroup.add(female);
	if("Nam".equalsIgnoreCase(oldGender)) {
		male.setSelected(true);
	}else if("Nữ".equalsIgnoreCase(oldGender)) {
		female.setSelected(true);
	}
	//add into panel
	genderPanel.add(male);
	genderPanel.add(female);
//country box
	JComboBox<String>countryBox=new JComboBox<String>(country);
	countryBox.setSelectedItem(oldCountry);
	//message
	Object[]message= {
			"ID:"+id,
			"Họ và tên",tfname,
			"Tài khoản",tfaccount,
			"Mật khẩu",tfpassword,
			"Giới tính",genderPanel,
			"Quốc gia",countryBox
			};
	int option=JOptionPane.showConfirmDialog(this, message,"Cập nhật tài khoản",JOptionPane.OK_CANCEL_OPTION);
	if(option!=JOptionPane.OK_OPTION) return;
	String name=tfname.getText().trim();
	String account=tfaccount.getText().trim();
	String pass=new String(tfpassword.getPassword());
	String gender="";
	if(male.isSelected()) {
		gender="Nam";
	}else if(female.isSelected()) {
		gender="Nữ";
	}
	String country=(String)countryBox.getSelectedItem();
	if(name.isEmpty()||account.isEmpty()||pass.isEmpty()) {
		JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin");
		return;
	}
	if(gender.isEmpty()||country.isEmpty()) {
		JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính và quốc gia của bạn");
		return;
	}
	User updateUser=new User(id,name,account,pass,gender,country);
	boolean isUpdate=userDAO.update(updateUser);
	if(isUpdate) {
		JOptionPane.showMessageDialog(this, "Cập nhật thành công");
		load();
		return;
	}else {
		JOptionPane.showMessageDialog(this, "Cập nhật thất bại có thể tài khoản đã đã tồn tại");
	}
	
}
private void handleDelete() {
	int row=table.getSelectedRow();
	if(row==-1) {
		JOptionPane.showMessageDialog(this, "Vui lòng chọn tài khoản cần xóa ");
		return;
	}
	int id=(int) tableModel.getValueAt(row, 0);
	String account=(String) tableModel.getValueAt(row, 2);
	
	int comfirm=JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa tài khoản: "+account+" có id là: "
			+ id,"Xác nhận xóa",JOptionPane.YES_NO_OPTION);
	if(comfirm==JOptionPane.YES_OPTION) {
		if(userDAO.delete(id)) {
			JOptionPane.showMessageDialog(this, "Xóa thành công");
			load();
			return;
		}else JOptionPane.showConfirmDialog(this, "Xóa không thành công");
	}
}
public static void main(String[] args) {
	SwingUtilities.invokeLater(new Runnable() {
		
		@Override
		public void run() {
			new adminFrameGui().setVisible(true);
			
		}
	});
}


}
