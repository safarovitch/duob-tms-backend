package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonProperty;

public interface ProductProjection extends CommonProjection {

    String getName();

    @JsonProperty(value = "defaultValue")
    boolean getdefault_value();
}
