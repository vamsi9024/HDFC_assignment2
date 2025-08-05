public class TrainingModule {
    private String title;
    private int durationInHrs;

    public String toString(){
        return "Training Module: "+getTitle()+" | Duration: "+getDurationInHrs()+" hrs";
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationInHrs() {
        return durationInHrs;
    }

    public void setDurationInHrs(int durationInHrs) {
        this.durationInHrs = durationInHrs;
    }


}
