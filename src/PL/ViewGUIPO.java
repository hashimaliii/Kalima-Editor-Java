package PL;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

import BLL.iBO;
import DTO.FileDTO;
import DTO.SearchDTO;

public class ViewGUIPO implements iViewGUIPO {
    private iBO bo;
    private String labelText = "";
    private FileDTO file;
    private int index = 0;
    private JScrollPane mainScrollPane = null, fileScrollPane = null, transScrollPane = null;
    private JTable table;
    private JFrame mainFrame, fileFrame, transFrame;
    private JPanel mainPanel;
    private JTextArea fileTextArea,transTextArea, title;
    private JLabel label;
    private JButton createFileButton, importFileButton, saveFileButton, deleteFileButton, openListFileButton, transliterateFileButton, nextButton, prevButton, searchWordButton;

    private String name;
    private int id;

    public ViewGUIPO(iBO bo) {
        this.bo = bo;
        initializeComponents();
        setupUI();
        addActionListeners();
        mainFrame.setVisible(true);
        fileFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                transFrame.dispose();
            }
        });
    }

    public void initializeComponents() {
    	mainFrame = new JFrame("Kalima Editor");
    	fileFrame = new JFrame("File");
    	transFrame = new JFrame("Transliteration");
    	mainPanel = new JPanel(new GridBagLayout());
    	fileTextArea = new JTextArea();
    	transTextArea = new JTextArea();
        title = new JTextArea();
        label = new JLabel();
        
        fileScrollPane = new JScrollPane();

        createFileButton = new JButton("Create New File");
        importFileButton = new JButton("Import File");
        saveFileButton = new JButton("Save File");
        deleteFileButton = new JButton("Delete File");
        openListFileButton = new JButton("View All Files");
        transliterateFileButton = new JButton("Transliterate");
        nextButton = new JButton("Next");
        prevButton = new JButton("Previous");
        searchWordButton = new JButton("Search Word");

        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 600);
        mainFrame.setLocationRelativeTo(null);
        
        fileFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fileFrame.setSize(800, 600);
        fileFrame.setLocationRelativeTo(null);
        
        transFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        transFrame.setSize(800, 600);
        transFrame.setLocationRelativeTo(null);
    }

    public void setupUI() {
        mainFrame.setLayout(new BorderLayout());
        mainFrame.add(mainPanel, BorderLayout.NORTH);
        
        fileFrame.setLayout(new BorderLayout());
        
        JPanel topButtonPanel = new JPanel(new FlowLayout());
        topButtonPanel.add(saveFileButton);
        topButtonPanel.add(deleteFileButton);
        topButtonPanel.add(transliterateFileButton);
        
        fileTextArea = new JTextArea(10, 40);
        fileTextArea.setLineWrap(true);
        fileTextArea.setWrapStyleWord(true);
        fileScrollPane = new JScrollPane(fileTextArea);
        
        transTextArea = new JTextArea(40, 40);
        transTextArea.setLineWrap(true);
        transTextArea.setWrapStyleWord(true);
        transScrollPane = new JScrollPane(transTextArea);

        JPanel labelAndNavPanel = new JPanel();
        labelAndNavPanel.setLayout(new BorderLayout());
        labelAndNavPanel.add(label, BorderLayout.NORTH);

        JPanel navPanel = new JPanel(new FlowLayout());
        navPanel.add(prevButton);
        navPanel.add(nextButton);
        labelAndNavPanel.add(navPanel, BorderLayout.SOUTH);

        fileFrame.add(topButtonPanel, BorderLayout.NORTH);
        fileFrame.add(fileScrollPane, BorderLayout.CENTER);
        fileFrame.add(labelAndNavPanel, BorderLayout.SOUTH);

        transFrame.setLayout(new BorderLayout());
        transFrame.add(transScrollPane, BorderLayout.NORTH);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; mainPanel.add(createFileButton, gbc);
        gbc.gridx = 1; mainPanel.add(importFileButton, gbc);
        gbc.gridx = 2; mainPanel.add(openListFileButton, gbc);
        gbc.gridx = 3; mainPanel.add(searchWordButton, gbc);
    }

    public void addActionListeners() {
        createFileButton.addActionListener(e -> createFile());
        importFileButton.addActionListener(e -> importFile());
        saveFileButton.addActionListener(e -> saveFile());
        deleteFileButton.addActionListener(e -> deleteFile());
        openListFileButton.addActionListener(e -> openFileList());
        transliterateFileButton.addActionListener(e -> openTransliteration());
        nextButton.addActionListener(e -> viewNextPage());
        prevButton.addActionListener(e -> viewPrevPage());
        searchWordButton.addActionListener(e -> this.searchWord());
    }

    public void createFile() {
        String nameOfFile = JOptionPane.showInputDialog("Enter File Name: ");
        String content = JOptionPane.showInputDialog("Enter File Content: ");
        if (nameOfFile != null && content != null) {
            boolean result = bo.createFile(nameOfFile, content);
            if(result)
            {
                openFileList();
            }
            showMessage(result ? "File created successfully!" : "File creation failed.");
        }
    }

    public void importFile() {
        boolean result = bo.importFiles();
        if(result)
        {
            openFileList();
        }
        showMessage(result ? "Files imported successfully!" : "File import failed.");
    }

    public void saveFile() {
        int file_id = id;
        int page_number = 1;
        name = title.getText();
        boolean result = bo.updateFile(file_id, page_number, name, fileTextArea.getText());
        showMessage(result ? "File saved successfully!" : "File save failed.");
    }
    
    public void searchWord() {
        String word = JOptionPane.showInputDialog("Enter Word: ");
        List<SearchDTO> foundWords = bo.searchWord(word);
        
        if (foundWords == null || foundWords.isEmpty()) {
            showMessage("No results found for: " + word);
        } else {
            showSearchResults(foundWords);
        }
    }

    private void showSearchResults(List<SearchDTO> searchResults) {
        JFrame resultsFrame = new JFrame("Search Results");
        resultsFrame.setSize(600, 400);
        resultsFrame.setLocationRelativeTo(null);

        int pageSize = 0;
        int nameSize = 0;
        
        String[] columnNames = {"ID", "Name", "Page No", "Prefix/Postfix"}; // Include ID in column names
        Object[][] rows = new Object[searchResults.size()][columnNames.length];
        
        for (int i = 0; i < searchResults.size(); i++) {
            SearchDTO dto = searchResults.get(i);
            rows[i][0] = dto.getid();
            rows[i][1] = dto.getname();
            if (nameSize < dto.getname().length()) {
            	nameSize = dto.getname().length();
            }
            rows[i][2] = dto.getPageNo();
            if (pageSize < (dto.getPageNo() + "").length()) {
            	pageSize = (dto.getPageNo() + "").length();
            }
            rows[i][3] = dto.getPrefixPostfix();
        }
        
        JTable resultsTable = new JTable(rows, columnNames) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        if (pageSize < 60) {
        	pageSize = 60;
        }
        if (nameSize < 100) {
        	nameSize = 100;
        }

        resultsTable.getColumnModel().getColumn(0).setMinWidth(0);
        resultsTable.getColumnModel().getColumn(0).setMaxWidth(0);
        resultsTable.getColumnModel().getColumn(0).setPreferredWidth(0);

        resultsTable.getColumnModel().getColumn(1).setPreferredWidth(nameSize);
        resultsTable.getColumnModel().getColumn(1).setMaxWidth(nameSize * 2);
        resultsTable.getColumnModel().getColumn(2).setPreferredWidth(pageSize);
        resultsTable.getColumnModel().getColumn(2).setMaxWidth(pageSize * 2);
        resultsTable.getColumnModel().getColumn(3).setPreferredWidth(200);

        JScrollPane scrollPane = new JScrollPane(resultsTable);
        resultsFrame.add(scrollPane);
        
        resultsFrame.setVisible(true);
    }

    public void deleteFile() {
        boolean result = bo.deleteFile(id);
        openFileList();
        fileFrame.dispose();
        showMessage(result ? "File deleted successfully!" : "File deletion failed.");
    }

    public void openFileList() {
        List<FileDTO> files = bo.getFiles();
        if (files == null || files.isEmpty()) {
            showMessage("Files not found");
            return;
        }

        if (mainScrollPane != null) {
        	mainFrame.remove(mainScrollPane);
        }

        String[] columnNames = {"ID", "NAME", "DATE CREATED", "DATE MODIFIED"};
        Object[][] rows = new Object[files.size()][columnNames.length];
        for (int i = 0; i < files.size(); i++) {
            rows[i][0] = files.get(i).getId();
            rows[i][1] = files.get(i).getName();
            rows[i][2] = files.get(i).getCreatedDate();
            rows[i][3] = files.get(i).getModifiedDate();
        }

        table = new JTable(rows, columnNames) {
            private static final long serialVersionUID = 1;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        

        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);
        table.getColumnModel().getColumn(0).setPreferredWidth(0);
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {
                    JTable target = (JTable) e.getSource();
                    int row = target.getSelectedRow();                    
                    String st_id = target.getModel().getValueAt(row, 0).toString();
                    id = Integer.parseInt(st_id);
                    name = target.getValueAt(row, 0).toString();
                    
			        file = bo.getFile(id);
			        if(file != null) {
			        	fileFrame.setVisible(true);
			        	fileTextArea.setText(file.getPages().get(index).getContent());
			        	labelText = "Page: " + ++index + " out of " + file.getPages().size();
			        	index--;
			        	label.setText(labelText);
					}
					else {
					}
                }
            }
        });

        TableColumnModel columnModel = table.getColumnModel();
        TableColumn column = columnModel.getColumn(0);
        column.setPreferredWidth(50);
        column = columnModel.getColumn(1);
        column.setPreferredWidth(200);

        mainScrollPane = new JScrollPane(table);
        mainFrame.add(mainScrollPane, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }
    
    
    public void openTransliteration() {
    	transFrame.setVisible(true);
    	transTextArea.setText(file.getPages().get(index).gettPage().getContent());
    }


    public void viewNextPage() {
		if(index + 1< file.getPages().size()){
			index++;
			fileTextArea.setText(file.getPages().get(index).getContent());
        	labelText = "Page: " + ++index + " out of " + file.getPages().size();
        	index--;
        	label.setText(labelText);
		}
	}

    public void viewPrevPage() {
		if(index - 1 >= 0 && index - 1< file.getPages().size()){
			index--;
			fileTextArea.setText(file.getPages().get(index).getContent());
        	labelText = "Page: " + ++index + " out of " + file.getPages().size();
        	index--;
        	label.setText(labelText);
		}
	}

	public void showMessage(String message) {
        JOptionPane.showMessageDialog(mainFrame, message);
    }
}