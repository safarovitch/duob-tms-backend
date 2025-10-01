package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@Builder
public class ImageResponse {
    String name;

    public ImageResponse(String name) {
        this.name = name;
    }
}
