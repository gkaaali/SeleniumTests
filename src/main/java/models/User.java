package models;

import lombok.Builder;
import lombok.Data;
import utils.FakerUtils;

@Data
@Builder
public class User {
    @Builder.Default
    private String username = FakerUtils.generateUsername();
    @Builder.Default
    private String password = FakerUtils.generatePassword();
}