public class MovieManager {

    private String[] movies = new String[0];
    private int limit;

    public MovieManager(){
        this.limit = 5;

    }

    public MovieManager(int limit){

        this.limit = limit;
    }

    public void addMovie(String movie){
        String[] tmp = new String[this.movies.length +1];
        System.arraycopy(movies, 0, tmp, 0, movies.length);
        tmp[tmp.length-1] = movie;
        this.movies = tmp;

    }

    public String[] findAll(){
        return this.movies;
    }

    public String[] findLast(){

        int resultLength;
        if (this.movies.length < limit){
            resultLength = this.movies.length;
        } else {
            resultLength = limit;
        }

        String[]tmp = new String[resultLength];
        for (int i = 0; i < tmp.length; i++) {
            tmp[i] = movies [movies.length - 1 -i ];
        }
        return tmp;
    }
}
