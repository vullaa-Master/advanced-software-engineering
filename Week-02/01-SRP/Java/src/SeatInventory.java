class SeatInventory {
    boolean available(Course course) {
        return course.seats > 0;
    }

    void take(Course course) {
        course.seats--;
    }
}
