package com.mycompany.progettogestionebiblioteca;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.fxml.FXML;
import java.io.IOException;


public class SchermataInizialeController implements Initializable {

	private static final String CATALOGO_FXML = "Catalogo";
	private static final String PRESTITI_FXML = "Prestiti";
	private static final String STUDENTI_FXML = "Elenco";
	@FXML
	private Button gestisciCatalogoBTN;
	    
        @FXML
	private Button gestisciPrestitiBTN;
	    
	@FXML
	private Button gestisciStudentiBTN;
	    	
	@FXML
	private void handleGestisciCatalogo() {
		try{
			App.setRoot(CATALOGO_FXML);
		}
		catch(IOException ex){
			ex.printStackTrace();
		}
	}
	    
	@FXML
	private void handleGestisciPrestiti() {
		try{
			App.setRoot(PRESTITI_FXML);
		}
		catch(IOException ex){
			ex.printStackTrace();
		}
	}
	    
	@FXML
	private void handleGestisciStudenti() {
		try{
			App.setRoot(STUDENTI_FXML);
		}
		catch(IOException ex){
			ex.printStackTrace();
		}
		
	}
	@Override
	public void initialize(URL url, ResourceBundle rb) {
		// Questo metodo viene chiamato quando il Controller si carica
		System.out.println("ProvaController inizializzato!");
	    }
}
