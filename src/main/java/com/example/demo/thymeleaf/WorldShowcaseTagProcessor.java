package com.example.demo.thymeleaf;

import org.thymeleaf.context.ITemplateContext;
import org.thymeleaf.model.IModel;
import org.thymeleaf.model.IModelFactory;
import org.thymeleaf.processor.element.AbstractElementTagProcessor;
import org.thymeleaf.processor.element.IElementTagStructureHandler;
import org.thymeleaf.templatemode.TemplateMode;

public class WorldShowcaseTagProcessor extends AbstractElementTagProcessor {

    private static final String TAG_NAME = "world-showcase";
    private static final int PRECEDENCE = 1000;

    public WorldShowcaseTagProcessor(String dialectPrefix) {
        super(
            TemplateMode.HTML, // HTML mode
            dialectPrefix,     // prefix: entelens7
            TAG_NAME,          // tag name: world-showcase
            true,              // apply dialect prefix to tag
            null,
            false,
            PRECEDENCE
        );
    }

    @Override
    protected void doProcess(ITemplateContext context, 
                             org.thymeleaf.model.IProcessableElementTag tag,
                             IElementTagStructureHandler structureHandler) {
        IModelFactory modelFactory = context.getModelFactory();
        IModel model = modelFactory.createModel();

        // Add 3 example world images
        model.add(modelFactory.createStandaloneElementTag("img", "src", "/images/Futuristic-global-cloud-network-at-twilight.jpeg"));
        model.add(modelFactory.createStandaloneElementTag("img", "src", "/images/Futuristic-smart-city-at-night.jpeg"));
        model.add(modelFactory.createStandaloneElementTag("img", "src", "/images/Global-network-of-microsystems-and-data.jpeg"));

        structureHandler.replaceWith(model, false);
    }
}
