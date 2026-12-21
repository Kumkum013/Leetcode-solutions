class MyCalendarTwo {

    List<int[]> bookings;
    List<int[]> overlaps;

    public MyCalendarTwo() {
        bookings = new ArrayList<>();
        overlaps = new ArrayList<>();
    }

    public boolean book(int startTime, int endTime) {

        // Step 1: Check triple booking
        for (int[] interval : overlaps) {

            int start = Math.max(startTime, interval[0]);
            int end = Math.min(endTime, interval[1]);

            if (start < end) {
                return false;
            }
        }

        // Step 2: Find double bookings
        for (int[] interval : bookings) {

            int start = Math.max(startTime, interval[0]);
            int end = Math.min(endTime, interval[1]);

            if (start < end) {
                overlaps.add(new int[]{start, end});
            }
        }

        // Step 3: Add the new booking
        bookings.add(new int[]{startTime, endTime});

        return true;
    }
}