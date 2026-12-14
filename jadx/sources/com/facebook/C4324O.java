package com.facebook;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4324O extends C5106z {

    /* JADX INFO: renamed from: d */
    public static final a f17267d = new a(null);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    private final C4306C f17268c;

    /* JADX INFO: renamed from: com.facebook.O$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4324O(C4306C requestError, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(requestError, "requestError");
        this.f17268c = requestError;
    }

    /* JADX INFO: renamed from: c */
    public final C4306C m19029c() {
        return this.f17268c;
    }

    @Override // com.facebook.C5106z, java.lang.Throwable
    public String toString() {
        String str = "{FacebookServiceException: httpResponseCode: " + this.f17268c.m18953k() + ", facebookErrorCode: " + this.f17268c.m18945c() + ", facebookErrorType: " + this.f17268c.m18947e() + ", message: " + this.f17268c.m18946d() + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}
