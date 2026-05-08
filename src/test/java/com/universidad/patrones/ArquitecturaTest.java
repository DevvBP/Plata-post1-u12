package com.universidad.patrones;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

class ArquitecturaTest {

    private static JavaClasses clases;

    @BeforeAll
    static void cargarClases() {
        clases = new ClassFileImporter()
                .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
                .importPackages("com.universidad.patrones");
    }

    @Test
    @DisplayName("El dominio no debe depender del controlador ni de la infraestructura")
    void dominioNoDepiendeDeControladorNiInfrastructura() {
        ArchRule regla = noClasses()
                .that().resideInAPackage("..domain..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..controller..", "..infrastructure..");

        regla.check(clases);
    }

    @Test
    @DisplayName("Las clases Facade deben terminar con el sufijo Facade")
    void clasesFacadeDebenTerminarEnFacade() {
        ArchRule regla = classes()
                .that().resideInAPackage("..facade..")
                .should().haveSimpleNameEndingWith("Facade");

        regla.check(clases);
    }

    @Test
    @DisplayName("El controlador solo debe depender de la capa facade")
    void controladorSoloDependeDeFacade() {
        ArchRule regla = noClasses()
                .that().resideInAPackage("..controller..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..infrastructure..", "..domain.strategy..", "..domain.event..");

        regla.check(clases);
    }

    @Test
    @DisplayName("Las clases de estrategia deben implementar DescuentoStrategy")
    void estrategiasImplementanInterfaz() {
        ArchRule regla = classes()
                .that().resideInAPackage("..domain.strategy..")
                .and().haveSimpleNameNotEqualTo("DescuentoStrategy")
                .should().implement(
                        com.universidad.patrones.domain.strategy.DescuentoStrategy.class);

        regla.check(clases);
    }
}
