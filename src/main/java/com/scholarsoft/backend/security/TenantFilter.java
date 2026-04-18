package com.scholarsoft.backend.security;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.UUID;

@Component
public class TenantFilter implements Filter {

    private static final String TENANT_HEADER = "X-Tenant-ID";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) 
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        String tenantHeader = req.getHeader(TENANT_HEADER);

        if (tenantHeader != null && !tenantHeader.isEmpty()) {
            try {
                TenantContext.setCurrentTenant(UUID.fromString(tenantHeader));
            } catch (IllegalArgumentException e) {
                // Invalid UUID format
                TenantContext.clear();
            }
        } else {
            TenantContext.clear();
        }

        try {
            chain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
