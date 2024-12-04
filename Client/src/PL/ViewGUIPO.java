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
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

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

import Common.FileDTO;
import Common.PageDTO;
import Common.SearchDTO;
import Common.iBO;
import Common.iViewGUIPO;

public class ViewGUIPO extends UnicastRemoteObject implements iViewGUIPO {
    private iBO bo;
    private String labelText = "";
    private FileDTO file;
    private int index = 0;
    private JScrollPane mainScrollPane = null, fileScrollPane = null, transScrollPane = null;
    private JTable table, statsTable;
    private JFrame mainFrame, fileFrame, transFrame, statsFrame, analyticsFrame;
    private JPanel mainPanel;
    private JTextArea fileTextArea,transTextArea, title;
    private JLabel label;
    private JButton createFileButton, importFileButton, saveFileButton, deleteFileButton, openListFileButton, transliterateFileButton, nextButton, prevButton, searchWordButton, extractLemmasButton, extractPOSTagsButton, extractRootsButton, stemTextButton, segmentTextButton, pkPklButton, tfIdfButton;

    private String name, allDocContent;
    private int id;
    
    private Thread browseThread, saveThread;

    public ViewGUIPO(iBO bo)  throws RemoteException {
        this.bo = bo;
        initializeComponents();
        setupUI();
        addActionListeners();
        mainFrame.setVisible(true);
        mainFrame.addWindowListener(new WindowAdapter() {
        	@Override
            public void windowClosing(WindowEvent e) {
        		fileFrame.dispose();
        		if(browseThread != null) {
        			try {
						browseThread.join(60000);
					} catch (InterruptedException e1) {
						e1.printStackTrace();
					}
        		}
            }      	
        });
        fileFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                transFrame.dispose();
                statsFrame.dispose();
                analyticsFrame.dispose();
            }
        });
    }

    public void initializeComponents() {
    	mainFrame = new JFrame("Kalima Editor");
    	fileFrame = new JFrame("File");
    	transFrame = new JFrame("Transliteration");
    	statsFrame = new JFrame("Statistical Measures");
    	analyticsFrame = new JFrame("Analytical Measures");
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
        extractLemmasButton = new JButton("Extract Lemmas");
        extractPOSTagsButton = new JButton("Extract POS Tags");
        extractRootsButton = new JButton("Extract Roots");
        stemTextButton = new JButton("Stem Text");
        segmentTextButton = new JButton("Segment Text");
        pkPklButton = new JButton("PK-PKL");
        tfIdfButton = new JButton("TF-IDF");
        
        extractLemmasButton.setVisible(false);
        extractPOSTagsButton.setVisible(false);
        extractRootsButton.setVisible(false);
        stemTextButton.setVisible(false);
        segmentTextButton.setVisible(false);
        pkPklButton.setVisible(false);
        tfIdfButton.setVisible(false);
        
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(800, 600);
        mainFrame.setLocationRelativeTo(null);
        
        fileFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        fileFrame.setSize(800, 600);
        fileFrame.setLocationRelativeTo(null);
        
        transFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        transFrame.setSize(800, 600);
        transFrame.setLocationRelativeTo(null);
        
        analyticsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        analyticsFrame.setSize(800, 600);
        analyticsFrame.setLocationRelativeTo(null);
        
        statsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        statsFrame.setSize(800, 600);
        statsFrame.setLocationRelativeTo(null);
    }

    public void setupUI() {
        mainFrame.setLayout(new BorderLayout());
        mainFrame.add(mainPanel, BorderLayout.NORTH);
        
        fileFrame.setLayout(new BorderLayout());
        
        JPanel topButtonPanel = new JPanel(new FlowLayout());
        topButtonPanel.add(saveFileButton);
        topButtonPanel.add(deleteFileButton);
        topButtonPanel.add(transliterateFileButton);
        topButtonPanel.add(tfIdfButton);
        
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
        gbc.gridx = 4; mainPanel.add(extractLemmasButton, gbc);
        gbc.gridx = 5; mainPanel.add(extractPOSTagsButton, gbc);
        gbc.gridx = 6; mainPanel.add(extractRootsButton, gbc);
        gbc.gridx = 7; mainPanel.add(stemTextButton, gbc);
        gbc.gridx = 8; mainPanel.add(segmentTextButton, gbc);
        gbc.gridx = 9; mainPanel.add(pkPklButton, gbc);
        //gbc.gridx = 10; mainPanel.add(tfIdfButton, gbc);
    }

    public void addActionListeners() {
        createFileButton.addActionListener(e -> {
			try {
				createFile();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        importFileButton.addActionListener(e -> {
			try {
				importFile();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        saveFileButton.addActionListener(e -> {
			try {
				saveFile();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        deleteFileButton.addActionListener(e -> {
			try {
				deleteFile();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        openListFileButton.addActionListener(e -> {
			try {
				openFileList();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        transliterateFileButton.addActionListener(e -> {
			try {
				openTransliteration();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        nextButton.addActionListener(e -> {
			try {
				viewNextPage();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        prevButton.addActionListener(e -> {
			try {
				viewPrevPage();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        searchWordButton.addActionListener(e -> {
			try {
				this.searchWord();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        extractLemmasButton.addActionListener(e -> {try {
			extractLemmas();
		} catch (RemoteException e1) {
			e1.printStackTrace();
		}});
        extractPOSTagsButton.addActionListener(e ->{try {
			extractPOSTags();
		} catch (RemoteException e1) {
			e1.printStackTrace();
		}});
        extractRootsButton.addActionListener(e -> {try {
			extractRoots();
		} catch (RemoteException e1) {
			e1.printStackTrace();
		}});
        stemTextButton.addActionListener(e -> {try {
			stemText();
		} catch (RemoteException e1) {
			e1.printStackTrace();
		}});
        segmentTextButton.addActionListener(e -> {try {
			segmentText();
		} catch (RemoteException e1) {
			e1.printStackTrace();
		}});
        pkPklButton.addActionListener(e -> {
			try {
				calculatePkPkl();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
        tfIdfButton.addActionListener(e -> {
			try {
				calculateTfIdf();
			} catch (RemoteException e1) {
				e1.printStackTrace();
			}
		});
    }

    public void createFile() throws RemoteException {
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

    public synchronized void importFile() throws RemoteException {
    	browseThread = new Thread(new Runnable(){
    		@Override
    		public void run() {
    	    	List<FileDTO> files =  BrowseFiles.browseFiles();
    	    	int result;
				try {
					result = bo.importFiles(files);
				} catch (RemoteException e) {
					e.printStackTrace();
					return;
				}
    	        
    	        if(result > 0)
    	        {
    	            try {
						openFileList();
					} catch (RemoteException e) {
						e.printStackTrace();
					}
    	        }
    	        showMessage(result > 0 ? "" + result + " out of " + files.size() + " Files imported successfully!" : "File import failed.");
    		}
    	});
    	browseThread.start();
    }

    public synchronized void saveFile() throws RemoteException {
        int file_id = id;
        int page_number = index + 1;
        boolean result = bo.updateFile(file_id, page_number, name, fileTextArea.getText());
        showMessage(result ? "File "+ name + " saved successfully!" : "File save failed.");
        openFileList();
    }
    
    public void searchWord() throws RemoteException {
        String word = JOptionPane.showInputDialog("Enter Word: ");
        List<SearchDTO> foundWords = bo.searchWord(word);
        
        if (foundWords == null || foundWords.isEmpty()) {
            showMessage("No results found for: " + word);
        } else {
            showSearchResults(foundWords);
        }
    }

    private void showSearchResults(List<SearchDTO> searchResults) throws RemoteException {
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

    public void deleteFile() throws RemoteException {
        boolean result = bo.deleteFile(id);
        openFileList();
        fileFrame.dispose();
        showMessage(result ? "File deleted successfully!" : "File deletion failed.");
        openFileList();
    }

    public void openFileList() throws RemoteException {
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
                if (e.getClickCount() == 2) {
                    JTable target = (JTable) e.getSource();
                    int row = target.getSelectedRow();                    
                    String st_id = target.getModel().getValueAt(row, 0).toString();
                    id = Integer.parseInt(st_id);
                    name = target.getValueAt(row, 1).toString();
                    
			        try {
						file = bo.getFile(id);
					} catch (RemoteException e1) {
						e1.printStackTrace();
						return;
					}
			        try
			        {
			        	if(file != null) {
				        	fileFrame.setVisible(true);
				        	saveThread = new Thread(new Runnable(){
				        		@Override
				        		public void run() {
				        			try {
				        				Thread.sleep(10000);
										saveFile();
									} catch (RemoteException e) {
										e.printStackTrace();
									} catch (InterruptedException e) {
										e.printStackTrace();
									}
				        		}
				        	});
				        	saveThread.start();
				        	fileTextArea.setText(file.getPages().get(index).getContent());
				        	labelText = "Page: " + ++index + " out of " + file.getPages().size();
				        	index--;
				        	label.setText(labelText);
						}
						else {
						}
			        } catch (Exception e1) {
						e1.printStackTrace();
						return;
					}
                }
                else if(e.getClickCount() == 1) {

                    JTable target = (JTable) e.getSource();
                    int row = target.getSelectedRow();                    
                    String st_id = target.getModel().getValueAt(row, 0).toString();
                    id = Integer.parseInt(st_id);
                    name = target.getValueAt(row, 0).toString();
                    
			        try {
						file = bo.getFile(id);
					} catch (RemoteException e1) {
						e1.printStackTrace();
						return;
					}
			        try {
			        	if(file != null) {
				        	//statsFrame.setVisible(true);
				        	allDocContent = "";
				        	for(int i = 0; i < file.getPages().size(); ++i) {
					        	allDocContent += file.getPages().get(i).getContent();
				        	}
				        	System.out.println(allDocContent);
						}
						else {
						}
			        } catch (Exception e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
						return;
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
        

        extractLemmasButton.setVisible(true);
        extractPOSTagsButton.setVisible(true);
        extractRootsButton.setVisible(true);
        stemTextButton.setVisible(true);
        segmentTextButton.setVisible(true);
        pkPklButton.setVisible(true);
        tfIdfButton.setVisible(true);
    }
    
    
    public void openTransliteration() throws RemoteException {
    	transFrame.setVisible(true);
    	transTextArea.setText(file.getPages().get(index).gettPage().getContent());
    }


    public void viewNextPage() throws RemoteException {
		if(index + 1< file.getPages().size()){
			
			index++;
			fileTextArea.setText(file.getPages().get(index).getContent());
        	labelText = "Page: " + ++index + " out of " + file.getPages().size();
        	index--;
        	label.setText(labelText);
		}
	}

    public void viewPrevPage() throws RemoteException {
		if(index - 1 >= 0 && index - 1< file.getPages().size()){
			saveFile();
			index--;
			fileTextArea.setText(file.getPages().get(index).getContent());
        	labelText = "Page: " + ++index + " out of " + file.getPages().size();
        	index--;
        	label.setText(labelText);
		}
	}

    public void extractLemmas() throws RemoteException {
    	if(allDocContent == null) {
    		showMessage("Please select a file first.");
    		return;
    	}
//    	allDocContent = bo.removeDiacritics(allDocContent);
    	 HashMap<String, String> lemmas = bo.extractLemmas(allDocContent);
    	 showStats(lemmas, false);
    }

    public void extractPOSTags() throws RemoteException {
    	if(allDocContent == null) {
    		showMessage("Please select a file first.");
    		return;
    	}
//    	allDocContent = bo.removeDiacritics(allDocContent);
    	HashMap<String, List<String>> postTags = bo.extractPOSTags(allDocContent);
    	HashMap<String, String> postTags2 = new HashMap<>();
    	for (HashMap.Entry<String, List<String>> entry : postTags.entrySet()) {
    	    String word = entry.getKey();  
    	    List<String> tags = entry.getValue();
    	    String tag = tags.toString();
    	    postTags2.put(word, tag);
    	}
   	 	showStats(postTags2, false);
    }

    public void extractRoots() throws RemoteException {
    	if(allDocContent == null) {
    		showMessage("Please select a file first.");
    		return;
    	}
//    	allDocContent = bo.removeDiacritics(allDocContent);
    	HashMap<String, String> roots = bo.extractRoots(allDocContent);
   	 	showStats(roots, false);
    }

    public void stemText() throws RemoteException {
    	if(allDocContent == null) {
    		showMessage("Please select a file first.");
    		return;
    	}
//    	allDocContent = bo.removeDiacritics(allDocContent);
    	 HashMap<String, String> stems = bo.stemText(allDocContent);
    	 showStats(stems, false);
    }

    public void segmentText() throws RemoteException {
    	if(allDocContent == null) {
    		showMessage("Please select a file first.");
    		return;
    	}
//    	allDocContent = bo.removeDiacritics(allDocContent);
    	List<String> segments = bo.segmentText(allDocContent);
    	HashMap<String, String> segments2 = new HashMap<>();
    	for(int i = 0; i < segments.size(); ++i) {
    		segments2.put(segments.get(i), "");
    	}
    	showStats(segments2, true);
    }
    
    public void showStats(HashMap<String, String> statsMap, boolean boo) {
        if (statsFrame.isVisible()) {
            statsFrame.getContentPane().removeAll();
        } else {
            statsFrame.setSize(800, 600);
            statsFrame.setLocationRelativeTo(null);
        }
        String[] columnNames = {"Statistic", "Value"};
        Object[][] data = new Object[statsMap.size()][2];

        int index = 0;
        for (Entry<String, String> entry : statsMap.entrySet()) {
            data[index][0] = entry.getKey();
            data[index][1] = entry.getValue();
            index++;
        }

        JTable statsTable = new JTable(data, columnNames);
        statsTable.setFillsViewportHeight(true);
        if (boo) {
            statsTable.getColumnModel().getColumn(1).setMinWidth(0);
            statsTable.getColumnModel().getColumn(1).setMaxWidth(0);
            statsTable.getColumnModel().getColumn(1).setWidth(0);
            statsTable.getColumnModel().getColumn(1).setPreferredWidth(0);
        }
        JScrollPane scrollPane = new JScrollPane(statsTable);
        statsFrame.getContentPane().add(scrollPane, BorderLayout.CENTER);
        statsFrame.revalidate();
        statsFrame.repaint();
        statsFrame.setVisible(true);
    }
    
    public void calculatePkPkl() throws RemoteException {
        if (allDocContent == null) {
            showMessage("Please select a file first.");
            return;
        }

        // Get the pairwise frequency results
        Map<String, Map<String, double[]>> pkPklResults = bo.getPairWiseFrequency(bo.getFile(id).getPages());

        // Prepare the data for the JTable
        List<Object[]> tableData = new ArrayList<>();

        // Extract the data for the JTable
        for (String outerKey : pkPklResults.keySet()) {
            Map<String, double[]> innerMap = pkPklResults.get(outerKey);
            for (String innerKey : innerMap.keySet()) {
                double[] values = innerMap.get(innerKey);
                if (values != null && values.length == 2) {
                    tableData.add(new Object[]{
                        outerKey,
                        innerKey,
                        values[0],
                        values[1]
                    });
                } else {
                    tableData.add(new Object[]{
                        outerKey,
                        innerKey,
                        "N/A",
                        "N/A"
                    });
                }
            }
        }
        Object[][] data = new Object[tableData.size()][4];
        data = tableData.toArray(data);
        String[] columnNames = {"First Word", "Second Word", "PMI", "PKL"};
        JTable pkPklTable = new JTable(data, columnNames);
        pkPklTable.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(pkPklTable);
        JFrame resultsFrame = new JFrame("PK-PKL Results");
        resultsFrame.setSize(800, 600);
        resultsFrame.setLocationRelativeTo(null);
        resultsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        resultsFrame.add(scrollPane);
        resultsFrame.setVisible(true);
    }

    public void calculateTfIdf() throws RemoteException {
        if (allDocContent == null) {
            showMessage("Please select a file first.");
            return;
        }
        String word = JOptionPane.showInputDialog("Enter Word: ");
        List<String> pageContent = new ArrayList<>();
        for(FileDTO file: bo.getFiles()) {
        	String data = "";
        	for(PageDTO page: file.getPages()) {
        		data += page.getContent();
        	}
        	pageContent.add(data);
        }
        
        showMessage("Word: " + word + " TF/IDF value: " + bo.tfIdf(allDocContent, pageContent, word));
    }
    
	public void showMessage(String message) {
        JOptionPane.showMessageDialog(mainFrame, message);
    }
}