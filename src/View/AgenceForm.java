package view;
import Entites.Agence;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AgenceForm extends JFrame {
    JTextField txtNum, txtNom, txtAdresse, txtContact, txtEmail, txtNb;
    // J'ai renommé btnValider en btnListe pour correspondre au dessin
    JButton btnListe, btnEnregistrer, btnSupprimer;

    public AgenceForm() {
        setTitle("Formulaire d'agence");
        setSize(450, 400); // Légèrement élargi pour un meilleur confort visuel
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- 1. PANELS DE CORPS (Formulaire principal) ---
        // Utilisation d'un panel dédié uniquement aux champs de saisie (6 lignes, 2 colonnes)
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20)); // Marges internes

        formPanel.add(new JLabel("N° Agence"));
        txtNum = new JTextField();
        formPanel.add(txtNum);

        formPanel.add(new JLabel("Nom"));
        txtNom = new JTextField();
        formPanel.add(txtNom);

        formPanel.add(new JLabel("Adresse"));
        txtAdresse = new JTextField();
        formPanel.add(txtAdresse);

        formPanel.add(new JLabel("Contact"));
        txtContact = new JTextField();
        formPanel.add(txtContact);

        formPanel.add(new JLabel("Email"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("NB P."));
        txtNb = new JTextField();
        formPanel.add(txtNb);

        // --- 2. PANEL DES BOUTONS (Alingement horizontal comme sur le dessin) ---
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15)); // Aligne les boutons côte à côte

        btnListe = new JButton("Liste");
        btnEnregistrer = new JButton("Enregistrer");
        btnSupprimer = new JButton("Supprimer");

        buttonPanel.add(btnListe);
        buttonPanel.add(btnEnregistrer);
        buttonPanel.add(btnSupprimer);

        // --- 3. REGROUPEMENT DANS LE FENÊTRE ---
        // Le formulaire va au centre, les boutons vont en bas (South)
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- 4. GESTION DES ACTIONS ---

        // Action bouton Liste (anciennement Valider)
        btnListe.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Logique pour afficher la liste (à implémenter selon tes besoins)
                JOptionPane.showMessageDialog(null, "Affichage de la liste des agences...");
            }
        });

        // Action bouton Enregistrer
        btnEnregistrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int num = Integer.parseInt(txtNum.getText());
                    String nom = txtNom.getText();
                    String adresse = txtAdresse.getText();
                    String contact = txtContact.getText();
                    String email = txtEmail.getText();
                    int nb = Integer.parseInt(txtNb.getText());

                    Agence agence = new Agence(num, nom, adresse, contact, email, nb);

                    JOptionPane.showMessageDialog(null, "Agence créée avec succès !");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Veuillez vérifier les champs numériques (N° et Nb Personnes).", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Action bouton Supprimer (Vide les champs)
        btnSupprimer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNum.setText("");
                txtNom.setText("");
                txtAdresse.setText("");
                txtContact.setText("");
                txtEmail.setText("");
                txtNb.setText("");
            }
        });
    }

    public static void main(String[] args) {
        AgenceForm f = new AgenceForm();
        f.setVisible(true);
    }
}

