package gianmarte.u5w2d2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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

        public Blog(long id, String category, String title, String cover, String content, long avgTimeRead) {
            this.id = id;
            this.category = category;
            this.title = title;
            this.cover = cover;
            this.content = content;
            this.avgTimeRead = avgTimeRead;
        }

}


