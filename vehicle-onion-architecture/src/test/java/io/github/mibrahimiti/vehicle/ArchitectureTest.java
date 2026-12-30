package io.github.mibrahimiti.vehicle;

import static com.tngtech.archunit.base.DescribedPredicate.alwaysTrue;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAPackage;
import static com.tngtech.archunit.core.importer.ImportOption.Predefined.DO_NOT_INCLUDE_TESTS;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.library.Architectures.onionArchitecture;

import org.junit.jupiter.api.Test;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;

/**
 * The rules of the onion style: each layer knows only the layers inside it. The build fails when a class breaks one.
 */
class ArchitectureTest {
  private static final String ROOT = "io.github.mibrahimiti.vehicle";
  private static final String APPLICATION = ROOT + ".application..";
  private static final String CONFIGURATION = ROOT + ".infrastructure.conf..";
  private static final String DOMAIN = ROOT + ".domain..";
  private static final String JAVA = "java..";
  private static final JavaClasses PRODUCTION_CLASSES = new ClassFileImporter().withImportOption(DO_NOT_INCLUDE_TESTS).importPackages(ROOT);

  @Test
  void shouldKeepFrameworksOutOfTheDomain() {
    classes().that().resideInAPackage(DOMAIN).should().onlyDependOnClassesThat().resideInAnyPackage(JAVA, DOMAIN).check(PRODUCTION_CLASSES);
  }

  @Test
  void shouldKeepSpringOutOfTheApplication() {
    classes().that().resideInAPackage(APPLICATION)
        .should().onlyDependOnClassesThat().resideInAnyPackage(JAVA, "jakarta.validation..", DOMAIN, APPLICATION)
        .check(PRODUCTION_CLASSES);
  }

  /**
   * The configuration may know every layer, because it creates the objects and connects them.
   */
  @Test
  void shouldPointFromTheOutsideToTheInside() {
    onionArchitecture()
        .domainModels(ROOT + ".domain.exception..", ROOT + ".domain.models..", ROOT + ".domain.util..")
        .domainServices(ROOT + ".domain.repositories..", ROOT + ".domain.services..")
        .applicationServices(APPLICATION)
        .adapter("persistence", ROOT + ".infrastructure.persistence..")
        .adapter("rest", ROOT + ".presentation.rest..")
        .ignoreDependency(resideInAPackage(CONFIGURATION), alwaysTrue())
        .check(PRODUCTION_CLASSES);
  }
}
