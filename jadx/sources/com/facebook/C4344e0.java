package com.facebook;

import android.os.Handler;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.e0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4344e0 extends OutputStream implements InterfaceC4351g0 {

    /* JADX INFO: renamed from: a */
    private final Handler f17391a;

    /* JADX INFO: renamed from: b */
    private final Map f17392b = new HashMap();

    /* JADX INFO: renamed from: c */
    private C4326Q f17393c;

    /* JADX INFO: renamed from: d */
    private C4353h0 f17394d;

    /* JADX INFO: renamed from: e */
    private int f17395e;

    public C4344e0(Handler handler) {
        this.f17391a = handler;
    }

    @Override // com.facebook.InterfaceC4351g0
    /* JADX INFO: renamed from: c */
    public void mo19258c(C4326Q c4326q) {
        this.f17393c = c4326q;
        this.f17394d = c4326q != null ? (C4353h0) this.f17392b.get(c4326q) : null;
    }

    /* JADX INFO: renamed from: g */
    public final void m19259g(long j10) {
        C4326Q c4326q = this.f17393c;
        if (c4326q == null) {
            return;
        }
        if (this.f17394d == null) {
            C4353h0 c4353h0 = new C4353h0(this.f17391a, c4326q);
            this.f17394d = c4353h0;
            this.f17392b.put(c4326q, c4353h0);
        }
        C4353h0 c4353h1 = this.f17394d;
        if (c4353h1 != null) {
            c4353h1.m19276b(j10);
        }
        this.f17395e += (int) j10;
    }

    /* JADX INFO: renamed from: h */
    public final int m19260h() {
        return this.f17395e;
    }

    /* JADX INFO: renamed from: i */
    public final Map m19261i() {
        return this.f17392b;
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        m19259g(buffer.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        m19259g(i11);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        m19259g(1L);
    }
}
