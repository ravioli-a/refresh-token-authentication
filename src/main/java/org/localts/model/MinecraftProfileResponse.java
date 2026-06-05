package org.localts.model;

import com.google.gson.JsonObject;
import lombok.*;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class MinecraftProfileResponse {

    private String username;
    private UUID uuid;
    private Set<String> capes;

    public static MinecraftProfileResponse fromJson(JsonObject json) {
        MinecraftProfileResponse profile = new MinecraftProfileResponse();

        profile.setUsername(json.get("name").getAsString());
        profile.setUuid(UUID.fromString(dashedUUID(json.get("id").getAsString())));

        if (json.has("capes") && json.get("capes").isJsonArray()) {
            profile.setCapes(json.get("capes").getAsJsonArray()
                    .asList()
                    .stream()
                    .map(jsonElement -> jsonElement.getAsJsonObject().get("alias").getAsString())
                    .collect(Collectors.toSet())
            );
        }

        return profile;
    }

    private static String dashedUUID(String input) {
        return input.replaceAll("(.{8})(.{4})(.{4})(.{4})(.{12})", "$1-$2-$3-$4-$5");
    }

}
