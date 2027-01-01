package ExerciseNoAiGuide;
import java.util.Arrays;

class Novel implements Comparable<Novel> {
    private String title;
    private int pages;

    public Novel (String title, int pages){
        this.title = title;
        this.pages = pages;
    }

    public String getTitle(){
        return title;
    }

    public int getPages(){
        return pages;
    }

    @Override
    public int compareTo(Novel other){
        return Integer.compare(pages, other.pages);
    }
}

class NovelPractice {
    public static void main(String []args) {
        Novel [] novels = {
                new Novel("Dune", 600),
                new Novel("Emma", 450),
                new Novel("Holes", 230)

        };

        Novel shortestNovel = novels[0];

        for(Novel n : novels){
            if(n.compareTo(shortestNovel) < 0) {
                shortestNovel = n;
            }
        }
        Arrays.sort(novels);

        System.out.println("Shortest: " + shortestNovel.getTitle());

        for(Novel n : novels) {
            System.out.println(n.getTitle() + " " + n.getPages());
        }
    }
}