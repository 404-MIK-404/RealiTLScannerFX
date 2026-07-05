package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.model.internal.RealityScannerModel;
import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
@AllArgsConstructor
public class FilterService {


    public boolean onFilterScan(List<UserScanFilter> filters, RealityScannerModel value) {
        return  filters.stream().anyMatch(filter ->
                matches(filter.getDomain(),value.getCertDomain())
        );
    }

    private boolean matches(String mask, String domain) {
        mask = mask.toLowerCase();
        domain = domain.toLowerCase();

        if (!mask.contains("*")) {
            return domain.equals(mask);
        }

        if (mask.startsWith("*.") && !mask.endsWith(".*")) {
            String suffix = mask.substring(1);
            return domain.endsWith(suffix);
        }

        if (!mask.startsWith("*.") && mask.endsWith(".*")) {
            String prefix = mask.substring(0, mask.length() - 2);
            return domain.startsWith(prefix);
        }

        if (mask.startsWith("*.") && mask.endsWith(".*")) {
            String middle = mask.substring(2, mask.length() - 2);
            return domain.contains("." + middle + ".");
        }

        return false;
    }

}
