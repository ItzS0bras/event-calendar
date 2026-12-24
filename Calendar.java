/**
 * Authors: Miguel Aleixo Fernandes Nº74449 P9
 *          Francisco Pinheiro Sobral Nº74391 P9
 */

public class Calendar {

    private static int NMB_MAX_OF_USERS = 100;
    private static int DEFAULT_CAPACITY = 100;
    private static int GROWTH_FACTOR = 2;

    private User[] users;
    private Event[] eventsCreated;
    private int nmbOfUsers;
    private int nmbOfEvents;
    private int nmbOfEventsOnTop;


    /**
     * Constructor of the class Calendar
     */
    public Calendar()
    {
        users = new User[NMB_MAX_OF_USERS];
        eventsCreated = new Event[DEFAULT_CAPACITY];
        nmbOfUsers = 0;
        nmbOfEvents = 0;
        nmbOfEventsOnTop = 0;
    }

    /**
     * Registers a user in the array of objects User
     * @param name Name of the new user registered
     */
    public void registerUser(String name){
        users[nmbOfUsers++] = new User(name);
    }

    /**
     * Schedule the event for all the users in the designated event
     * @param names Array with the name of all the users that are in the event
     * @param nameOfEvent Name of the designated event
     * @param day Day of the event
     * @param start Hour that starts the event
     * @param end Hour that ends the event
     * @param nmbOfParticipants Number of participants in the event
     * @pre names != null && nameOfEvent != null && day >= 1 && day <= 5 &&  start >= 8 &&
     * start <= 19 && end >= 9 && end <= 20 && nmbOfParticipants >= 1 && nmbOfParticipants <= 10 &&
     * !someUserDoesNotExist(names)
     */
    public void scheduleEventForAllParticipants(String[] names, String nameOfEvent, int day,
                                                int start,int end,int nmbOfParticipants){
        for(int i = 1; i < nmbOfParticipants ; i++) //Starts on the user after the proposer
            scheduleEvent(nameOfEvent,day,start,end,nmbOfParticipants,names[i]);
    }

    /**
     * Cancels the event for all the users that had it and deletes it also from the global calendar
     * @param eventName Name of the event that is getting canceled
     * @pre eventName != null && eventAlreadyExists(eventName)
     */
    public void cancelEvent(String eventName){
        int j = 0;
        while(!eventsCreated[j].getNameOfEvent().equals(eventName))
            j++;
        removeFrom(j);
        for(int i = 0; i < nmbOfUsers ; i++)
            if (users[i].hasEvent(eventName)){
                users[i].deleteEvent(eventName);
            }
    }

    /**
     * Iterates the events asked on top command
     * @return Object of the class EventIterator
     * @pre eventsCreated != null && nmbOfEvents > 0
     */
    public EventIterator topCommand()
    {
        nmbOfEventsOnTop = 0;
        Event[] eventsOfTop = new Event[nmbOfEvents];
        int maxIdx = 0;
        for(int i = 0 ; i < nmbOfEvents; i++)
            if(eventsCreated[i].getParticipantCount() > maxIdx)
                maxIdx = eventsCreated[i].getParticipantCount();
        for (int j = 0; j < nmbOfEvents; j++)
            if(eventsCreated[j].getParticipantCount() == maxIdx)
                eventsOfTop[nmbOfEventsOnTop++] = eventsCreated[j];
        Event[] eventsOfTopSorted = sortEventsOfTop(eventsOfTop);
        EventIterator ei = new EventIterator(eventsOfTopSorted,nmbOfEventsOnTop);
        return ei;
    }

    /**
     * Iterates the events for the show command
     * @param name Name of the user that we are showing events
     * @return Object of the class EventIterator
     * @pre name != null && userExists(name)
     */
    public EventIterator showUserCalendar(String name){

        User user = findUser(name);
        EventIterator ei =  user.eventIterator();

        return ei;
    }

    /**
     * Schedule the event for each user individually
     * @param nameOfEvent Name of the designated event
     * @param day Day of the event
     * @param startTime Hour that starts the event
     * @param endTime Hour that ends the event
     * @param nmbOfParticipants Number of participants int the event
     * @param participant Name of the participant
     * @pre nameOfEvent != null && day >= 1 && day <= 5 &&  startTime >= 8 &&
     * startTime <= 19 && endTime >= 9 && endTime <= 20 && nmbOfParticipants >= 1 &&
     * nmbOfParticipants <= 10 && participant != null && userExists(participant)
     */
    public void scheduleEvent(String nameOfEvent, int day, int startTime, int endTime,
                              int nmbOfParticipants, String participant)
    {
        User person = findUser(participant);
        boolean isProposer = false;
        if (isFull())
        {
            grow();
            person.createEvent(nameOfEvent,day,startTime,endTime,participant,nmbOfParticipants,
                    isProposer);
        }
        else
        {
            person.createEvent(nameOfEvent,day,startTime,endTime,participant,nmbOfParticipants,
                    isProposer);
        }
    }

    /**
     * Schedules the event for the first person that was the proposer of the event
     * @param nameOfEvent Name of the event
     * @param day Day of the event
     * @param startTime Hour that starts the event
     * @param endTime Hour that the event ends
     * @param nmbOfParticipants Number of participants in the event
     * @param participant Name of the proposer
     * @pre nameOfEvent != null && day >= 1 && day <= 5 &&  startTime >= 8 &&
     * startTime <= 19 && endTime >= 9 && endTime <= 20 && nmbOfParticipants >= 1 &&
     * nmbOfParticipants <= 10 && participant != null && userExists(participant)
     */
    public void scheduleEventAsProposer(String nameOfEvent, int day, int startTime, int endTime,
                                        int nmbOfParticipants, String participant)
    {
        User person = findUser(participant);
        boolean isProposer = true;
        if (isFull())
        {
            grow();
            person.createEvent(nameOfEvent,day,startTime,endTime,participant, nmbOfParticipants,
                    isProposer);
            eventsCreated[nmbOfEvents++] = new Event(nameOfEvent,day,startTime,endTime,
                    participant,isProposer,nmbOfParticipants);
        }
        else
        {
            person.createEvent(nameOfEvent,day,startTime,endTime,participant, nmbOfParticipants,
                    isProposer);
            eventsCreated[nmbOfEvents++] = new Event(nameOfEvent,day,startTime,endTime,
                    participant,isProposer,nmbOfParticipants);
        }
    }

    /**
     * Find a certain user in the array of users
     * @param name Name of the user that is being searched
     * @return Object of the class User that has the name of the user that is being searched
     * @pre name !=  null && users != null && userExists(name)
     */
    private User findUser(String name)
    {
        int userIndex = 0;
        boolean found = false;
        while (!found) {
            if (users[userIndex].getName().equals(name))
                found = true;
            else
                userIndex++;
        }

        return users[userIndex];
    }

    /**
     * In the position selected deletes the
     * @param pos position where the event that is getting canceled is
     * @pre pos >= 0 && pos < nmbOfEvents
     */
    private void removeFrom(int pos) {
        for (int i=pos; i < nmbOfEvents-1; i++)
            eventsCreated[i] = eventsCreated[i+1];
        nmbOfEvents--;
    }


    /**
     * Sorts the events that are going to appear in the top command
     * @param eventsOfTop Array of objects Event that are going appear in
     * @return Array of objects Event sorted with the specifications of top command
     * @pre Event != null && nmbOfEvents > 0
     */
    private Event[] sortEventsOfTop(Event[] eventsOfTop) {
        for (int i=0; i< nmbOfEventsOnTop-1; i++) {

            int minIdx = i;
            for (int j=i+1; j < nmbOfEventsOnTop; j++)
                if (eventsOfTop[j].compareTo(eventsOfTop[minIdx]) < 0)
                    minIdx = j;
            Event tmp = eventsOfTop[i];
            eventsOfTop[i] = eventsOfTop[minIdx];
            eventsOfTop[minIdx] = tmp;
        }
        return eventsOfTop;
    }

    /**
     * If an array is full, doubles it capacity
     * @pre eventsCreated != null
     */
    private void grow()
    {
        Event[] temp = new Event[eventsCreated.length * GROWTH_FACTOR];
        for (int i = 0 ; i < eventsCreated.length; i++)
        {
            temp[i] = eventsCreated[i];
        }
        eventsCreated = temp;
    }

    /**
     * Checks if the user has no events scheduled
     * @param name Name of the participant getting checked
     * @return if his number of events is equal to 0
     * @pre name != null && userExists(name)
     */
    public boolean userHasNoEvents(String name)
    {
        User user = findUser(name);
        return user.getEventCount() == 0;
    }

    /**
     * Checks if a certain user has a certain event to delete it
     * @param eventName Name of the event being checked
     * @param personCancelling Person that is trying to cancel the event
     * @return true if he has that event, false if he doesn't
     * @pre eventName != null && personCancelling != null && userExists(personCancelling)
     */
    public boolean userHasEvent(String eventName,String personCancelling){
        User user = findUser(personCancelling);
        return user.hasEvent(eventName);
    }

    /**
     * Checks if an event that is trying to be created already exists
     * @param nameOfEvent Name of the event trying to be created
     * @return true if the event already exists, false if it doesn't
     * @pre nameOfEvent != null && eventsCreated != null && nmbOfEvents > 0
     */
    public boolean eventAlreadyExists(String nameOfEvent){
        int i = 0;
        boolean eventFound = false;
        while (i < nmbOfEvents && !eventFound) {
            if (eventsCreated[i].getNameOfEvent().equals(nameOfEvent))
                eventFound = true;
            else
                i++;
        }

        return eventFound;
    }

    /**
     * Checks if a certain user exists in the system
     * @param name Name of the user being checked
     * @return true if he exists, false if he doesn't
     * @pre name != null && users != null && nmbOfUsers > 0
     */
    public boolean userExists(String name){
        int i = 0;
        boolean foundUser = false;
        while(i < nmbOfUsers &&  !foundUser)
            if(users[i].getName().equals(name))
                foundUser = true;
            else
                i++;
        return foundUser;
    }

    /**
     * When creating an event, checks if all participators exist
     * @param names Array of strings with the name of all the participants in the event
     * @return true if some User does not exist, false if all users exist
     * @pre names != null
     */
    public boolean someUserDoesNotExist(String[] names){
        boolean problemFound = false;
        int i = 0;
        while(!problemFound && i < names.length) {
            if (!userExists(names[i]))
                problemFound = true;
            else
                i++;
        }
        return problemFound;
    }

    /**
     * Checks if a user is the proposer of a certain event to be able to cancel it
     * @param eventName Name of the event being checked
     * @param personCanceling Person trying to cancel the event
     * @return true if he is the proposer of the event, false if he isn't
     * @pre eventName != null && personCancelling != null && userExists(personCanceling)
     * && userHasEvent(eventName, personCanceling)
     */
    public boolean userIsProposer(String eventName,String personCanceling){
        User user = findUser(personCanceling);
        return user.isProposer(eventName,personCanceling);
    }

    /**
     * Checks if an array is full
     * @return true if it is full, false if it isn't
     */
    private boolean isFull() {return nmbOfEvents == eventsCreated.length;}

    /**
     * Checks if all users that are in the event being created are available in the time it is
     * going to happen
     * @param names Array of string with the names of all participants
     * @param day Day of the event
     * @param start Starting hour of the event
     * @param end Ending hour of the event
     * @return true if all users are available, false if not
     * @pre names != null && day >= 1 && day <= 5 &&  start >= 8 &&
     * start <= 19 && end >= 9 && end <= 20 && !someUserDoesNotExist(names)
     */
    public boolean allUsersAreAvailable(String[] names, int day, int start, int end){
        int i = 1; // Starts on the person after the proposer
        boolean allAvailable = true;
        while (allAvailable && i < names.length) {
            User user = findUser(names[i]);
            if (!user.isFree(day, start, end)) {
                allAvailable = false;
            } else {
                i++;
            }
        }
        return allAvailable;
    }

    /**
     * Checks if a certain user is available for an event that is being created
     * @param name Name of the user being checked
     * @param day Day that the event is placed
     * @param startingHour Hour the event starts
     * @param endingHour Hour the event ends
     * @return true if he is available, false if he isn't
     * @pre name != null && day >= 1 && day <= 5 &&  startingHour >= 8 &&
     *      startingHour <= 19 && endingHour >= 9 && endingHour <= 20 && userExists(name)
     */
    public boolean isAvailable(String name, int day, int startingHour, int endingHour) {
        User user = findUser(name);
        return user.isFree(day, startingHour, endingHour);
    }

    /**
     * @return number of events that have been created
     */
    public int getNmbOfEvents(){
        return nmbOfEvents;
    }
}

