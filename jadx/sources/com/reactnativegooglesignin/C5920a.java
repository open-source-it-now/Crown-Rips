package com.reactnativegooglesignin;

import com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: renamed from: com.reactnativegooglesignin.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5920a {

    /* JADX INFO: renamed from: a */
    private String f22698a;

    /* JADX INFO: renamed from: b */
    private String f22699b;

    public C5920a(Exception e10, String str) {
        String statusCodeString;
        Intrinsics.checkNotNullParameter(e10, "e");
        String localizedMessage = e10.getLocalizedMessage();
        localizedMessage = localizedMessage == null ? e10.getMessage() : localizedMessage;
        if (!(e10 instanceof ApiException)) {
            if (!(e10 instanceof UnsupportedApiCallException)) {
                this.f22698a = str;
                this.f22699b = localizedMessage;
                return;
            }
            this.f22698a = str;
            this.f22699b = localizedMessage + " Make sure you have the latest version of Google Play Services installed.";
            return;
        }
        ApiException apiException = (ApiException) e10;
        int statusCode = apiException.getStatusCode();
        if (localizedMessage == null || localizedMessage.length() <= 10 || localizedMessage == null) {
            statusCodeString = GoogleSignInStatusCodes.getStatusCodeString(statusCode);
            Intrinsics.checkNotNullExpressionValue(statusCodeString, "getStatusCodeString(...)");
        } else {
            statusCodeString = new Regex(statusCode + ": ").m34836f(localizedMessage, "");
        }
        this.f22698a = String.valueOf((statusCode == 12501 || apiException.getStatus().isCanceled()) ? 12501 : statusCode);
        this.f22699b = statusCodeString;
    }

    /* JADX INFO: renamed from: a */
    public final String m25353a() {
        return this.f22698a;
    }

    /* JADX INFO: renamed from: b */
    public final String m25354b() {
        return this.f22699b;
    }
}
