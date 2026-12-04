package de.gematik.demis.pdfgen.test.helper;

/*-
 * #%L
 * pdfgen-service
 * %%
 * Copyright (C) 2025 - 2026 gematik GmbH
 * %%
 * Licensed under the EUPL, Version 1.2 or - as soon they will be approved by the
 * European Commission – subsequent versions of the EUPL (the "Licence").
 * You may not use this work except in compliance with the Licence.
 *
 * You find a copy of the Licence in the "Licence" file or at
 * https://joinup.ec.europa.eu/collection/eupl/eupl-text-eupl-12
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the Licence is distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either expressed or implied.
 * In case of changes by gematik find details in the "Readme" file.
 *
 * See the Licence for the specific language governing permissions and limitations under the Licence.
 *
 * *******
 *
 * For additional notes and disclaimer from gematik and in case of changes by gematik,
 * find details in the "Readme" file.
 * #L%
 */

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.parser.IParser;
import de.gematik.demis.fhirparserlibrary.FhirParser;
import de.gematik.demis.pdfgen.fhir.extract.FhirQueries;
import de.gematik.demis.pdfgen.receipt.common.service.transmittingsite.TransmittingSite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.apache.commons.io.IOUtils;
import org.hl7.fhir.r4.model.Address;
import org.hl7.fhir.r4.model.Bundle;
import org.hl7.fhir.r4.model.Observation;
import org.hl7.fhir.r4.model.Organization;
import org.hl7.fhir.r4.model.QuestionnaireResponse;

/** Helper Class for instantiating Fhir Resources for tests */
public final class FhirFactory {

  public static final String ORGANIZATION_RESOURCE_JSON =
      readResourceFile("bundles/organization.json");
  public static final String ORGANIZATION_RESOURCE_XML =
      readResourceFile("bundles/organization.xml");
  public static final String BED_OCCUPANCY_BUNDLE_JSON =
      readResourceFile("bundles/bedOccupancy/BedOccupancyBundle.json");
  public static final String BED_OCCUPANCY_BUNDLE_XML =
      readResourceFile("bundles/bedOccupancy/BedOccupancyBundle.xml");
  public static final String BED_OCCUPANCY_WITH_PROVENANCE_BUNDLE_JSON =
      readResourceFile("bundles/bedOccupancy/BedOccupancyBundleWithProvenanceAuthenticator.json");
  public static final String BED_OCCUPANCY_WITH_INVALID_PROVENANCE_BUNDLE_JSON =
      readResourceFile(
          "bundles/bedOccupancy/BedOccupancyBundleWithInvalidProvenanceAuthenticator.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV1_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv1.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_MISSING_BIRTHDATE_PLZ_LABORDERID_JSON =
      readResourceFile(
          "bundles/laboratoryReport/LaboratoryReportBundleDv2_missing_birthdate_plz_labOrderId.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITHOUT_RELATES_TO_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2_withoutRelatesTo.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITH_CONTACT_TEXT_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2_withContactText.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITH_DIFFERENT_TIME_ZONE_JSON =
      readResourceFile(
          "bundles/laboratoryReport/LaboratoryReportBundleDv2_withDifferentTimeZone.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_JSON_ANONYMOUS_PATIENT =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleBrokenPatient.json");
  public static final String LABORATORY_PARTICIPANT_REPORT_BUNDLE_DV2_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2_participantid.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_PATHOGENS_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2_pathogens.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITH_SUBMITTER =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundle_withSubmitter.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITH_REASON_FOR_TESTING =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundle_withReasonForTesting.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITH_PROVENANCE_BUNDID =
      readResourceFile(
          "bundles/laboratoryReport/LaboratoryReportBundleDv2WithProvenanceBundId.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITH_PROVENANCE_MUK =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2WithProvenanceMuk.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_WITH_MULTIPLE_SPECIMEN =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportDv2_multipleSpecimen.json");
  public static final String LABORATORY_REPORT_BUNDLE_WITH_MULTIPLE_SPECIMEN_AND_METHODS =
      readResourceFile(
          "bundles/laboratoryReport/LaboratoryReportBundle_MultipleSpecimenAndMethods.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2TRANSACTION_ID_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2_transactionId.json");
  public static final String LABORATORY_REPORT_BUNDLE_DV2_XML =
      readResourceFile("bundles/laboratoryReport/LaboratoryReportBundleDv2.xml");
  public static final String LABORATORY_REPORT_BUNDLE_SPECIAL_CASE_TEXT_IN_VALUE_OBSERV =
      readResourceFile("bundles/ValueTextExample.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundle.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_MISSING_BIRTHDATE_PLZ_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundle_missing_birthdate_plz.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_WITHOUT_LAB_SPECIMEN_TAKEN_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundle_withoutLabSpecimenTaken.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_WITHOUT_LAB_SPECIMEN_LAB_DETAILS_JSON =
      readResourceFile(
          "bundles/disease/DiseaseNotificationBundle_withoutLabSpecimenLabDetails.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_WITHOUT_RELATES_TO_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundle_withoutRelatesTo.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_WITH_CONTACT_NAME_TEXT_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundle_withContactNameText.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_HIV_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundleHiv.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_TOXD_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundleToxd.json");
  public static final String DISEASE_NOTIFICATION_BUNDLE_XML =
      readResourceFile("bundles/disease/DiseaseNotificationBundle.xml");
  public static final String DISEASE_NOTIFICATION_WITH_MISSING_POSTALCODE_BUNDLE_XML =
      readResourceFile("bundles/specialTestCases/DiseaseNotificationWithMissingPostalCode.xml");
  public static final String DISEASE_NOTIFICATION_WITH_PARTIAL_POSTALCODE_BUNDLE_XML =
      readResourceFile("bundles/specialTestCases/DiseaseNotificationWithPartialPostalCode.xml");
  public static final String DISEASE_NOTIFICATION_WITH_PROVENANCE_CERTIFICATE_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundleWithProvenanceCertificate.json");
  public static final String DISEASE_NOTIFICATION_WITH_PROVENANCE_MUK_BUNDLE_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundleWithProvenanceMuk.json");
  public static final String DISEASE_NOTIFICATION_WITH_EMPTY_FIELDS_JSON =
      readResourceFile("bundles/disease/DiseaseNotificationBundleWithEmptyFields.json");
  public static final String LABORATORY_NOTIFICATION_WITH_MISSING_BIRTHDAY =
      readResourceFile("bundles/specialTestCases/LaboratoryNotificationWithMissingBirthday.json");
  public static final String LABORATORY_NOTIFICATION_WITHOUT_SPECIMEN_STATUS =
      readResourceFile("bundles/specialTestCases/LaboratoryNotificationWithoutSpecimenStatus.json");
  public static final String LABORATORY_NOTIFICATION_WITHOUT_SPECIMEN_COLLECTION_TIME =
      readResourceFile(
          "bundles/specialTestCases/LaboratoryReportBundleDv2_pathogens_without_collectionTime.json");
  public static final String LABORATORY_NOTIFICATION_BUNDLE_QUANTITIES_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryNotificationBundleQuantities.json");
  public static final String LABORATORY_NOTIFICATION_BUNDLE_RATIO_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryNotificationBundleRatio.json");
  public static final String LABORATORY_NOTIFICATION_BUNDLE_RATIO_WITH_COMPARATOR_JSON =
      readResourceFile(
          "bundles/laboratoryReport/LaboratoryNotificationBundleRatioWithComparator.json");
  public static final String LABORATORY_NOTIFICATION_BUNDLE_RANGE_JSON =
      readResourceFile("bundles/laboratoryReport/LaboratoryNotificationBundleRange.json");
  public static final String EMPTY_BUNDLE_JSON = readResourceFile("bundles/EmptyBundle.json");

  private static final FhirParser FHIR_PARSER = new FhirParser(FhirContext.forR4());

  private FhirFactory() {
    // hidden
  }

  public static String convertJsonBundleToXml(String jsonBundle) {
    FhirContext ctx = FhirContext.forR4();
    IParser jsonParser = ctx.newJsonParser();
    IParser xmlParser = ctx.newXmlParser().setPrettyPrint(true);
    Bundle bundle = jsonParser.parseResource(Bundle.class, jsonBundle);
    return xmlParser.encodeResourceToString(bundle);
  }

  public static Bundle createBundle(String jsonBundle) {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(jsonBundle);
    } catch (Exception e) {
      throw new IllegalArgumentException("Could not instantiate FHIR bundle!", e);
    }
  }

  public static Bundle createBedOccupancyBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(BED_OCCUPANCY_BUNDLE_JSON);
    } catch (Exception e) {
      throw new IllegalStateException("Could not instantiate bed occupancy bundle for tests", e);
    }
  }

  public static Bundle createProvenanceBundle() {
    try {
      return (Bundle)
          FHIR_PARSER.parseFromJson(DISEASE_NOTIFICATION_WITH_PROVENANCE_CERTIFICATE_JSON);
    } catch (Exception e) {
      throw new IllegalStateException("Could not instantiate provenance bundle for tests", e);
    }
  }

  public static Bundle createLaboratoryParticipantReportBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(LABORATORY_PARTICIPANT_REPORT_BUNDLE_DV2_JSON);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory participant report bundle for tests", e);
    }
  }

  public static Bundle createLaboratoryReportTransactionIdBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(LABORATORY_REPORT_BUNDLE_DV2TRANSACTION_ID_JSON);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory report bundle for tests", e);
    }
  }

  public static Bundle createLaboratoryReportQuantitiesBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(LABORATORY_NOTIFICATION_BUNDLE_QUANTITIES_JSON);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory report bundle for quantities", e);
    }
  }

  public static Bundle createLaboratoryReportRatioBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(LABORATORY_NOTIFICATION_BUNDLE_RATIO_JSON);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory report bundle for ratio", e);
    }
  }

  public static Bundle createLaboratoryReportRangeBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(LABORATORY_NOTIFICATION_BUNDLE_RANGE_JSON);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory report bundle for range", e);
    }
  }

  public static Bundle createLaboratoryReportPathogensBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(LABORATORY_REPORT_BUNDLE_DV2_PATHOGENS_JSON);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory report bundle for tests", e);
    }
  }

  public static Bundle createDiseaseNotificationBundle() {
    return createDiseaseNotificationBundle(DISEASE_NOTIFICATION_BUNDLE_JSON);
  }

  public static Bundle createDiseaseNotificationBundle(String file) {
    try {
      if (file.startsWith("<")) {
        return (Bundle) FHIR_PARSER.parseFromXml(file);
      } else {
        return (Bundle) FHIR_PARSER.parseFromJson(file);
      }
    } catch (Exception e) {
      throw new IllegalStateException(
          "Failed to read disease notification bundle from file: " + file, e);
    }
  }

  public static Bundle createLaboratoryReportBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(LABORATORY_REPORT_BUNDLE_DV2_JSON);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory report bundle for tests", e);
    }
  }

  public static Bundle createLaboratoryReportBundleWithBrokenPatient() {
    try {
      return (Bundle)
          FHIR_PARSER.parseFromJson(LABORATORY_REPORT_BUNDLE_DV2_JSON_ANONYMOUS_PATIENT);
    } catch (Exception e) {
      throw new IllegalStateException(
          "Could not instantiate laboratory report bundle for tests", e);
    }
  }

  public static Bundle createEmptyBundle() {
    try {
      return (Bundle) FHIR_PARSER.parseFromJson(EMPTY_BUNDLE_JSON);
    } catch (Exception e) {
      throw new IllegalStateException("Could not instantiate empty bundle for tests", e);
    }
  }

  public static org.hl7.fhir.r4.model.Organization createFhirOrganization() {
    return organizationFromJSON(ORGANIZATION_RESOURCE_JSON);
  }

  public static org.hl7.fhir.r4.model.Organization organizationFromJSON(String json) {
    try {
      return (Organization) FHIR_PARSER.parseFromJson(json);
    } catch (Exception e) {
      throw new IllegalStateException("Could not instantiate bed occupancy bundle for tests", e);
    }
  }

  public static QuestionnaireResponse createDiseaseQuestionsCommonQuestionnaireResponse() {
    return createQuestionnaireResponse(
        "https://demis.rki.de/fhir/Questionnaire/DiseaseQuestionsCommon");
  }

  public static QuestionnaireResponse createCovidQuestionnaireResponse() {
    return createQuestionnaireResponse(
        "https://demis.rki.de/fhir/Questionnaire/DiseaseQuestionsCVDD");
  }

  public static QuestionnaireResponse createQuestionnaireResponse(String questionnaireId) {
    FhirQueries fhirQueries = new FhirQueries();
    Bundle bundle = createDiseaseNotificationBundle();
    return fhirQueries
        .findResources(
            bundle, QuestionnaireResponse.class, i -> questionnaireId.equals(i.getQuestionnaire()))
        .stream()
        .findFirst()
        .orElse(null);
  }

  public static Address createFhirAddress() {
    return createFhirOrganization().getAddressFirstRep();
  }

  public static Observation createPathogenDetectionObservation() {
    Observation observation = new Observation();
    observation.setId("observationId");
    return observation;
  }

  public static TransmittingSite createTransmittingSite() {
    return TransmittingSite.builder()
        .name("Test Gesundheitsamt")
        .department("Test Department")
        .email("test@test.com")
        .street("Teststraße")
        .place("Teststadt")
        .phone("")
        .fax("")
        .build();
  }

  public static String readResourceFile(String path) {
    try (InputStream is = FhirFactory.class.getClassLoader().getResourceAsStream(path)) {
      if (is == null) {
        throw new IllegalStateException("Failed to load resource " + path);
      }
      return IOUtils.toString(is, StandardCharsets.UTF_8);
    } catch (IOException e) {
      throw new IllegalStateException("Failed to load resource " + path, e);
    }
  }
}
