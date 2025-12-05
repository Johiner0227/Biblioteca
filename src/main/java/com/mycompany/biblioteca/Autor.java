package com.mycompany.biblioteca;

public class Autor {

    private String nombre;
    private String fechaNacimiento;
    private String paisNacimiento;
    private boolean vive;

    public Autor(String nombre, String fecha, String pais, boolean vive) {
        this.nombre = nombre;
        this.fechaNacimiento = fecha;
        this.paisNacimiento = pais;
        this.vive = vive;
    }

    public String getNombre() {
        return nombre;
    }
    
    @Override
    public String toString() {
        return nombre;  
    }

    // =====================================================
    //    AUTORES PREDEFINIDOS 
    // =====================================================

    public static final Autor GARCIA_MARQUEZ =
            new Autor("Gabriel García Márquez", "06/03/1927", "Colombia", false);

    public static final Autor ISABEL_ALLENDE =
            new Autor("Isabel Allende", "02/08/1942", "Chile", true);

    public static final Autor STEPHEN_KING =
            new Autor("Stephen King", "21/09/1947", "Estados Unidos", true);

    public static final Autor JK_ROWLING =
            new Autor("J. K. Rowling", "31/07/1965", "Reino Unido", true);

    public static final Autor JULIO_CORTAZAR =
            new Autor("Julio Cortázar", "26/08/1914", "Argentina", false);

    public static final Autor HARUKI_MURAKAMI =
            new Autor("Haruki Murakami", "12/01/1949", "Japón", true);

    public static final Autor MARIO_VARGAS_LLOSA =
            new Autor("Mario Vargas Llosa", "28/03/1936", "Perú", true);

    public static final Autor GEORGE_ORWELL =
            new Autor("George Orwell", "25/06/1903", "Reino Unido", false);

    public static final Autor JANE_AUSTEN =
            new Autor("Jane Austen", "16/12/1775", "Reino Unido", false);

    public static final Autor MIGUEL_DE_CERVANTES =
            new Autor("Miguel de Cervantes", "29/09/1547", "España", false);
}
