package com.facebook.react.views.text;

import android.text.Spanned;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.text.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4959e {

    /* JADX INFO: renamed from: f */
    public static final a f19772f = new a(null);

    /* JADX INFO: renamed from: a */
    private final Spanned f19773a;

    /* JADX INFO: renamed from: b */
    private final int f19774b;

    /* JADX INFO: renamed from: c */
    private final int f19775c;

    /* JADX INFO: renamed from: d */
    private final int f19776d;

    /* JADX INFO: renamed from: e */
    private final int f19777e;

    /* JADX INFO: renamed from: com.facebook.react.views.text.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4959e m21679a(Spanned text, int i10, int i11, int i12, int i13) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new C4959e(text, i10, i11, i12, i13);
        }

        private a() {
        }
    }

    public C4959e(Spanned text, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.f19773a = text;
        this.f19774b = i10;
        this.f19775c = i11;
        this.f19776d = i12;
        this.f19777e = i13;
    }

    /* JADX INFO: renamed from: a */
    public final int m21674a() {
        return this.f19774b;
    }

    /* JADX INFO: renamed from: b */
    public final int m21675b() {
        return this.f19777e;
    }

    /* JADX INFO: renamed from: c */
    public final Spanned m21676c() {
        return this.f19773a;
    }

    /* JADX INFO: renamed from: d */
    public final int m21677d() {
        return this.f19775c;
    }

    /* JADX INFO: renamed from: e */
    public final int m21678e() {
        return this.f19776d;
    }
}
