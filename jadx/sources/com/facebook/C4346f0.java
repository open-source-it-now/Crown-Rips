package com.facebook;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.f0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4346f0 extends FilterOutputStream implements InterfaceC4351g0 {

    /* JADX INFO: renamed from: a */
    private final C4330V f17397a;

    /* JADX INFO: renamed from: b */
    private final Map f17398b;

    /* JADX INFO: renamed from: c */
    private final long f17399c;

    /* JADX INFO: renamed from: d */
    private final long f17400d;

    /* JADX INFO: renamed from: e */
    private long f17401e;

    /* JADX INFO: renamed from: f */
    private long f17402f;

    /* JADX INFO: renamed from: i */
    private C4353h0 f17403i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4346f0(OutputStream out, C4330V requests, Map progressMap, long j10) {
        super(out);
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(requests, "requests");
        Intrinsics.checkNotNullParameter(progressMap, "progressMap");
        this.f17397a = requests;
        this.f17398b = progressMap;
        this.f17399c = j10;
        this.f17400d = C4322M.m18972C();
    }

    /* JADX INFO: renamed from: g */
    private final void m19262g(long j10) {
        C4353h0 c4353h0 = this.f17403i;
        if (c4353h0 != null) {
            c4353h0.m19275a(j10);
        }
        long j11 = this.f17401e + j10;
        this.f17401e = j11;
        if (j11 >= this.f17402f + this.f17400d || j11 >= this.f17399c) {
            m19263h();
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m19263h() {
        if (this.f17401e > this.f17402f) {
            for (C4330V.a aVar : this.f17397a.m19147q()) {
            }
            this.f17402f = this.f17401e;
        }
    }

    @Override // com.facebook.InterfaceC4351g0
    /* JADX INFO: renamed from: c */
    public void mo19258c(C4326Q c4326q) {
        this.f17403i = c4326q != null ? (C4353h0) this.f17398b.get(c4326q) : null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        Iterator it = this.f17398b.values().iterator();
        while (it.hasNext()) {
            ((C4353h0) it.next()).m19277c();
        }
        m19263h();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer);
        m19262g(buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] buffer, int i10, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        ((FilterOutputStream) this).out.write(buffer, i10, i11);
        m19262g(i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        ((FilterOutputStream) this).out.write(i10);
        m19262g(1L);
    }
}
