package com.iqkv.foundation.tenancy;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.validation.annotation.Validated;

/**
 * Liquibase configuration properties for tenant-aware schema migrations.
 *
 * <p>The {@code upgradeExistingTenants} flag (default {@code true}) controls whether
 * {@link TenantLiquibaseRunner} iterates all tenant keys returned by the registered
 * {@link TenantKeyProvider} on startup and applies any pending Liquibase changesets to each
 * tenant schema. Set to {@code false} to disable the automatic upgrade scan — useful when
 * migrations are managed out-of-band (e.g. a dedicated migration job) or during initial
 * bootstrap before any tenant schemas exist.
 */
@Validated
@ConfigurationProperties(prefix = "iqkv.liquibase")
public record LiquibaseConfigurationProperties(
    @NotBlank String systemChangeLog,
    @NotBlank String tenantChangeLog,
    String contexts,
    List<String> bootstrapTenants,
    @DefaultValue("true") boolean upgradeExistingTenants) {
}
