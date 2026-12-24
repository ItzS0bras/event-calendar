/**
 * Authors: Miguel Aleixo Fernandes Nº74449 P9
 *          Francisco Pinheiro Sobral Nº74391 P9
 */

public class User {
    private static final int DEFAULT_CAPACITY = 100;
    private static final int GROWTH_FACTOR = 2;

    private String name;
    private Event[] events;
    private int eventCount;

    /**
     * Constructor of the class User
     * @param name Name of the user
     * @pre name != null
     */
    public User(String name)
    {
        this.name = name;
        this.events = new Event[DEFAULT_CAPACITY];
        this.eventCount = 0;
    }

    /**
     * Adds an event in the array of events of the specified Users
     * @param nameOfEvent String with the name given to the event
     * @param day Day of the event
     * @param startTime Time of which the event starts
     * @param endTime Time of which the event ends
     * @param participant Name of the user that will have the event added to their schedule
     * @param nmbOfParticipants Number of participants of the event
     * @param isProposer True if the user is the proposer, false otherwise
     * @pre day >=1 && day <= 5 &&  startTime >= 8 && startTime <= 19 && endTime >= 9 && endTime
     *      * <= 20 && nmbOfParticipants >= 1 && nmbOfParticipants <= 10
     */
    public void createEvent(String nameOfEvent,int day, int startTime, int endTime,
                            String participant, int nmbOfParticipants, boolean isProposer)
    {
        if(isFull())
        {
            grow();
            events[eventCount++] = new Event(nameOfEvent, day, startTime, endTime, participant, isProposer, nmbOfParticipants);
        }
        else
            events[eventCount++] = new Event(nameOfEvent,day,startTime,endTime,participant, isProposer, nmbOfParticipants);
    }

    /**
     * Finds and deletes an event from a user's schedule
     * @param eventName name of the event to delete
     * @pre eventName != null && hasEvent(eventName)
     */
    public void deleteEvent(String eventName)
    {
        int eventIndex = findEventIndex(eventName);
        removeFrom(eventIndex);
    }

    /**
     * Deletes an event from an array
     * @param pos position to remove from in the array
     * @pre pos >= 0 && eventCount > 0 && events != null
     */
    private void removeFrom(int pos)
    {
        for (int i=pos; i< eventCount-1; i++)
            events[i] = events[i+1];
        eventCount--;
    }

    /**
     * Sorts events of the user for the show command
     * @pre events != null &&  eventCount > 0
     */
    private void sortEvents(){
        for (int i=0; i< eventCount-1; i++) {
            int minIdx = i;
            for (int j=i+1; j < eventCount; j++)
                if (events[j].compareTo(events[minIdx]) < 0)
                    minIdx = j;

            Event tmp = events[i];
            events[i] = events[minIdx];
            events[minIdx] = tmp;
        }
    }

    /**
     * find the position where a certain event is on the array of events of the user
     * @param eventName Name of the event that is being searched
     * @return position in the array of Events where the event is
     * @pre eventName != null && events != null && eventCount > 0
     */
    private int findEventIndex(String eventName){
        boolean found = false;
        int i = 0;
        while(!found && i < eventCount){
            if(events[i].getNameOfEvent().equals(eventName))
                found = true;
            else
                i++;
        }
        return i;
    }

    /**
     * Checks if the user has a certain event
     * @param eventName Name of the event being checked
     * @return true if the user has the event, false if he doesn't
     * @pre eventName != null && events != null && eventCount > 0
     */
    public boolean hasEvent(String eventName){
        boolean found = false;
        int i = 0;
        while(!found && i < eventCount){
            if(events[i].getNameOfEvent().equals(eventName))
                found = true;
            else
                i++;
        }
        return found;
    }

    /**
     * Checks if the user was the proposer of a certain event
     * @param eventName Name of the event being checked
     * @param person Person being checked if he is the proposer
     * @return true if he is the proposer, false if he isn't
     * @pre eventName != null && person != null && events != null && eventCount > 0
     */
    public boolean isProposer(String eventName, String person){
        return events[findEventIndex(eventName)].getProposerName().equals(person);
    }

    /**
     * Checks if the user is free in a certain time of the day
     * @param day day being checked
     * @param startingHour Starting hour being checked if he is free
     * @param endHour Ending hour being checked if he is free
     * @return true if he is free in that amount of time, false if he isn't
     * @pre day >= 1 && day <= 5 && startingHour >= 8 && startingHour <= 19 && endHour >= 9
     * && endHour <= 20 && events != null && eventCount > 0
     */
    public boolean isFree (int day, int startingHour, int endHour)
    {
        int i = 0;
        boolean userIsFree = true;
        while(userIsFree && i < eventCount)
        {
            if(events[i].getDayOfEvent() == day){
                if(startingHour < events[i].getEndingHour() && endHour > events[i].getStartingHour())
                    userIsFree = false;
                else i++;}
            else
                i++;

        }

        return userIsFree;
    }

    /**
     * Checks if an array is full
     * @return true if it is full, false if it isn't
     * @pre eventCount > 0 && events != null
     */
    private boolean isFull() {return eventCount == events.length;}

    /**
     * if the array is full, doubles it's capacity
     * @pre eventCount > 0 && events != null
     */
    private void grow()
    {
        Event[] temp = new Event[events.length * GROWTH_FACTOR];
        for (int i = 0 ; i < events.length; i++)
        {
            temp[i] = events[i];
        }
        events = temp;
    }

    /**
     * Iterator for show command
     * @return Object of the class EventIterator
     */
    public EventIterator eventIterator(){
        sortEvents();
        EventIterator uei = new EventIterator(events,eventCount);
        return uei;
    }

    /**
     * @return Name of the user
     */
    public String getName(){return name;}

    /**
     * @return the number of events the user has
     */
    public int getEventCount(){return eventCount;}

}
