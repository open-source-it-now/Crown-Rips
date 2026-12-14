package com.facebook;

import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6124U;
import p454l0.C8143a;

/* JADX INFO: renamed from: com.facebook.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4340c0 {

    /* JADX INFO: renamed from: d */
    public static final a f17375d = new a(null);

    /* JADX INFO: renamed from: e */
    private static volatile C4340c0 f17376e;

    /* JADX INFO: renamed from: a */
    private final C8143a f17377a;

    /* JADX INFO: renamed from: b */
    private final C4338b0 f17378b;

    /* JADX INFO: renamed from: c */
    private C4336a0 f17379c;

    /* JADX INFO: renamed from: com.facebook.c0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized C4340c0 m19253a() {
            C4340c0 c4340c0;
            try {
                if (C4340c0.f17376e == null) {
                    C8143a c8143aM35083b = C8143a.m35083b(C4322M.m19014m());
                    Intrinsics.checkNotNullExpressionValue(c8143aM35083b, "getInstance(applicationContext)");
                    C4340c0.f17376e = new C4340c0(c8143aM35083b, new C4338b0());
                }
                c4340c0 = C4340c0.f17376e;
                if (c4340c0 == null) {
                    Intrinsics.m34635t("instance");
                    c4340c0 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return c4340c0;
        }

        private a() {
        }
    }

    public C4340c0(C8143a localBroadcastManager, C4338b0 profileCache) {
        Intrinsics.checkNotNullParameter(localBroadcastManager, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(profileCache, "profileCache");
        this.f17377a = localBroadcastManager;
        this.f17378b = profileCache;
    }

    /* JADX INFO: renamed from: e */
    private final void m19248e(C4336a0 c4336a0, C4336a0 c4336a1) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", c4336a0);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", c4336a1);
        this.f17377a.m35086d(intent);
    }

    /* JADX INFO: renamed from: g */
    private final void m19249g(C4336a0 c4336a0, boolean z10) {
        C4336a0 c4336a1 = this.f17379c;
        this.f17379c = c4336a0;
        if (z10) {
            if (c4336a0 != null) {
                this.f17378b.m19245c(c4336a0);
            } else {
                this.f17378b.m19243a();
            }
        }
        if (C6124U.m26090e(c4336a1, c4336a0)) {
            return;
        }
        m19248e(c4336a1, c4336a0);
    }

    /* JADX INFO: renamed from: c */
    public final C4336a0 m19250c() {
        return this.f17379c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m19251d() {
        C4336a0 c4336a0M19244b = this.f17378b.m19244b();
        if (c4336a0M19244b == null) {
            return false;
        }
        m19249g(c4336a0M19244b, false);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m19252f(C4336a0 c4336a0) {
        m19249g(c4336a0, true);
    }
}
