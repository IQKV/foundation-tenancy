package com.iqkv.foundation.tenancy;

/**
 * ThreadLocal holder for the current tenant key.
 * Must be cleared at the end of each request via {@link #clear()}.
 */
public final class TenantContext {

  private static final ThreadLocal<String> CURRENT_TENANT = new ThreadLocal<>();

  private TenantContext() {
  }

  /**
   * Sets the current tenant key for this thread.
   *
   * @param tenantKey the tenant key to set
   * @throws IllegalArgumentException if tenantKey is null or blank
   */
  public static void setCurrentTenant(final String tenantKey) {
    if (tenantKey == null || tenantKey.isBlank()) {
      throw new IllegalArgumentException("Tenant ID cannot be null or blank");
    }
    CURRENT_TENANT.set(tenantKey);
  }

  /**
   * Returns the current tenant key for this thread.
   *
   * @return the current tenant key
   * @throws IllegalStateException if no tenant context has been set
   */
  public static String getCurrentTenant() {
    final String tenantKey = CURRENT_TENANT.get();
    if (tenantKey == null) {
      throw new IllegalStateException("No tenant context set for current thread");
    }
    return tenantKey;
  }

  /**
   * Clears the current tenant context. Must be called in a finally block after each request.
   */
  public static void clear() {
    CURRENT_TENANT.remove();
  }
}
