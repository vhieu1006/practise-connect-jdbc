package Gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import DAO.UserDAO;
import entity.User;


public class FaceGUI extends JFrame {
	private Font titleFont=new Font("Arial",Font.BOLD,25);
	private Font titlePanel=new Font("Arial",Font.BOLD,23);
	private UserDAO userDAO;
	
public FaceGUI() {
	userDAO=new UserDAO();
	setTitle("Facebook");
	setSize(450,600);
	setDefaultCloseOperation(EXIT_ON_CLOSE);
	setLocationRelativeTo(null);
	setResizable(false);
	ImageIcon icon=new ImageIcon("faceLogo.jpg");
	setIconImage(icon.getImage());
	addComponents();
	
}
public void addComponents() {
//---TOP TITLE --
	JLabel topTitle=new JLabel("Facebook",SwingConstants.CENTER);
	topTitle.setFont(titleFont);
	topTitle.setForeground(Color.blue);
	//TABBED PANED divide into tabs
	JTabbedPane tabbedPane=new JTabbedPane();
	//Add tab login
	tabbedPane.add("Đăng nhập",createLogin());
	//Add tab register
	tabbedPane.add("Đăng kí",createRegister());
	//Add manage window
	tabbedPane.add("Quản lí tài khoản",createManagerWindow());
	//add into frame
	this.add(topTitle,BorderLayout.NORTH);
	this.add(tabbedPane,BorderLayout.CENTER);
	
	
}

private JPanel createLogin() {
//---LOGIN PANEL---
	JPanel loginPanel=new JPanel(new GridLayout(5,1,10,10));
	loginPanel.setBorder(BorderFactory.createEmptyBorder(5,40,5,40));
	loginPanel.setBackground(Color.WHITE);
//Title lable
	JLabel loginTitle=new JLabel("Đăng nhập",SwingConstants.CENTER);
	loginTitle.setFont(titlePanel);
	loginTitle.setForeground(Color.blue);
	//Add into panel
	loginPanel.add(loginTitle);
//Text field(account,pass word) 
	JTextField tfaccount=new JTextField(15);
	tfaccount.setBorder(BorderFactory.createTitledBorder("Tài khoản"));
	JPasswordField tfpassWord=new JPasswordField(20);
	tfpassWord.setBorder(BorderFactory.createTitledBorder("Mật khẩu"));
	//Add into panel
	loginPanel.add(tfaccount);
	loginPanel.add(tfpassWord);
//Login button
	JButton btnLogin=new JButton("Đăng nhập");
	btnLogin.setBackground(Color.blue);
	btnLogin.setForeground(Color.white);
	//Add event for login button
	btnLogin.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			String account=tfaccount.getText().trim();
			String pass=new String(tfpassWord.getPassword());
			if(account.isEmpty()|| pass.isEmpty()) {
				JOptionPane.showMessageDialog(loginPanel,"Vui lòng nhập đầy đủ thông tin tài khoản hoặc mật khẩu");
				return;
			}
			User user=new User(account,pass);
			boolean checkLogin=userDAO.checkLogin(user);
			if(checkLogin) {
				JOptionPane.showMessageDialog(loginPanel, "Đăng nhập thành công");
				return;
			}else {
				JOptionPane.showMessageDialog(loginPanel, "Đăng nhập không thành công có thể sai tk hoặc mật khẩu");
			}
		}
	});
	//Add into panel
	loginPanel.add(btnLogin);
	return loginPanel;
}


private JPanel createRegister() {
//--REGISTER PANEL--
	JPanel registerPanel=new JPanel(new GridLayout(8,1,10,10));
	registerPanel.setBorder(BorderFactory.createEmptyBorder(5,40,5,40));
	registerPanel.setBackground(Color.WHITE);
//--Register Title--
	JLabel title=new JLabel("Đăng kí",SwingConstants.CENTER);
	title.setFont(titlePanel);
	title.setForeground(Color.blue);
	//add
	registerPanel.add(title);
//--Text filed(name,account,pass)--
	JTextField tfname=new JTextField(15);
	tfname.setBorder(BorderFactory.createTitledBorder("Họ và Tên"));
	JTextField tfaccount=new JTextField(15);
	tfaccount.setBorder(BorderFactory.createTitledBorder("Tài khoản"));
	JPasswordField tfpassWord=new JPasswordField(20);
	tfpassWord.setBorder(BorderFactory.createTitledBorder("Mật khẩu"));
	//Add into register panel
	registerPanel.add(tfname);
	registerPanel.add(tfaccount);
	registerPanel.add(tfpassWord);
//--Country Box--
	//Country panel
	JPanel countryPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
	countryPanel.setBackground(Color.WHITE);
	//label
	JLabel lblcountry=new JLabel("Quốc gia");
	//Country
	String[]country= {"Việt Nam","Indonesia","Thái Lan","Singapo","Mỹ","Anh","Đức","Pháp","Nhật Bản"};
	//Country box
	JComboBox<String>countryBox=new JComboBox<String>(country);
	//Add into country panel
	countryPanel.add(lblcountry);
	countryPanel.add(countryBox);
	//Add into register panel
	registerPanel.add(countryPanel);
//--Gender--
	//Gender panel
	JPanel genderPanel=new JPanel(new FlowLayout(FlowLayout.LEFT));
	genderPanel.setBackground(Color.white);
	//Gender lable
	JLabel lblgender=new JLabel("Giới tính");
	//JRadio
	JRadioButton male=new JRadioButton("Nam");
	JRadioButton female=new JRadioButton("Nữ");
	//Button Group
	ButtonGroup btnGroup=new ButtonGroup();
	btnGroup.add(male);
	btnGroup.add(female);
	//Add into panel
	genderPanel.add(lblgender);
	genderPanel.add(male);
	genderPanel.add(female);
	registerPanel.add(genderPanel);
//--Register button--
	JButton btnRegister=new JButton("Đăng kí");
	btnRegister.setBackground(Color.green);
	//Add into register panel
	registerPanel.add(btnRegister);
//add event for btn register
	btnRegister.addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			String name=tfname.getText().trim();
			String account=tfaccount.getText().trim();
			String pass=new String(tfpassWord.getPassword());
			//Gender
			String gender="";
			if(male.isSelected()) {
				gender="Nam";
			}else if(female.isSelected()) {
				gender="Nữ";
			}
			//country
			String country=(String)countryBox.getSelectedItem();
			if(name.isEmpty()||account.isEmpty()||pass.isEmpty()) {
				JOptionPane.showMessageDialog(registerPanel, "Vui lòng điền đầy đủ thông tin");
				return;
			}
			if(gender.isEmpty()||country.isEmpty()) {
				JOptionPane.showMessageDialog(registerPanel, "Vui lòng chọn giới tính và quốc gia của bạn");
				return;
			}
			//create User
			User newUser=new User(name,account,pass,gender,country);
			//verify user via userDao
			boolean checkRegister=userDAO.doRegister(newUser);
			if(checkRegister) {
				JOptionPane.showMessageDialog(registerPanel, "Đăng kí thành công");
				return;
			}else {
				JOptionPane.showMessageDialog(registerPanel, "Đăng kí không thành công có thể tài khoản này đã tồn tại");
			}
			
		}
	});
	
	return registerPanel;
}
//Create a window for manager
private JPanel createManagerWindow() {
	JPanel mainPanel=new JPanel(new BorderLayout(0,10));
	mainPanel.setBorder(BorderFactory.createEmptyBorder(30,20,30,30));
	//Title
	JLabel title=new JLabel("Vào cửa sổ dành cho người quản lí",SwingConstants.CENTER);
//button panel
	JPanel btnPanel=new JPanel(new FlowLayout(FlowLayout.CENTER));
	//button
	JButton btn=new JButton("Vào hệ thống quản lí");
	btn.setPreferredSize(new Dimension(200,40));
	//add
	btnPanel.add(btn);
	btn.addActionListener(new ActionListener() {
		 
		@Override
		public void actionPerformed(ActionEvent e) {
			new adminFrameGui().setVisible(true);
			dispose();
		}
	});
	mainPanel.add(title,BorderLayout.NORTH);
	mainPanel.add(btnPanel,BorderLayout.CENTER);
	return mainPanel;
}

}
