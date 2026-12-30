package io.github.mibrahimiti.vehicle;

import static com.tngtech.archunit.core.importer.ImportOption.Predefined.DO_NOT_INCLUDE_TESTS;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import org.junit.jupiter.api.Test;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;

/**
 * The rules of the hexagonal style. The build fails when a class breaks one.
 */
class ArchitectureTest {
  private static final String ROOT = "io.github.mibrahimiti.vehicle";
  private static final String DOMAIN = ROOT + ".domain..";
  private static final String DOMAIN_SERVICES = ROOT + ".domain.service..";
  private static final String INBOUND = ROOT + ".adapters.inbound..";
  private static final String JAVA = "java..";
  private static final String OUTBOUND = ROOT + ".adapters.outbound..";
  private static final String PORTS = ROOT + ".ports..";
  private static final JavaClasses PRODUCTION_CLASSES = new ClassFileImporter().withImportOption(DO_NOT_INCLUDE_TESTS).importPackages(ROOT);

  @Test
  void shouldCallTheDomainOnlyThroughAPort() {
    noClasses().that().resideInAnyPackage(INBOUND, OUTBOUND).should().dependOnClassesThat().resideInAPackage(DOMAIN_SERVICES).check(PRODUCTION_CLASSES);
  }

  @Test
  void shouldKeepAdaptersApart() {
    noClasses().that().resideInAPackage(INBOUND).should().dependOnClassesThat().resideInAPackage(OUTBOUND).check(PRODUCTION_CLASSES);
    noClasses().that().resideInAPackage(OUTBOUND).should().dependOnClassesThat().resideInAPackage(INBOUND).check(PRODUCTION_CLASSES);
  }

  @Test
  void shouldKeepFrameworksOutOfTheDomainAndThePorts() {
    classes().that().resideInAnyPackage(DOMAIN, PORTS).should().onlyDependOnClassesThat().resideInAnyPackage(JAVA, DOMAIN, PORTS).check(PRODUCTION_CLASSES);
  }
}
