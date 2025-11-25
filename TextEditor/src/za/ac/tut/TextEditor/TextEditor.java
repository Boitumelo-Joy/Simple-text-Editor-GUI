/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.TextEditor;

import java.awt.BorderLayout;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 *
 * @author boitumelo
 */
public class TextEditor extends JFrame implements ActionListener{
    private JMenuBar mBar = new JMenuBar();
    private JMenu fileMenu, editMenu,cutsMenu;
    private JMenuItem cutItem,copyItem,pasteItem,selectItem,recentCutItem,
            quitItem,openItem,saveItem;
    private JTextArea display = new JTextArea();
    private String scratchPad = "";
    private Vector recentCuts = new Vector();
    
    public TextEditor() {
        super("Text Editor");
        this.getContentPane().setLayout(new BorderLayout());
    
        this.getContentPane().add(new JScrollPane(display), BorderLayout.CENTER);
        display.setLineWrap(true);
    
        this.setJMenuBar(mBar);
        initFileMenu();
        initEditFile();
    }

    
    @Override
    public void actionPerformed(ActionEvent e) {
        JMenuItem menuItem = (JMenuItem) e.getSource();
        if(menuItem == quitItem){
            dispose();
        }else if(menuItem == cutItem){
            scratchPad = display.getSelectedText();
            display.replaceRange("", display.getSelectionStart(), display.getSelectionEnd());
            addRecentCut(scratchPad);
        }else if(menuItem == copyItem){
            scratchPad = display.getSelectedText();
        }else if(menuItem == pasteItem){
            display.insert(scratchPad, display.getCaretPosition());
        }else if(menuItem == selectItem){
            display.selectAll();
        }else{
            JMenuItem item = (JMenuItem) e.getSource();
            scratchPad = item.getActionCommand();
        }
    }

    private void initFileMenu(){
        fileMenu = new JMenu("File");
        mBar.add(fileMenu);
        
        openItem = new JMenuItem("Open");
        openItem.addActionListener(this);
        openItem.setEnabled(true);
        fileMenu.add(openItem);
        
        saveItem =  new JMenuItem("Save");
        saveItem.addActionListener(this);
        saveItem.setEnabled(true);
        fileMenu.add(saveItem);
        
        fileMenu.addSeparator();
        
        quitItem = new JMenuItem("Quit");
        quitItem.addActionListener(this);
        fileMenu.add(quitItem);
        
    }

    private void initEditFile() {
        editMenu = new JMenu("Edit");
        mBar.add(editMenu);
        
        cutItem = new JMenuItem("Cut");
        cutItem.addActionListener(this);
        editMenu.add(cutItem);
        
        copyItem = new JMenuItem("Copy");
        copyItem.addActionListener(this);
        editMenu.add(copyItem);
        
        pasteItem = new JMenuItem("paste");
        pasteItem.addActionListener(this);
        editMenu.add(pasteItem);
        
        editMenu.addSeparator();
        
        selectItem = new JMenuItem("Select All");
        selectItem.addActionListener(this);
        editMenu.add(selectItem);
        
        editMenu.addSeparator();
        
        cutsMenu = new JMenu("Recent Cuts");
        editMenu.add(cutsMenu);
    }

    private void addRecentCut(String scratchPad) {
        recentCuts.insertElementAt(scratchPad,0);
        cutsMenu.removeAll();
        for(int k = 0; k<recentCuts.size(); k++){
            JMenuItem item = new JMenuItem((String) recentCuts.elementAt(k));
            cutsMenu.add(item);
            item.addActionListener(this);
        }
    }
    
}
