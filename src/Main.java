public class Main {
    public static void main(String[] args) {
        Film film1 = new Film("Inception", "Sci-Fi", 148);
        Film film2 = new Film("Interstellar", "Sci-Fi", 169);


        Viewer viewer1 = new Viewer("Alex", 16);
        Viewer viewer2 = new Viewer("Maria", 17);


        Cinema cinema = new Cinema("Star Cinema", "Main Street 10");
        cinema.addFilm(film1);
        cinema.addFilm(film2);


        System.out.println(film1);
        System.out.println(film2);
        System.out.println(viewer1);
        System.out.println(viewer2);
        System.out.println(cinema);


        System.out.println("Films are equal: " + film1.equals(film2));
    }
}
class Film {
    private String title;
    private String genre;
    private int duration;

    public Film(String title, String genre, int duration) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Film{title='" + title + "', genre='" + genre + "', duration=" + duration + "}";
    }
}

class Viewer {
    private String name;
    private int age;

    public Viewer(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Viewer{name='" + name + "', age=" + age + "}";
    }
}

class Cinema {
    private String name;
    private String address;
    private Film[] films;
    private int filmCount;

    public Cinema(String name, String address) {
        this.name = name;
        this.address = address;
        this.films = new Film[10];
        this.filmCount = 0;
    }

    public void addFilm(Film film) {
        if (filmCount < films.length) {
            films[filmCount++] = film;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        String result = "Cinema{name='" + name + "', address='" + address + "', films=";
        for (int i = 0; i < filmCount; i++) {
            result += films[i].getTitle() + " ";
        }
        return result + "}";
    }
}
