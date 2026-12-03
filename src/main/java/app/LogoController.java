package app;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogoController {
    private static final Logger log = LogManager.getLogger(LogoController.class);
    private final LogoService service;

    public LogoController(LogoService service) {
        this.service = service;
    }

    @GetMapping("/api/logo")
    public Logo logo() {
        Logo logo = service.build();
        log.info("Отдаю логотип: линий {}, колец {}", logo.lines().size(), logo.rings().size());
        return logo;
    }
}
