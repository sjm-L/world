package com.world.world;

public class WorldClock {
    private long totalMinutes;
    private final int minutesPerTick;

    private static final int MINUTES_PER_DAY = 24 * 60;
    private static final int DAYS_PER_SEASON = 30;
    private static final String[]SEASONS = {"봄", "여름", "가을", "겨울"};


    public WorldClock(long startMinutes, int minutesPerTick){
        this.totalMinutes = startMinutes;
        this.minutesPerTick = minutesPerTick;
    }

    public void tick() {
        totalMinutes += minutesPerTick;
    }

    @Override
    public String toString(){
        long minutesToday = totalMinutes % MINUTES_PER_DAY;
        long days = totalMinutes / MINUTES_PER_DAY;
        long year = days / (DAYS_PER_SEASON * SEASONS.length) + 1;

        int season = (int) (days / DAYS_PER_SEASON % SEASONS.length);
        long day = days % DAYS_PER_SEASON + 1;

        return "%d년 %s %d일 %02d : %02d".formatted(year, SEASONS[season], day, minutesToday / 60, minutesToday % 60);
    }
}
