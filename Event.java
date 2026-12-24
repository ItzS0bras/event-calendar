/**
 * Authors: Miguel Aleixo Fernandes Nº74449 P9
 *          Francisco Pinheiro Sobral Nº74391 P9
 */

public class Event
{

    private String nameOfEvent;
    private int day;
    private int startHour;
    private int endHour;
    private int participantCount;
    private String proposerName = "";

    /**
     * Constructor of the class Event
     * @param nameOfEvent Name of the event
     * @param day Day the event happens
     * @param startHour Hour the event starts
     * @param endHour Hour the event ends
     * @param participant Name of the participant in the event
     * @param isProposer true if this event is being created on the proposer calendar, false if
     *                  it isn't
     * @param nmbOfParticipants Number of participants in the event
     * @pre day >=1 && day <= 5 &&  startHour >= 8 && startHour <= 19 && endHour >= 9 && endHour
     * <= 20 && nmbOfParticipants >= 1 && nmbOfParticipants <= 10
     */
    public Event(String nameOfEvent, int day, int startHour, int endHour,
                 String participant,boolean isProposer,int nmbOfParticipants)
    {
        this.nameOfEvent = nameOfEvent;
        this.day = day;
        this.startHour = startHour;
        this.endHour = endHour;
        if(isProposer)
            this.proposerName = participant;
        this.participantCount = nmbOfParticipants;
    }

    /**
     * Compares the details of a select to the event being chosen in an array
     * @param event Object of the class Event
     * @return Value of the difference between this event and the event received according to the
     * specifications needed
     * @pre event != null
     */
    public int compareTo(Event event){
        int Idx = this.day - event.getDayOfEvent();
        if(Idx != 0)
            return Idx;
        else{
            Idx = this.startHour - event.getStartingHour();
            if(Idx != 0)
                return Idx;
            else{
                Idx = this.endHour - event.getEndingHour();
                if(Idx != 0)
                    return Idx;
                else{
                    return this.nameOfEvent.compareTo(event.getNameOfEvent());
                }
            }
        }
    }

    public String getNameOfEvent() {return nameOfEvent;}

    public int getDayOfEvent() {return day;}

    public int getStartingHour() {return startHour;}

    public int getEndingHour() {return endHour;}

    public String  getProposerName() {return proposerName;}

    public int getParticipantCount() {return participantCount;}

}