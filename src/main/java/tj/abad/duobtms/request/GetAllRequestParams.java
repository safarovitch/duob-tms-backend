package tj.abad.duobtms.request;

import lombok.Data;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.LinkedHashMap;
import java.util.List;

@Data
public class GetAllRequestParams {
    int size = 10;
    int page = 1;
    List<String> sort = List.of("id,desc");
    String projection = null;
    String search = "";
    List<Long> rolesId = List.of();

    public PageRequest page() {
        return PageRequest.of(page - 1, size);
    }
}
