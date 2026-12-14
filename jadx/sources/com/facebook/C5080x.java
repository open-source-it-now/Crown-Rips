package com.facebook;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5080x extends C5106z {

    /* JADX INFO: renamed from: e */
    public static final a f20199e = new a(null);
    public static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    private final int f20200c;

    /* JADX INFO: renamed from: d */
    private final String f20201d;

    /* JADX INFO: renamed from: com.facebook.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C5080x(String str, int i10, String str2) {
        super(str);
        this.f20200c = i10;
        this.f20201d = str2;
    }

    @Override // com.facebook.C5106z, java.lang.Throwable
    public String toString() {
        String str = "{FacebookDialogException: errorCode: " + this.f20200c + ", message: " + getMessage() + ", url: " + this.f20201d + "}";
        Intrinsics.checkNotNullExpressionValue(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}
