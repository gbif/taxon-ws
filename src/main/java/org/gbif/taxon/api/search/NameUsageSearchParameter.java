package org.gbif.taxon.api.search;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import life.catalogue.api.vocab.*;
import org.gbif.api.model.common.search.SearchParameter;
import org.gbif.api.model.common.search.SearchParameterFormat;
import org.gbif.nameparser.api.NameType;
import org.gbif.nameparser.api.NomCode;
import org.gbif.nameparser.api.Rank;

import java.util.UUID;


@JsonDeserialize(
  as = NameUsageSearchParameter.class
)
public enum NameUsageSearchParameter implements SearchParameter {
  /**
   * A taxonID that searches on the entire classification of a Taxon or its Synonyms. E.g. searching by the taxonID for Coleoptera should
   * return all name usages within that beetle order, including synonyms.
   */
  TAXON_ID(String.class, life.catalogue.api.search.NameUsageSearchParameter.TAXON_ID),
  DATASET_KEY(UUID.class, life.catalogue.api.search.NameUsageSearchParameter.DATASET_KEY),
  TAXON_RANK(Rank.class, life.catalogue.api.search.NameUsageSearchParameter.RANK),
  TAXONOMIC_STATUS(TaxonomicStatus.class, life.catalogue.api.search.NameUsageSearchParameter.STATUS),
  EXTINCT(Boolean.class, life.catalogue.api.search.NameUsageSearchParameter.EXTINCT),
  ENVIRONMENT(Environment.class, life.catalogue.api.search.NameUsageSearchParameter.ENVIRONMENT),
  TAXONOMIC_GROUP(TaxGroup.class, life.catalogue.api.search.NameUsageSearchParameter.GROUP),
  NOMENCLATURAL_CODE(NomCode.class, life.catalogue.api.search.NameUsageSearchParameter.NOM_CODE),
  NAME_TYPE(NameType.class, life.catalogue.api.search.NameUsageSearchParameter.NAME_TYPE),
  AUTHOR(String.class, life.catalogue.api.search.NameUsageSearchParameter.AUTHORSHIP),
  YEAR(String.class, life.catalogue.api.search.NameUsageSearchParameter.AUTHORSHIP_YEAR),
  ISSUE(Issue.class, life.catalogue.api.search.NameUsageSearchParameter.ISSUE),
  ORIGIN(Origin.class, life.catalogue.api.search.NameUsageSearchParameter.ORIGIN);

  private final Class<?> type;
  private final life.catalogue.api.search.NameUsageSearchParameter clbParam;

  private NameUsageSearchParameter(Class<?> type, life.catalogue.api.search.NameUsageSearchParameter clbParam) {
    this.type = type;
    this.clbParam = clbParam;
  }

  public Class<?> type() {
    return this.type;
  }

  /**
   * No string format restriction is applied by the GBIF SearchTypeValidator,
   * matching gbif-api's own checklistbank NameUsageSearchParameter.
   */
  @Override
  public SearchParameterFormat format() {
    return null;
  }

  public life.catalogue.api.search.NameUsageSearchParameter toClb() {
    return clbParam;
  }
}
