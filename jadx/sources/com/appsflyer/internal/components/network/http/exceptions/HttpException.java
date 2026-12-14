package com.appsflyer.internal.components.network.http.exceptions;

import com.appsflyer.internal.AFd1dSDK;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class HttpException extends IOException {
    private final AFd1dSDK getRevenue;

    public HttpException(Throwable th, AFd1dSDK aFd1dSDK) {
        super(th.getMessage(), th);
        this.getRevenue = aFd1dSDK;
    }

    public AFd1dSDK getMetrics() {
        return this.getRevenue;
    }
}
