package uniandes.dpoo.swing.interfaz.agregar;

import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

@SuppressWarnings("serial")
public class PanelEditarRestaurante extends JPanel
{
    /**
     * El campo para que el usuario ingrese el nombre del restaurante
     */
    private JTextField txtNombre;
    private JPanel panelNombre;

    /**
     * Un selector (JComboBox) para que el usuario seleccione la calificación (1 a 5) del restaurante
     */
    private JComboBox<String> cbbCalificacion;
    private JPanel panelCalif;

    /**
     * Un selector (JComboBox) para que el usuario indique si ya visitó el restaurante o no
     */
    private JComboBox<String> cbbVisitado;
    private JPanel panelVisitado;

    public PanelEditarRestaurante( )
    {
    	setLayout(new GridLayout(3,1,0,20));
        // Crea el campo para el nombre con una etiqueta al frente
        // TODO completar
    	txtNombre = new JTextField("Ingrese el nombre del restaurante");
    	JLabel labNombre = new JLabel("Nombre");
    	
    	panelNombre = new JPanel();
    	panelNombre.setLayout(new FlowLayout());
    	panelNombre.add(labNombre);
    	panelNombre.add(txtNombre);

        // Crea el selector para la calificación con una etiqueta al frente
        // TODO completar
    	cbbCalificacion = new JComboBox<>();
    	JLabel labCalif = new JLabel("Calificacion");
    	cbbCalificacion.addItem("1");
    	cbbCalificacion.addItem("2");
    	cbbCalificacion.addItem("3");
    	cbbCalificacion.addItem("4");
    	cbbCalificacion.addItem("5");
    	
    	panelCalif = new JPanel();
    	panelCalif.setLayout(new FlowLayout());
    	panelCalif.add(labCalif);
    	panelCalif.add(cbbCalificacion);
    	

        // Crea el selector para indicar si ya ha sido visitado, con una etiqueta al frente
        // TODO completar
    	cbbVisitado = new JComboBox<>();
    	JLabel labVisited = new JLabel("Visitado");
    	cbbVisitado.addItem("Si");
    	cbbVisitado.addItem("No");
    	
    	panelVisitado = new JPanel();
    	panelVisitado.setLayout(new FlowLayout());
    	panelVisitado.add(labVisited);
    	panelVisitado.add(cbbVisitado);

        // Agregar todos los elementos al panel
        // TODO completar
    	add(panelNombre);
    	add(panelCalif);
    	add(panelVisitado);

    }

    /**
     * Indica si en el selector se seleccionó la opción que dice que el restaurante fue visitado
     * @return
     */
    public boolean getVisitado( )
    {
        // TODO completar
    	String visitado = (String)cbbVisitado.getSelectedItem();
    	if (visitado.equals("Si"))
    	{
    		return true;
    	}
    	return false;
    }

    /**
     * Indica la calificación marcada en el selector
     * @return
     */
    public int getCalificacion( )
    {
        String calif = ( String )cbbCalificacion.getSelectedItem( );
        return Integer.parseInt( calif );
    }

    /**
     * Indica el nombre digitado para el restaurante
     * @return
     */
    public String getNombre( )
    {
        // TODO completar
    	String nombre = txtNombre.getText();
        return nombre;
    }
}
