
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import za.ac.tut.TextEditor.TextEditor;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author boitumelo
 */
public class Text {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        TextEditor textEditor = new TextEditor();
        textEditor.setSize(300,200);
        textEditor.setVisible(true);
        textEditor.addWindowListener(new WindowAdapter() {
        @Override
        public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }
    
}
