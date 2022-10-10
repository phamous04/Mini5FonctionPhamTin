package fonctions;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * Application qui dessine plusieurs fonctions
 * Sert à instancier et tester le composant de dessin PlanCartesien.
 * 
 * @author Tin Pham
 */


public class Application extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 *Démarrage de l'application
	 *@param args parametres d'execution
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Application frame = new Application();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Creation de l'interface 
	 */
	public Application() {
		setTitle("Affichage de fonctions");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 777, 285);
		contentPane = new JPanel();
		contentPane.setBackground(Color.GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		PlanCartesien fonctionReg = new PlanCartesien();
		fonctionReg.setBounds(10, 27, 200, 200);
		contentPane.add(fonctionReg);
	
		PlanCartesien fonctionAsympt = new PlanCartesien();
		fonctionAsympt.setNbSegmentsPourApproximer(300);
		fonctionAsympt.setFonctionDesiree(TypeFonction.ASYMPTOTIQUE);
		fonctionAsympt.setBounds(231, 27, 200, 200);
		contentPane.add(fonctionAsympt);
		
		PlanCartesien fonctionAsymptRecadree = new PlanCartesien();
		fonctionAsymptRecadree.recadrer(-22, 2, -2, 14);
		fonctionAsymptRecadree.setNbSegmentsPourApproximer(250);
		fonctionAsymptRecadree.setFonctionDesiree(TypeFonction.ASYMPTOTIQUE);
		fonctionAsymptRecadree.setBounds(455, 27, 300, 200);
		contentPane.add(fonctionAsymptRecadree);
		
	}//fin constructeur
}//fin classe
