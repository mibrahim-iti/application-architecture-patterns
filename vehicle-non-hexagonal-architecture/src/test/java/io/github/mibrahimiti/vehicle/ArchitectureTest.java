package io.github.mibrahimiti.vehicle;

import static com.tngtech.archunit.core.importer.ImportOption.Predefined.DO_NOT_INCLUDE_TESTS;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import org.junit.jupiter.api.Test;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;

/**
 * The rules of plain layers: controller, service, repository. The build fails when a class breaks one.
 */
class ArchitectureTest {
  private static final String ROOT = "io.github.mibrahimiti.vehicle";
  private static final String CONTROLLER = ROOT + ".controller..";
  private static final String REPOSITORY = ROOT + ".repository..";
  private static final String SERVICE = ROOT + ".service..";
  private static final JavaClasses PRODUCTION_CLASSES = new ClassFileImporter().withImportOption(DO_NOT_INCLUDE_TESTS).importPackages(ROOT);

  @Test
  void shouldCallTheRepositoryOnlyFromTheService() {
    noClasses().that().resideInAPackage(CONTROLLER).should().dependOnClassesThat().resideInAPackage(REPOSITORY).check(PRODUCTION_CLASSES);
  }

  @Test
  void shouldNotCallBackToAnOuterLayer() {
    noClasses().that().resideInAPackage(SERVICE).should().dependOnClassesThat().resideInAPackage(CONTROLLER).check(PRODUCTION_CLASSES);
    noClasses().that().resideInAPackage(REPOSITORY).should().dependOnClassesThat().resideInAnyPackage(CONTROLLER, SERVICE).check(PRODUCTION_CLASSES);
  }
}
