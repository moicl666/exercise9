public class Feedback {
    private int rating;
    private String comments;
    private String date;

    public Feedback() {
    }

    public Feedback(int rating, String comments, String date) {
        this.rating = rating;
        this.comments = comments;
        this.date = date;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Rating: " + rating + "/5, Comments: " + comments + ", Date: " + date;
    }
}
