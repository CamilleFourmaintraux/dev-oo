package tpqu.tp02;
import java.time.LocalDate;
import tp03.ToDoList;

/**
 * TP OO
 * 
 * blabla
 *
 * @author <a href="mailto:camille.fourmaintraux.etu@univ-lille.fr">Camille Fourmaintraux</a>
 * @version 10 mars 2023
 */
public class Event {
	private String label;
	private String place;
	private LocalDate start;
	private LocalDate end;
	private ToDoList tasks;
	
	public Event(String label, String place, LocalDate start, LocalDate end, ToDoList tasks){
		this.label=label;
		this.place=place;
		this.start=start;
		this.end=end;
		this.tasks=tasks;
	}
}
