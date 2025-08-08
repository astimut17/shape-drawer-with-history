import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.event.*;
import java.io.*;
import java.util.*;
  
   class Exceptie extends Exception{
	   Exceptie(String mesaj)
	   {
		   super(mesaj);
	   }
   }

   public class MyFrame extends JFrame{
	   private int a=-1;
	  public String selectie;
	  public int x_forma;
	  public int y_forma;
	  public int dim;
	   MyFrame(){
		   
		   setSize(600,600);
		   setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		   setLayout(new BorderLayout());
		   
		   JLabel text=new JLabel("alege: ");
		   String[] itemi= {"patrat", "cerc", "text"};
		   JList<String> lista=new JList<>(itemi);
		   JLabel text1=new JLabel("X:");
		   JTextField x=new JTextField(10);
		   JLabel text2 =new JLabel("Y:");
		   JTextField y=new JTextField(10);
		   JLabel text3=new JLabel("istoric:");
		   JTextArea istoric=new JTextArea(5,5);
		   JButton b1=new JButton("salveaza");
		   JButton b2=new JButton("afiseaza");
		   JLabel eticheta=new JLabel("");
		   
		   JPanel sus=new JPanel();
		   sus.setLayout(new FlowLayout());
		   
		   JPanel stanga=new JPanel();
		   stanga.setLayout(new BoxLayout(stanga, BoxLayout.Y_AXIS));
		   
		   JPanel dreapta=new JPanel();
		   dreapta.setLayout(new BoxLayout(dreapta, BoxLayout.Y_AXIS));
		   
		   JPanel centru=new JPanel();
		   centru.setLayout(new FlowLayout());
		   
		   JPanel jos=new JPanel();
		   
		   JPanel desen=new JPanel() {
			   
			   protected void paintComponent(Graphics g)
			   {
				   super.paintComponent(g);
				   if(a>0)
				   {if(selectie.equals("patrat"))
				   {
					 
					  g.fillRect(x_forma, y_forma, dim, dim);
				   }else if(selectie.equals("cerc")) {
					  
						  g.fillOval(x_forma, y_forma, dim, dim);
						  
				   }else if(selectie.equals("text")){
				   		g.drawString("salut!", x_forma, y_forma);
				   }
				   }
			   }
			   
			   
		   };
		   
		   b2.addActionListener(new ActionListener() {
		      public void actionPerformed(ActionEvent e)
		      {
		    	  try {
		    	   selectie=lista.getSelectedValue();
		    	   
		    	  if(selectie!=null && !x.getText().trim().isEmpty() && !x.getText().trim().isEmpty() )
		    	  {
		    		  Random rand=new Random();
		    		  dim=rand.nextInt(91)+10;
		    		  
		    		  a=1;
		    		  x_forma=Integer.parseInt(x.getText());
				      y_forma=Integer.parseInt(y.getText());
		    		  desen.repaint();
		    		  
		    		  if(selectie.equals("text")) {
		    			  istoric.append("salut!" +"\n");
		    		  }else if(selectie.equals("patrat")) {
		    			  
		    			  istoric.append(selectie +" " +x_forma +" "+ y_forma+ " " +dim+"x"+dim +"\n");
		    			  
		    		  }else if(selectie.equals("cerc")) {
		    			  istoric.append(selectie +" " +x_forma +" "+ y_forma+ " " +dim+"x"+dim +"\n" );
		    		  }
		    	  }
		    	  	  if(x_forma+dim>desen.getWidth() || y_forma+dim>desen.getHeight())
		    	  	  {
		    	  		  throw new Exceptie("eroare");
		    	  		  
		    	  	  }
		    	   }catch(Exceptie ex) {
		    		   eticheta.setText("limite depasite");
		    	   }
		      }
		   
		   });
		   
		   b1.addActionListener(new ActionListener() {
			  public void actionPerformed(ActionEvent e)
			  {
				  try {
					  FileWriter cout=new FileWriter(new File("p5.txt"));
					  cout.write(istoric.getText());
					  cout.close();
					  
				  }catch(IOException ex)
				  {
					  eticheta.setText(ex.getMessage());
				  }
				  
			  }
			   
			   
		   });
		   desen.setPreferredSize(new Dimension(300, 300));
		   desen.setBackground(Color.LIGHT_GRAY);
		   desen.setMaximumSize(new Dimension(300,300));
		   desen.setMinimumSize(new Dimension(300,300));
		   
		   sus.add(text);
		   sus.add(lista);
		   sus.add(text1);
		   sus.add(x);
		   sus.add(text2);
		   sus.add(y);
		   stanga.add(b1);
		   stanga.add(b2);
		   dreapta.add(text3);
		   dreapta.add(istoric);
		   jos.add(eticheta);
		   centru.add(desen);
		   
		   add(sus, BorderLayout.NORTH);
		   add(stanga, BorderLayout.WEST);
		   add(centru, BorderLayout.CENTER);
		   add(dreapta, BorderLayout.EAST);
		   add(jos, BorderLayout.SOUTH);
		   
		   
	   }

    public static void main(String[] args) {
        MyFrame f = new MyFrame();
        f.setVisible(true);
    }
}