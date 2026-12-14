package com.facebook;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.h0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4353h0 {

    /* JADX INFO: renamed from: a */
    private final Handler f17430a;

    /* JADX INFO: renamed from: b */
    private final C4326Q f17431b;

    /* JADX INFO: renamed from: c */
    private final long f17432c;

    /* JADX INFO: renamed from: d */
    private long f17433d;

    /* JADX INFO: renamed from: e */
    private long f17434e;

    /* JADX INFO: renamed from: f */
    private long f17435f;

    public C4353h0(Handler handler, C4326Q request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.f17430a = handler;
        this.f17431b = request;
        this.f17432c = C4322M.m18972C();
    }

    /* JADX INFO: renamed from: a */
    public final void m19275a(long j10) {
        long j11 = this.f17433d + j10;
        this.f17433d = j11;
        if (j11 >= this.f17434e + this.f17432c || j11 >= this.f17435f) {
            m19277c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19276b(long j10) {
        this.f17435f += j10;
    }

    /* JADX INFO: renamed from: c */
    public final void m19277c() {
        if (this.f17433d > this.f17434e) {
            this.f17431b.m19062o();
        }
    }
}
