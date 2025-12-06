/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanager;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import javax.swing.*;
        
/**
 *
 * @author MACABALES, PANLILIO, BUSTAMANTE
 */
public class EventManagerApp extends JFrame implements ActionListener{
    
    private DefaultListModel<String> listmodel1, listmodel2;
    private LinkedList<String> eventList, guestList;
    private JScrollPane scrollPane;
    private JList<String> eList, gList;
    private JTextField txtEventName, txtEventDate, txtSearchEvent, txtGuestName, txtGuestEmail, txtSearchGuest;
    private JLabel EventList, SearchEvent, EventName, EventDate, GuestList, SearchGuest, GuestName, GuestEmail;
    private JButton btnAddEvent, btnUpdateEvent, btnDeleteEvent, btnAddGuest, btnEditGuest, btnUnregisterGuest;
    
    EventManagerApp(){
    
        eventList = new LinkedList<>();
        guestList = new LinkedList<>();
        listmodel1 = new DefaultListModel<>();
        listmodel2 = new DefaultListModel<>();
        
        setTitle("Event Manager");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
       
    //EVENT SECTION
        //Event List
        EventList = new JLabel("EVENTS");
        EventList.setBounds(120, 220, 250, 30);
        add(EventList);
        eList = new JList<>(listmodel1);
        scrollPane = new JScrollPane(eList);
        scrollPane.setBounds(120, 250, 250, 200);
        add(scrollPane);
        
        //Event List Textfields
        EventName = new JLabel("Event Name:");
        EventName.setBounds(10, 10, 250, 30);
        add(EventName);
        txtEventName = new JTextField();
        txtEventName.setBounds(120, 10, 250, 30);
        add(txtEventName);
        
        EventDate = new JLabel("Event Date:");
        EventDate.setBounds(10, 50, 250, 30);
        add(EventDate);
        txtEventDate = new JTextField();
        txtEventDate.setBounds(120, 50, 250, 30);
        add(txtEventDate);
        
        //Search Event Textfield
        SearchEvent = new JLabel("Search for Event:");
        SearchEvent.setBounds(10, 150, 250, 30);
        add(SearchEvent);
        txtSearchEvent = new JTextField();
        txtSearchEvent.setBounds(120, 150, 250, 30);
        add(txtSearchEvent);
        
        //Add Event Button
        btnAddEvent = new JButton("Add Event");
        btnAddEvent.setBounds(180, 90, 120, 30);
        add(btnAddEvent);
        btnAddEvent.addActionListener(this);
        
        //Event List Buttons
        btnUpdateEvent = new JButton("Update");
        btnUpdateEvent.setBounds(10, 250, 100, 30);
        add(btnUpdateEvent);
        btnUpdateEvent.addActionListener(this);
        
        btnDeleteEvent = new JButton("Delete");
        btnDeleteEvent.setBounds(10, 290, 100, 30);
        add(btnDeleteEvent);
        btnDeleteEvent.addActionListener(this);
        
    //ATTENDEES SECTION
        //Attendees List
        GuestList = new JLabel("ATTENDEES");
        GuestList.setBounds(510, 220, 250, 30);
        add(GuestList);
        gList = new JList<>(listmodel2);
        scrollPane = new JScrollPane(gList);
        scrollPane.setBounds(510, 250, 250, 200);
        add(scrollPane);
        
        //Attendees List Textfield
        GuestName = new JLabel("Guest Name:");
        GuestName.setBounds(400, 10, 250, 30);
        add(GuestName);
        txtGuestName = new JTextField();
        txtGuestName.setBounds(510, 10, 250, 30);
        add(txtGuestName);
        
        GuestEmail = new JLabel("Guest Email:");
        GuestEmail.setBounds(400, 50, 250, 30);
        add(GuestEmail);
        txtGuestEmail = new JTextField();
        txtGuestEmail.setBounds(510, 50, 250, 30);
        add(txtGuestEmail);
        
        //Search Attendee Textfield
        SearchGuest = new JLabel("Search Guest:");
        SearchGuest.setBounds(400, 150, 250, 30);
        add(SearchGuest);
        txtSearchGuest = new JTextField();
        txtSearchGuest.setBounds(510, 150, 250, 30);
        add(txtSearchGuest);
        
        //Add Attendee Button
        btnAddGuest = new JButton("Register Guest");
        btnAddGuest.setBounds(570, 90, 130, 30);
        add(btnAddGuest);
        btnAddGuest.addActionListener(this);
        
        //Attendee List Buttons
        btnEditGuest = new JButton("Edit");
        btnEditGuest.setBounds(400, 250, 100, 30);
        add(btnEditGuest);
        btnEditGuest.addActionListener(this);
        
        btnUnregisterGuest = new JButton("Unregister");
        btnUnregisterGuest.setBounds(400, 290, 100, 30);
        add(btnUnregisterGuest);
        btnUnregisterGuest.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnAddEvent){
        
            String event = txtEventName.getText().trim();
            
            if(!event.isEmpty()){
                eventList.add(event);
                listmodel1.addElement(event);
                txtEventName.setText("");
            }else{
                JOptionPane.showMessageDialog(this, "Please enter an event first", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
            
            
        }else if(e.getSource() == btnDeleteEvent){
            
            int indexSelected = eList.getSelectedIndex();
            
            if(indexSelected != -1){
                eventList.remove(indexSelected);
                listmodel1.remove(indexSelected);
            }else{
                 JOptionPane.showMessageDialog(this, "Please select an Event to delete", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        
    }
}
