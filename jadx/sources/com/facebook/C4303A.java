package com.facebook;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4303A extends C5106z {

    /* JADX INFO: renamed from: c */
    private final C4331W f17189c;

    public C4303A(C4331W c4331w, String str) {
        super(str);
        this.f17189c = c4331w;
    }

    @Override // com.facebook.C5106z, java.lang.Throwable
    public String toString() {
        C4331W c4331w = this.f17189c;
        C4306C c4306cM19158b = c4331w != null ? c4331w.m19158b() : null;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb2.append(message);
            sb2.append(" ");
        }
        if (c4306cM19158b != null) {
            sb2.append("httpResponseCode: ");
            sb2.append(c4306cM19158b.m18953k());
            sb2.append(", facebookErrorCode: ");
            sb2.append(c4306cM19158b.m18945c());
            sb2.append(", facebookErrorType: ");
            sb2.append(c4306cM19158b.m18947e());
            sb2.append(", message: ");
            sb2.append(c4306cM19158b.m18946d());
            sb2.append("}");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "errorStringBuilder.toString()");
        return string;
    }
}
