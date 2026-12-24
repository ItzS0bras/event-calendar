/**
 * Authors: Miguel Aleixo Fernandes Nº74449 P9
 *          Francisco Pinheiro Sobral Nº74391 P9
 */

public class EventIterator
{
    private Event[] events;
    private int size;
    private int nextIndex;

    /**
     * Constructor of the class EventIterator
     * @param events Array with objects of class Event
     * @param size number of events in the array
     * @pre events != null && size >= 0
     */
    public EventIterator(Event[] events, int size)
    {
        this.events = events;
        this.size = size;
        nextIndex = 0;
    }

    /**
     * @return if nextIndex his smaller than size
     */
    public boolean hasNext()
    {
        return nextIndex < size;
    }

    /**
     * @return Object of the class Event in the position nextIndex and the updates nextIndex
     * @pre hasNext()
     */
    public Event next()
    {
        return events[nextIndex++];
    }
}
