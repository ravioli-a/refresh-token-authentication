A library which uses Microsoft OAuth refresh tokens to authenticate easily!
## Usage
```java
import org.localts.RefreshTokenAuthentication;
import org.localts.exception.AuthenticationException;
import model.org.localts.MinecraftProfileResponse;
import model.org.localts.MinecraftTokenResponse;

import java.io.IOException;

public class Example {

    public static void main(String[] args) {
        String refreshToken = "your-microsoft-oauth-refresh-token";

        try {
            // Exchange the refresh token for a Minecraft access token
            MinecraftTokenResponse token = RefreshTokenAuthentication.authenticateWithRefreshToken(refreshToken);

            if (!token.isSuccessful()) {
                System.out.println("Authentication failed: " + token.getError());
                return;
            }

            System.out.println("Access token: " + token.getAccessToken());
            System.out.println("Expires in: " + token.getExpiresIn() + " seconds");

            // Fetch the Minecraft profile (also verifies game ownership)
            MinecraftProfileResponse profile = RefreshTokenAuthentication.getMinecraftProfile(token);

            System.out.println("Username: " + profile.getUsername());
            System.out.println("UUID: " + profile.getUuid());
            System.out.println("Capes: " + profile.getCapes());
        } catch (IOException | AuthenticationException e) {
            e.printStackTrace();
        }
    }

}
```
