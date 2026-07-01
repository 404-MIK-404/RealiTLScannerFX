package com.mik.scanner.reality.tls.fx.service;


import com.mik.scanner.reality.tls.fx.model.internal.RealityScannerModel;
import com.mik.scanner.reality.tls.fx.session.UserScanFilter;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class FilterService {


    public boolean onFilterScan(List<UserScanFilter> filters, RealityScannerModel value) {
        return filters.stream().anyMatch(filter -> value.getCertDomain().contains(filter.getDomain()));
    }



}
