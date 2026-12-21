package com.iqkv.foundation.tenancy;

import java.util.List;

/**
 * SPI for resolving all tenant keys that require Liquibase schema migrations on startup.
 *
 * <p>Implementing services register a bean of this type to instruct
 * {@link TenantLiquibaseRunner} which tenant schemas to migrate when the application starts.
 * This covers the <em>ongoing upgrade</em> case: when a new changeset is deployed, every
 * existing tenant schema is migrated automatically on the next startup.
 *
 * <p>Each service should implement this interface according to its own data model:
 * <ul>
 *   <li><b>IAM service</b> — query {@code public.tenants} for active/provisioning tenants.</li>
 *   <li><b>Other services</b> — query {@code information_schema.schemata} for schemas
 *       matching the {@code t_} prefix that were already provisioned in that service's DB.</li>
 * </ul>
 *
 * <p>If no bean is registered, {@link TenancyAutoConfiguration} provides a no-op implementation
 * that returns an empty list, preserving backwards-compatible behaviour.
 *
 * @see TenantLiquibaseRunner
 */
public interface TenantKeyProvider {

  /**
   * Returns the list of tenant keys whose schemas should be migrated on startup.
   * The list may be empty but must not be {@code null}.
   *
   * @return tenant keys (without the {@code t_} schema prefix)
   */
  List<String> findAllTenantKeys();
}
