package br.com.Juan_J0rge.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteLoggerController {

    private Logger logger = LoggerFactory.getLogger(TesteLoggerController.class.getName());

    @GetMapping("/teste")
    public String testLogger() {
        logger.info("logger de informação");
        logger.debug("Logger de debug");
        logger.warn("Logger de warn");
        logger.error("Logger de error");

        return "loggers gerado com sucesso";
    }
}
