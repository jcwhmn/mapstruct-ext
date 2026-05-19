package com.jcwhmn.processor;

import com.jcwhmn.annotations.Direction;
import com.jcwhmn.annotations.MapperAuto;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@SupportedAnnotationTypes("com.jcwhmn.annotations.MapperAuto")
@SupportedSourceVersion(SourceVersion.RELEASE_8)
public class MapStructExtensionProcessor extends AbstractProcessor {
    private MapperAutoAnnotationParser annotationParser;
    private MapperCodeGenerator codeGenerator;

    @Override
    public synchronized void init(ProcessingEnvironment processingEnv) {
        super.init(processingEnv);
        this.annotationParser = new MapperAutoAnnotationParser(processingEnv);
        this.codeGenerator = new MapperCodeGenerator(processingEnv);
        processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE, "MapStructExtensionProcessor initialized");
    }

    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        if (roundEnv.processingOver()) {
            processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE, "Processing complete, skipping round");
            return true;
        }

        List<MapperInfo> mappersToGenerate = new ArrayList<>();

        for (Element element : roundEnv.getElementsAnnotatedWith(MapperAuto.class)) {
            try {
                MapperInfo mapperInfo = annotationParser.parse(element);
                mappersToGenerate.add(mapperInfo);
                processingEnv.getMessager().printMessage(Diagnostic.Kind.NOTE,
                    "Parsed @MapperAuto: " + mapperInfo);
            } catch (Exception e) {
                processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR,
                    "Failed to parse @MapperAuto: " + e.getMessage(), element);
            }
        }

        for (MapperInfo mapperInfo : mappersToGenerate) {
            try {
                codeGenerator.generate(mapperInfo);
            } catch (IOException e) {
                processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR,
                    "Failed to generate mapper: " + e.getMessage(), mapperInfo.getAnnotatedElement());
            }
        }

        return true;
    }
}
