package PL;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

import BLL.iKalimaEditorBO;
import DTO.FileDTO;

public class ViewGUIPO implements iViewGUIPO {
	iKalimaEditorBO kalimaEditorBO;

	JScrollPane scrollPane = null;
	JTable table;
	JDialog dialogueBox;
	JFrame frame;
	JPanel panel;
	JTextArea textArea, title;
	JLabel label;
	JButton createFileButton, importFileButton, saveFileButton, deleteFileButton, openListFileButton, submitOpenFileButton;
	
	String name;
	int id;
	public ViewGUIPO(iKalimaEditorBO kalimaEditorBO) {
		this.kalimaEditorBO = kalimaEditorBO;

		createFileButton = new JButton("Create New File");
		importFileButton = new JButton("Import File");
		saveFileButton = new JButton("Save File");
		deleteFileButton = new JButton("Delete File");
		openListFileButton = new JButton("View All Files");
		submitOpenFileButton = new JButton("Submit");
		frame = new JFrame("Kalima Editor");
		panel = new JPanel();
		textArea = new JTextArea();
		label = new JLabel();
		dialogueBox = new JDialog();
		table = new JTable();
		title = new JTextArea();
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		dialogueBox.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		createFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				String nameOfFile = JOptionPane.showInputDialog("Enter File Name: ");
				String content = JOptionPane.showInputDialog("Enter File Content: ");
				boolean result = kalimaEditorBO.createFile(nameOfFile, content);
			}
		});

		importFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				List<FileDTO> files = BrowseFiles.browseFiles();
				
				for (FileDTO file: files) {

					String nameOfFile = file.getName();
					String content = file.getContent();
					boolean result = kalimaEditorBO.createFile(nameOfFile, content);
				}
			}
		});

		saveFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				System.out.print(textArea.getText());
				boolean result = kalimaEditorBO.updateFile(id, name, textArea.getText());
			}
		});

		deleteFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				boolean result = kalimaEditorBO.deleteFile(id);
			}
		});
		
		openListFileButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				List<FileDTO> files = kalimaEditorBO.getfile("");
				if(files == null) {
					label.setText("File not found");
					dialogueBox.add(label);
					dialogueBox.setVisible(true);
					dialogueBox.setBounds(20, 20, 50, 60);
				}
				else {
					if(scrollPane != null) {
						frame.remove(scrollPane);
;					}

					frame.remove(textArea);
					frame.remove(title);
					String columnName[] = {"ID", "NAME"};
					Object[][] rows = {};
					for(int i = 0; i < files.size(); ++i) {
						rows = addRow(rows, columnName, new Object[] {files.get(i).getId(), files.get(i).getName()});
					}
					table = new JTable(rows, columnName) {
						private static final long serialVersionUID = 1L;

					@Override
			            public boolean isCellEditable(int row, int column) {
		                return false; // Disable cell editing
		            }};
		            
		            table.addMouseListener(new MouseAdapter() {
		                public void mouseClicked(MouseEvent e) {
		                    if (e.getClickCount() == 1) {
		                        JTable target = (JTable) e.getSource();
		                        int row = target.getSelectedRow();
		                        
		                        String st_id = target.getModel().getValueAt(row, 0).toString();
		                        id = Integer.parseInt(st_id);
		                        name = target.getValueAt(row, 0).toString();
		                        
		    			        List<FileDTO> files = new ArrayList<>();
		    			        files = kalimaEditorBO.getfile(st_id);
		    			        if(files == null) {
		    						label.setText("File not found");
		    						dialogueBox.add(label);
		    						dialogueBox.setVisible(true);
		    						dialogueBox.setBounds(20, 20, 50, 60);
		    					}
		    					else {
		    						
		    						frame.remove(scrollPane);
		    						frame.remove(textArea);
		    						frame.remove(label);
		    						frame.add(title);
		    						frame.add(textArea);
		    						title.setText(name);

		    						textArea.setText(files.get(0).getContent());
		    						System.out.print(files.get(0).getContent());
		    						title.setPreferredSize(new Dimension(280, 20));
		    						textArea.setPreferredSize(new Dimension(610, 680));
		    						textArea.setLineWrap(true);
		    						textArea.setWrapStyleWord(true);
		    						frame.remove(submitOpenFileButton);
		    					}
		                    }
		                }
		            });
					scrollPane = new JScrollPane(table);
					frame.add(scrollPane);
					TableColumnModel columnModel = table.getColumnModel();
			        TableColumn idColumn = columnModel.getColumn(0); // Column at index 0 is the "ID" column
			        columnModel.removeColumn(idColumn);
			        table.setFocusable(true);
			        table.requestFocus();
				}
			}
		});
		
		
		
		
		
		/*private static Object[][] addRow( Object[][] rows, String[] columnName, Object[] objects)
		{ 

				Object[][] newData = new Object[rows.length + 1][columnName.length];

				for (int i = 0; i < rows.length; i++) {
				newData[i] = rows[i];
				}
				newData[rows.length] = objects;
				return newData;
		}*/

		
		frame.add(createFileButton);
		frame.add(importFileButton);
		frame.add(saveFileButton);
		frame.add(deleteFileButton);
		frame.add(openListFileButton);
		panel.add(label);
		frame.setLayout(new FlowLayout());
		frame.setSize(800, 800);
		frame.setVisible(true);
	}
	protected Object[][] addRow(Object[][] rows, String[] columnName, Object[] objects) {
		Object[][] newData = new Object[rows.length + 1][columnName.length];

		for (int i = 0; i < rows.length; i++) {
		newData[i] = rows[i];
		}
		newData[rows.length] = objects;
		return newData;
	}
}
