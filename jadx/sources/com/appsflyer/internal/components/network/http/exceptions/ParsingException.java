package com.appsflyer.internal.components.network.http.exceptions;

import com.appsflyer.internal.AFe1ySDK;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ParsingException extends IOException {
    private final AFe1ySDK<String> getRevenue;

    public ParsingException(String str, Throwable th, AFe1ySDK<String> aFe1ySDK) {
        super(str, th);
        this.getRevenue = aFe1ySDK;
    }

    public AFe1ySDK<String> getRawResponse() {
        return this.getRevenue;
    }
}
