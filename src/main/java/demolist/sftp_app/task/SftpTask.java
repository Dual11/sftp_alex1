package demolist.sftp_app.task;
import demolist.sftp_app.service.SftpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SftpTask implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(SftpTask.class);

    private final SftpService sftpService;

    public SftpTask(SftpService sftpService) {
        this.sftpService = sftpService;
    }

    @Override
    public void run(String... args) throws Exception {
        logger.info("=== INICIANDO SUBIDA SFTP ===");
        try {
            sftpService.uploadFile("src/main/resources/archivo/prueba.txt");
            logger.info("=== COMPLETADO ===");
        } catch (Exception e) {
            logger.error("=== ERROR ===", e);
            System.exit(1);
        }
    }
}

