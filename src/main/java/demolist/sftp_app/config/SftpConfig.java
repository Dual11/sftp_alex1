package demolist.sftp_app.config;



import org.springframework.context.annotation.Configuration;
import org.springframework.boot.context.properties.ConfigurationProperties;
import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "sftp")
@Data
public class SftpConfig {
    private String host;
    private int port;
    private String user;
    private String password;
    private String remoteDirectory;
    private String private_key_path;
}
