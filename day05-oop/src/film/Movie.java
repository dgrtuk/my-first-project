package film;

public class Movie {
    private String title;
    private int id;
    private double score;
    private String director;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }
    public Movie(String title, int id, double score, String director) {
        this.title = title;
        this.id = id;
        this.score = score;
        this.director = director;
    }
    public Movie() {}
    @Override
    public String toString() {
        // return 拼接单个电影的所有属性，返回字符串
        return id + "\t" + score + "\t" + director + "\t" + title;
    }
}


