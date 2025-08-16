package com.benicio.views;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.NativeLabel;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;

@Route("")
@CssImport("./styles.css")
public class Carrousel extends HorizontalLayout {

	private static final long serialVersionUID = 1L;

	String os = System.getProperty("os.name").toLowerCase();
	
    String path;

	public Carrousel() {

		if (os.contains("win")) {
			path = "C:\\microVisus\\";
		} else if (os.contains("nix") || os.contains("nux") || os.contains("mac")) {
			path = "/opt/benberry/";
		} else {
			path = "Sistema operativo no soportado";
		}

		System.out.println("El path es: " + path);
		
		setSizeFull();
		setSpacing(false);
		setPadding(false);
		setMargin(false);
		
		Div carousel = new Div();
        carousel.addClassName("carousel");
		carousel.add(createSlide("slide", 26, path));
		
		add(carousel); // Añadimos el carrusel a la vista principal
	}
		
	private Div createSlide(String slideName, int cantImagenes, String path) {
        Div slide = new Div();
        slide.addClassName(slideName); // Añadimos una clase específica al slide para controlarlo en CSS
        
        // Agregar las imágenes al slide
        for (int i = 1; i <= cantImagenes; i++) {
            
            Image image = new Image("images/" + "Menu_Board_Carrefour_" + i + ".png", "");
            
            image.addClassName("slide-image");
            
            slide.add(image);
        }
        
     // Título Principal - Imagen 7
        String titulo1 = readTitleFromFile(path + "titImg7.txt");
        NativeLabel titImg7 = new NativeLabel(titulo1);
        titImg7.addClassName("title-img7");
        
     // Primer Subtítulo - Imagen 7
        String subTitulo7a = readTitleFromFile(path + "subtitImg7a.txt");
        NativeLabel subTitImg7a = new NativeLabel(subTitulo7a);
        subTitImg7a.addClassName("sub-title-img7a");
     
     // Segundo Subtítulo - Imagen 7
        String subTitulo7b = readTitleFromFile(path + "subtitImg7b.txt");
        NativeLabel subTitImg7b = new NativeLabel(subTitulo7b);
        subTitImg7b.addClassName("sub-title-img7b");
        
     // Tercer Subtítulo - Gramaje - Imagen 7
        String subTitulo7c = readTitleFromFile(path + "gramajeSubtitImg7c.txt");
        NativeLabel subTitImg7c = new NativeLabel(subTitulo7c);
        subTitImg7c.addClassName("gramaje-sub-title-img7c");
        
     // Cuarto Subtítulo - Gramaje - Imagen 7
        String subTitulo7d = readTitleFromFile(path + "gramajeSubtitImg7d.txt");
        NativeLabel subTitImg7d = new NativeLabel(subTitulo7d);
        subTitImg7d.addClassName("gramaje-sub-title-img7d");
        
     // Quinto Subtítulo - Precio Gramaje - Imagen 7
        String subTitulo7e = readTitleFromFile(path + "precioSubtitImg7c.txt");
        NativeLabel subTitImg7e = new NativeLabel(subTitulo7e);
        subTitImg7e.addClassName("precio-gramaje-sub-title-img7e");   
        
     // Sexto Subtítulo - Precio Gramaje - Imagen 7
        String subTitulo7f = readTitleFromFile(path + "precioSubtitImg7d.txt");
        NativeLabel subTitImg7f = new NativeLabel(subTitulo7f);
        subTitImg7f.addClassName("precio-gramaje-sub-title-img7f");      

     // Título Principal - Imagen 10 - 11
        String titulo2 = readTitleFromFile(path + "titImg10.txt");
        NativeLabel titImg10 = new NativeLabel(titulo2);
        titImg10.addClassName("title-img10");
        
     // Primer Subtítulo - Imagen 10 -11
        String subTitulo10 = readTitleFromFile(path + "gramajeSubtitImg10.txt");
        NativeLabel subTitImg10 = new NativeLabel(subTitulo10);
        subTitImg10.addClassName("sub-title-img10");
        
     // Segundo Subtítulo - Precio Gramaje - Imagen 10 - 11
        String subTitulo11 = readTitleFromFile(path + "precioSubtitImg10.txt");
        NativeLabel subTitImg11 = new NativeLabel(subTitulo11);
        subTitImg11.addClassName("precio-gramaje-sub-title-img11");   
        
     // Título Principal - Imagen 15
        String titulo15 = readTitleFromFile(path + "titImg15.txt");
        NativeLabel titImg15 = new NativeLabel(titulo15);
        titImg15.addClassName("title-img15");   
        
     // Primer Subtítulo - Precio - Imagen 15 - 16
        String subTitulo15 = readTitleFromFile(path + "precioSubtitImg15.txt");
        NativeLabel subTitImg15 = new NativeLabel(subTitulo15);
        subTitImg15.addClassName("precio-gramaje-sub-title-img15");      
        
     // Título Principal - Imagen 17
        String titulo17 = readTitleFromFile(path + "titImg17.txt");
        NativeLabel titImg17 = new NativeLabel(titulo17);
        titImg17.addClassName("title-img17");   
        
     // Primer Subtítulo - Precio - Imagen 17 - 18
        String subTitulo17 = readTitleFromFile(path + "precioSubtitImg17.txt");
        NativeLabel subTitImg17 = new NativeLabel(subTitulo17);
        subTitImg17.addClassName("precio-gramaje-sub-title-img17");
        
     // Título Principal - Imagen 19
        String titulo19 = readTitleFromFile(path + "titImg19.txt");
        NativeLabel titImg19 = new NativeLabel(titulo19);
        titImg19.addClassName("title-img19");   
        
     // Primer Subtítulo - Precio - Imagen 19 - 20
        String subTitulo19 = readTitleFromFile(path + "precioSubtitImg19.txt");
        NativeLabel subTitImg19 = new NativeLabel(subTitulo19);
        subTitImg19.addClassName("precio-gramaje-sub-title-img19");
        
     // Título Principal - Imagen 21
        String titulo21 = readTitleFromFile(path + "titImg21.txt");
        NativeLabel titImg21 = new NativeLabel(titulo21);
        titImg21.addClassName("title-img21");
        
     // Primer Subtítulo - Imagen 21
        String subTitulo21a = readTitleFromFile(path + "titImg21a.txt");
        NativeLabel subTitImg21a = new NativeLabel(subTitulo21a);
        subTitImg21a.addClassName("title-img21a");    
        
     // Primer Subtítulo - Precio - Imagen 21 - 22
        String subTitulo21 = readTitleFromFile(path + "precioSubtitImg21.txt");
        NativeLabel subTitImg21 = new NativeLabel(subTitulo21);
        subTitImg21.addClassName("precio-gramaje-sub-title-img21");        
        
     // Título Principal - Imagen 23
        String titulo23 = readTitleFromFile(path + "titImg23.txt");
        NativeLabel titImg23 = new NativeLabel(titulo23);
        titImg23.addClassName("title-img23");
        
     // Primer Subtítulo - Imagen 23
        String subTitulo23a = readTitleFromFile(path + "titImg23a.txt");
        NativeLabel subTitImg23a = new NativeLabel(subTitulo23a);
        subTitImg23a.addClassName("title-img23a");    
        
     // Primer Subtítulo - Precio - Imagen 23 - 24
        String subTitulo23 = readTitleFromFile(path + "precioSubtitImg23.txt");
        NativeLabel subTitImg23 = new NativeLabel(subTitulo23);
        subTitImg23.addClassName("precio-gramaje-sub-title-img23");
        
        // Título Principal - Imagen 25
        String titulo25 = readTitleFromFile(path + "titImg25.txt");
        NativeLabel titImg25 = new NativeLabel(titulo25);
        titImg25.addClassName("title-img25");
        
        // Primer Subtítulo - Imagen 25
        String subTitulo25a = readTitleFromFile(path + "titImg25a.txt");
        NativeLabel subTitImg25a = new NativeLabel(subTitulo25a);
        subTitImg25a.addClassName("title-img25a");    
        
        // Primer Subtítulo - Precio - Imagen 25 - 26
        String subTitulo25 = readTitleFromFile(path + "precioSubtitImg25.txt");
        NativeLabel subTitImg25 = new NativeLabel(subTitulo25);
        subTitImg25.addClassName("precio-gramaje-sub-title-img25");    
        
		slide.add(titImg7, titImg10, titImg15, titImg17, titImg19, titImg21, titImg23, titImg25, subTitImg21a,
				subTitImg7a, subTitImg7b, subTitImg7c, subTitImg7d, subTitImg7e, subTitImg7f, subTitImg10, subTitImg11,
				subTitImg15, subTitImg17, subTitImg19, subTitImg21, subTitImg21a, subTitImg23, subTitImg23a,
				subTitImg25, subTitImg25a);
        
        return slide;
    }
	
	private String readTitleFromFile(String filePath) {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath))).trim();
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }
}