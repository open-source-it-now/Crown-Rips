package com.optimove.android.optimobile;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InAppMessageInterceptor {
    default long getTimeoutMs() {
        return 5000L;
    }

    void processMessage(JSONObject jSONObject, InAppMessageInterceptorCallback inAppMessageInterceptorCallback);
}
