class MyCalendar {

    TreeMap<Integer, Integer> calendar;

    public MyCalendar() {
        calendar = new TreeMap<>();
    }

    public boolean book(int startTime, int endTime) {

        // Find the previous event
        Integer prev = calendar.floorKey(startTime);

        // Find the next event
        Integer next = calendar.ceilingKey(startTime);

        // Check overlap with previous event
        if (prev != null && calendar.get(prev) > startTime) {
            return false;
        }

        // Check overlap with next event
        if (next != null && next < endTime) {
            return false;
        }

        // Book the event
        calendar.put(startTime, endTime);

        return true;
    }
}