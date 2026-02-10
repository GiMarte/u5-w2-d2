package gianmarte.u5w2d2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Random;

@Getter
@Setter
@ToString
public class Blog {
        private long id;
        private String category;
        private String title;
        private String cover;
        private String content;
        private long avgTimeRead;

        public Blog(String category, String title, String cover, String content, long avgTimeRead) {

            this.category = category;
            this.title = title;
            this.cover = cover;
            this.content = content;
            this.avgTimeRead = avgTimeRead;
            Random rng = new Random();
            this.id = rng.nextInt(1,100000 );
        }

}


