package gianmarte.u5w2d2.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class NewBlogPayload {
    private String category;
    private String title;
    private String cover;
    private String content;
    private long avgTimeRead;
}
