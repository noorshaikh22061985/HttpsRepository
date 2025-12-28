package com.example.demo.thymeleaf;

import org.thymeleaf.dialect.AbstractProcessorDialect;
import org.thymeleaf.processor.IProcessor;
import java.util.Set;
import java.util.HashSet;

public class CustomDialect extends AbstractProcessorDialect {

    public CustomDialect() {
        super("Entelens Dialect", "entelens7", 1000);
    }

    @Override
    public Set<IProcessor> getProcessors(String dialectPrefix) {
        Set<IProcessor> processors = new HashSet<>();
        processors.add(new WorldShowcaseTagProcessor(dialectPrefix));
        return processors;
    }
}
