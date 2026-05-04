public class Magazine extends Item {
    private int issueNumber;

    public Magazine () {
        super();
        this.issueNumber = 1;
    }
    public Magazine (int issueNumber) {
        super();
        if (issueNumber < 1) {this.issueNumber = 1;}
        else {this.issueNumber = issueNumber;}
    }

    @Override
    public String getDetails() {
        return String.format("Magazine: %f, Issue %d (%d)", getTitle(), issueNumber, getYear());
    }
}