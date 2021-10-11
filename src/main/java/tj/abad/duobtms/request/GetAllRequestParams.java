package tj.abad.duobtms.request;

import lombok.Data;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
    private Map<String, Object> extraParams = new HashMap();

    public PageRequest page() {
        return PageRequest.of(page - 1, size, sort());
    }

    private String property(String it) {
        return it.substring(0, it.indexOf(","));
    }

    private String direction(String it) {
        return it.substring(it.indexOf(",") + 1);
    }

    private Sort sort() {
        Sort sortQuery = null;
        for (String it : sort) {
            var currentSort = direction(it).equals("asc") ? Sort.by(property(it)).ascending()
                    : Sort.by(property(it)).descending();
            if (sortQuery == null) {
                sortQuery = currentSort;
            } else {
                sortQuery.and(currentSort);
            }
        }
        return sortQuery;
    }
}
