package com;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ButtonGroup;
import java.awt.print.PrinterException;
import javax.swing.Timer;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PlanUI extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField militarypress;
	private JTextField deadlift;
	private JTextField benchpress;
	private JTextField backsquat;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField txtMpWeight;
	private JTextField txtMpReps;
	private JTextField txtDlWeight;
	private JTextField txtDlReps;
	private JTextField txtBpWeight;
	private JTextField txtBpReps;
	private JTextField txtSqWeight;
	private JTextField txtSqReps;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PlanUI frame = new PlanUI();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public PlanUI() {
		setTitle("531訓練法計算機"); //放標題
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 628, 775);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 128, 0));
		panel.setBounds(10, 10, 390, 54);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("531訓練法計算機");
		lblNewLabel.setBounds(137, 10, 330, 15);
		panel.add(lblNewLabel);
		
		JLabel lblTime = new JLabel("目前時間:");
		lblTime.setBounds(84, 29, 370, 15);
		panel.add(lblTime);
		Timer timer = new Timer(1000, new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
		        lblTime.setText("目前時間：" + time);
		    }
		});
		timer.start();
		
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(0, 128, 192));
		panel_1.setBounds(10, 66, 390, 162);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("肩推一下極限重量");
		lblNewLabel_1.setBounds(10, 10, 121, 15);
		panel_1.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("硬舉一下極限重量");
		lblNewLabel_1_1.setBounds(10, 38, 121, 15);
		panel_1.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("握推一下極限重量");
		lblNewLabel_1_1_1.setBounds(10, 63, 121, 15);
		panel_1.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("深蹲一下極限重量");
		lblNewLabel_1_1_1_1.setBounds(10, 88, 121, 15);
		panel_1.add(lblNewLabel_1_1_1_1);
		
		militarypress = new JTextField();
		militarypress.setBounds(119, 7, 96, 21);
		panel_1.add(militarypress);
		militarypress.setColumns(10);
		
		deadlift = new JTextField();
		deadlift.setColumns(10);
		deadlift.setBounds(119, 35, 96, 21);
		panel_1.add(deadlift);
		
		benchpress = new JTextField();
		benchpress.setColumns(10);
		benchpress.setBounds(119, 60, 96, 21);
		panel_1.add(benchpress);
		
		backsquat = new JTextField();
		backsquat.setColumns(10);
		backsquat.setBounds(119, 85, 96, 21);
		panel_1.add(backsquat);
		
		JLabel lblNewLabel_2 = new JLabel("單位:KG");
		lblNewLabel_2.setBounds(169, 115, 46, 15);
		panel_1.add(lblNewLabel_2);
		
		JRadioButton week1 = new JRadioButton("Week1");
		buttonGroup.add(week1);
		week1.setBounds(264, 6, 103, 23);
		panel_1.add(week1);
		
		JRadioButton week2 = new JRadioButton("Week2");
		buttonGroup.add(week2);
		week2.setBounds(264, 34, 103, 23);
		panel_1.add(week2);
		
		JRadioButton week3 = new JRadioButton("Week3");
		buttonGroup.add(week3);
		week3.setBounds(264, 59, 103, 23);
		panel_1.add(week3);
		
		JRadioButton week4 = new JRadioButton("Week4");
		buttonGroup.add(week4);
		week4.setBounds(264, 84, 103, 23);
		panel_1.add(week4);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(192, 192, 192));
		panel_2.setBounds(10, 230, 390, 500);
		contentPane.add(panel_2);
		panel_2.setLayout(null);
		

		
		JTextArea output = new JTextArea();
		output.setBounds(10, 43, 366, 447);
		panel_2.add(output);
		

		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(255, 128, 64));
		panel_3.setBounds(410, 10, 196, 54);
		contentPane.add(panel_3);
		panel_3.setLayout(null);
		
		JLabel lblNewLabel_3 = new JLabel("極限重量估算");
		lblNewLabel_3.setBounds(58, 10, 78, 15);
		panel_3.add(lblNewLabel_3);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBackground(new Color(0, 128, 192));
		panel_4.setBounds(410, 66, 196, 162);
		contentPane.add(panel_4);
		panel_4.setLayout(null);
		
		JLabel lblNewLabel_4 = new JLabel("重量");
		lblNewLabel_4.setBounds(60, 5, 46, 15);
		panel_4.add(lblNewLabel_4);
		
		JLabel lblNewLabel_4_1 = new JLabel("次數");
		lblNewLabel_4_1.setBounds(99, 5, 46, 15);
		panel_4.add(lblNewLabel_4_1);
		
		JLabel lblNewLabel_2_1 = new JLabel("紀錄最後一組   單位:KG");
		lblNewLabel_2_1.setBounds(10, 140, 153, 15);
		panel_4.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_5 = new JLabel("肩推");
		lblNewLabel_5.setBounds(10, 22, 46, 15);
		panel_4.add(lblNewLabel_5);
		
		JLabel lblNewLabel_5_1 = new JLabel("硬舉");
		lblNewLabel_5_1.setBounds(10, 50, 46, 15);
		panel_4.add(lblNewLabel_5_1);
		
		JLabel lblNewLabel_5_2 = new JLabel("握推");
		lblNewLabel_5_2.setBounds(10, 81, 46, 15);
		panel_4.add(lblNewLabel_5_2);
		
		JLabel lblNewLabel_5_2_1 = new JLabel("深蹲");
		lblNewLabel_5_2_1.setBounds(10, 110, 46, 15);
		panel_4.add(lblNewLabel_5_2_1);
		
		txtMpWeight = new JTextField();
		txtMpWeight.setBounds(60, 22, 33, 21);
		panel_4.add(txtMpWeight);
		txtMpWeight.setColumns(10);
		
		txtMpReps = new JTextField();
		txtMpReps.setColumns(10);
		txtMpReps.setBounds(99, 22, 33, 21);
		panel_4.add(txtMpReps);
		
		txtDlWeight = new JTextField();
		txtDlWeight.setColumns(10);
		txtDlWeight.setBounds(60, 50, 33, 21);
		panel_4.add(txtDlWeight);
		
		txtDlReps = new JTextField();
		txtDlReps.setColumns(10);
		txtDlReps.setBounds(99, 50, 33, 21);
		panel_4.add(txtDlReps);
		
		txtBpWeight = new JTextField();
		txtBpWeight.setColumns(10);
		txtBpWeight.setBounds(60, 81, 33, 21);
		panel_4.add(txtBpWeight);
		
		txtBpReps = new JTextField();
		txtBpReps.setColumns(10);
		txtBpReps.setBounds(99, 81, 33, 21);
		panel_4.add(txtBpReps);
		
		txtSqWeight = new JTextField();
		txtSqWeight.setColumns(10);
		txtSqWeight.setBounds(60, 110, 33, 21);
		panel_4.add(txtSqWeight);
		
		txtSqReps = new JTextField();
		txtSqReps.setColumns(10);
		txtSqReps.setBounds(99, 110, 33, 21);
		panel_4.add(txtSqReps);
		
		JPanel panel_5 = new JPanel();
		panel_5.setBackground(new Color(192, 192, 192));
		panel_5.setBounds(410, 230, 196, 500);
		contentPane.add(panel_5);
		panel_5.setLayout(null);
		
		
		
		JTextArea output2 = new JTextArea();
		output2.setBounds(10, 43, 176, 447);
		panel_5.add(output2);

		
		
		
		
		
		
		
		
		
		
		
		/*********************event*****************************/
		JButton btnNewButton = new JButton("計算");
		btnNewButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int week = 0;

				if (week1.isSelected()) {
				    week = 1;
				} else if (week2.isSelected()) {
				    week = 2;
				} else if (week3.isSelected()) {
				    week = 3;
				} else if (week4.isSelected()) {
				    week = 4;
				}

				if (week == 0) {
				    output.setText("請先選擇 訓練週次");
				} else {
					double mp = 0, dl = 0, bp = 0, sq = 0;

					try {
					    mp = Double.parseDouble(militarypress.getText().trim());
					    dl = Double.parseDouble(deadlift.getText().trim());
					    bp = Double.parseDouble(benchpress.getText().trim());
					    sq = Double.parseDouble(backsquat.getText().trim());
					} catch (Exception ex) {
					    output.setText("請輸入數字（公斤），不要空白或文字");
					    return;
					}

					// Training Max = 90% PR
					double mpTM = mp * 0.9;
					double dlTM = dl * 0.9;
					double bpTM = bp * 0.9;
					double sqTM = sq * 0.9;

					// 依週次決定百分比與次數
					double p1 = 0, p2 = 0, p3 = 0;
					String r1 = "", r2 = "", r3 = "";

					if (week == 1) {
					    p1 = 0.65; p2 = 0.75; p3 = 0.85;
					    r1 = "5";  r2 = "5";  r3 = "5+盡可能做";
					} else if (week == 2) {
					    p1 = 0.70; p2 = 0.80; p3 = 0.90;
					    r1 = "3";  r2 = "3";  r3 = "3+盡可能做";
					} else if (week == 3) {
					    p1 = 0.75; p2 = 0.85; p3 = 0.95;
					    r1 = "5";  r2 = "3";  r3 = "1+盡可能做";
					} else { // week == 4
					    p1 = 0.40; p2 = 0.50; p3 = 0.60;
					    r1 = "5";  r2 = "5";  r3 = "5";
					}

					// 輸出
					output.setText("");   // 重新計算時 先清除前次畫面
					output.append("訓練計畫 Week " + week + "\n");
					output.append("TM = 90% PR\n\n");

					// 肩推
					output.append("肩推\n");
					output.append((int)(p1*100) + "% x " + r1 + " = " + String.format("%.1f", mpTM * p1) + " kg\n");
					output.append((int)(p2*100) + "% x " + r2 + " = " + String.format("%.1f", mpTM * p2) + " kg\n");
					output.append((int)(p3*100) + "% x " + r3 + " = " + String.format("%.1f", mpTM * p3) + " kg\n\n");

					// 硬舉
					output.append("硬舉\n");
					output.append((int)(p1*100) + "% x " + r1 + " = " + String.format("%.1f", dlTM * p1) + " kg\n");
					output.append((int)(p2*100) + "% x " + r2 + " = " + String.format("%.1f", dlTM * p2) + " kg\n");
					output.append((int)(p3*100) + "% x " + r3 + " = " + String.format("%.1f", dlTM * p3) + " kg\n\n");

					// 握推
					output.append("握推\n");
					output.append((int)(p1*100) + "% x " + r1 + " = " + String.format("%.1f", bpTM * p1) + " kg\n");
					output.append((int)(p2*100) + "% x " + r2 + " = " + String.format("%.1f", bpTM * p2) + " kg\n");
					output.append((int)(p3*100) + "% x " + r3 + " = " + String.format("%.1f", bpTM * p3) + " kg\n\n");

					// 深蹲
					output.append("深蹲\n");
					output.append((int)(p1*100) + "% x " + r1 + " = " + String.format("%.1f", sqTM * p1) + " kg\n");
					output.append((int)(p2*100) + "% x " + r2 + " = " + String.format("%.1f", sqTM * p2) + " kg\n");
					output.append((int)(p3*100) + "% x " + r3 + " = " + String.format("%.1f", sqTM * p3) + " kg\n");
				}
			}
		});
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton.setBounds(10, 10, 85, 23);
		panel_2.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("清除");
		btnNewButton_1.addActionListener(e -> {
		    militarypress.setText("");
		    deadlift.setText("");
		    benchpress.setText("");
		    backsquat.setText("");
		    output.setText("");
		    buttonGroup.clearSelection();
		});
		
		
		
		btnNewButton_1.setBounds(101, 10, 85, 23);
		panel_2.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("列印");
		btnNewButton_1_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				try {
						output.print();
				} catch (PrinterException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}

			}
		});
		btnNewButton_1_1.setBounds(196, 10, 85, 23);
		panel_2.add(btnNewButton_1_1);
		
		JButton btnNewButton_1_2 = new JButton("關閉");
		btnNewButton_1_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				System.exit(0);
			}
		});
		btnNewButton_1_2.setBounds(291, 10, 85, 23);
		panel_2.add(btnNewButton_1_2);
		
		
		/////////////////////計算最大重量////////////////////////////////
		JButton btnNewButton_2 = new JButton("計算");
		btnNewButton_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 output2.setText("");
				 try {  // ===== 肩推 =====
			            double weight = Double.parseDouble(txtMpWeight.getText().trim());
			            int reps = Integer.parseInt(txtMpReps.getText().trim());

			            double pr = weight * (1 + reps / 30.0);

			            output2.append("肩推 回推 PR 約為：" + String.format("%.1f", pr) + " kg\n");
			            // ===== 硬舉 =====
			            double dlW = Double.parseDouble(txtDlWeight.getText().trim());
			            int dlR = Integer.parseInt(txtDlReps.getText().trim());
			            double dlPR = dlW * (1 + dlR / 30.0);
			            output2.append("硬舉 回推 PR 約為：" 
			                    + String.format("%.1f", dlPR) + " kg\n");

			            // ===== 握推 =====
			            double bpW = Double.parseDouble(txtBpWeight.getText().trim());
			            int bpR = Integer.parseInt(txtBpReps.getText().trim());
			            double bpPR = bpW * (1 + bpR / 30.0);
			            output2.append("握推 回推 PR 約為：" 
			                    + String.format("%.1f", bpPR) + " kg\n");

			            // ===== 深蹲 =====
			            double sqW = Double.parseDouble(txtSqWeight.getText().trim());
			            int sqR = Integer.parseInt(txtSqReps.getText().trim());
			            double sqPR = sqW * (1 + sqR / 30.0);
			            output2.append("深蹲 回推 PR 約為：" 
			                    + String.format("%.1f", sqPR) + " kg\n");
			          } catch (Exception ex) {
			            output2.setText("請正確輸入重量與次數");
				
			            }
				
			}
		});
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		
		
		
		
		btnNewButton_2.setBounds(10, 10, 73, 23);
		panel_5.add(btnNewButton_2);
		
		JButton btnNewButton_2_1 = new JButton("清除");
		btnNewButton_2_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				// 清空 PR 區四個動作的重量與次數
		        txtMpWeight.setText("");
		        txtMpReps.setText("");

		        txtDlWeight.setText("");
		        txtDlReps.setText("");

		        txtBpWeight.setText("");
		        txtBpReps.setText("");

		        txtSqWeight.setText("");
		        txtSqReps.setText("");

		        // 清空 PR 輸出結果
		        output2.setText("");
				
				
			}
		});
		btnNewButton_2_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_2_1.setBounds(93, 10, 70, 23);
		panel_5.add(btnNewButton_2_1);
		
	}
}
	
