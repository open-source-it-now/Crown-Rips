package com.appsflyer.internal;

import com.appsflyer.internal.components.network.http.ResponseNetwork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class AFe1ySDK<Body> implements ResponseNetwork<Body> {
    public final AFd1dSDK AFAdRevenueData;
    private final Body getCurrencyIso4217Code;
    final Map<String, List<String>> getMediationNetwork;
    final boolean getMonetizationNetwork;
    final int getRevenue;

    public AFe1ySDK(Body body, int i10, boolean z10, Map<String, List<String>> map, AFd1dSDK aFd1dSDK) {
        this.getCurrencyIso4217Code = body;
        this.getRevenue = i10;
        this.getMonetizationNetwork = z10;
        this.getMediationNetwork = new HashMap(map);
        this.AFAdRevenueData = aFd1dSDK;
    }

    public final String AFAdRevenueData(String str) {
        List<String> headerField = getHeaderField(str);
        if (headerField == null || headerField.isEmpty()) {
            return null;
        }
        Iterator<String> it = headerField.iterator();
        StringBuilder sb2 = new StringBuilder(it.next());
        while (it.hasNext()) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        return sb2.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AFe1ySDK aFe1ySDK = (AFe1ySDK) obj;
        if (this.getRevenue == aFe1ySDK.getRevenue && this.getMonetizationNetwork == aFe1ySDK.getMonetizationNetwork && this.getCurrencyIso4217Code.equals(aFe1ySDK.getCurrencyIso4217Code) && this.getMediationNetwork.equals(aFe1ySDK.getMediationNetwork)) {
            return this.AFAdRevenueData.equals(aFe1ySDK.AFAdRevenueData);
        }
        return false;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public Body getBody() {
        return this.getCurrencyIso4217Code;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public List<String> getHeaderField(String str) {
        for (String str2 : this.getMediationNetwork.keySet()) {
            if (str2 != null && str2.equalsIgnoreCase(str)) {
                return this.getMediationNetwork.get(str2);
            }
        }
        return null;
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public int getStatusCode() {
        return this.getRevenue;
    }

    public int hashCode() {
        return (((((((this.getCurrencyIso4217Code.hashCode() * 31) + this.getRevenue) * 31) + (this.getMonetizationNetwork ? 1 : 0)) * 31) + this.getMediationNetwork.hashCode()) * 31) + this.AFAdRevenueData.hashCode();
    }

    @Override // com.appsflyer.internal.components.network.http.ResponseNetwork
    public boolean isSuccessful() {
        return this.getMonetizationNetwork;
    }
}
