package tj.abad.duobtms.request;

import lombok.Data;
import org.springframework.data.domain.PageRequest;
import org.springframework.format.annotation.DateTimeFormat;
import tj.abad.duobtms.database.model.ArticleType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Data
public class GetAllRequestParams {
    private int size = 10;
    private int page = 1;
    private String type;
    private List<String> sort = List.of("id,desc");
    private String startDate;
    private String endDate;
    private String search = "";
    private List<Long> rolesId = List.of();

    public PageRequest page() {
        return PageRequest.of(page - 1, size);
    }
}
