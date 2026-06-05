package org.localts.model;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lombok.*;
import org.localts.exception.AuthenticationException;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EntitlementsResponse {

    private static final Set<String> SOURCES = Set.of("GAMEPASS", "PURCHASE", "MC_PURCHASE");
    private Map<String, String> entitlements;

    public static EntitlementsResponse fromJson(JsonObject json) {
        EntitlementsResponse entitlementsResponse = new EntitlementsResponse();

        if (!json.has("items")) {
            throw new AuthenticationException("Couldn't receive entitlements");
        }

        entitlementsResponse.setEntitlements(json.getAsJsonArray("items")
                .asList()
                .stream()
                .map(JsonElement::getAsJsonObject)
                .collect(Collectors.toMap(
                        obj -> obj.get("name").getAsString(),
                        obj -> obj.get("source").getAsString()
                ))
        );

        return entitlementsResponse;
    }

    public boolean checkOwnership() {
        return entitlements.entrySet()
                .stream()
                .anyMatch(entry -> entry.getKey().contains("minecraft") && SOURCES.contains(entry.getValue()));
    }

}
