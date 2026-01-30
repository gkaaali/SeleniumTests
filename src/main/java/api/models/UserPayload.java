package api.models;

import lombok.Builder;
import lombok.Data;
import utils.FakerUtils;

@Data
@Builder
public class UserPayload {
    @Builder.Default
    private String name = FakerUtils.generateFirstName();

    @Builder.Default
    private String job = FakerUtils.generateJobTitle();
}