
package com.bondengine.risk.dto;

import java.math.BigDecimal;

public class RiskAnalysisResponse {

    private Long bondId;
    private String isin;
    private BigDecimal dirtyPrice;
    private BigDecimal macaulayDuration;
    private BigDecimal modifiedDuration;
    private BigDecimal convexity;
    private BigDecimal dv01;

    public Long getBondId() { return bondId; }
    public void setBondId(Long bondId) { this.bondId = bondId; }

    public String getIsin() { return isin; }
    public void setIsin(String isin) { this.isin = isin; }

    public BigDecimal getDirtyPrice() { return dirtyPrice; }
    public void setDirtyPrice(BigDecimal dirtyPrice) { this.dirtyPrice = dirtyPrice; }

    public BigDecimal getMacaulayDuration() { return macaulayDuration; }
    public void setMacaulayDuration(BigDecimal macaulayDuration) { this.macaulayDuration = macaulayDuration; }

    public BigDecimal getModifiedDuration() { return modifiedDuration; }
    public void setModifiedDuration(BigDecimal modifiedDuration) { this.modifiedDuration = modifiedDuration; }

    public BigDecimal getConvexity() { return convexity; }
    public void setConvexity(BigDecimal convexity) { this.convexity = convexity; }

    public BigDecimal getDv01() { return dv01; }
    public void setDv01(BigDecimal dv01) { this.dv01 = dv01; }
}
