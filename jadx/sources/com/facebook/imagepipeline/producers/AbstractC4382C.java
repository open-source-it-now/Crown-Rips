package com.facebook.imagepipeline.producers;

import android.net.Uri;
import p135L2.C1302b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4382C {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4433n f17705a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4410b0 f17706b;

    /* JADX INFO: renamed from: c */
    private long f17707c = 0;

    /* JADX INFO: renamed from: d */
    private int f17708d;

    /* JADX INFO: renamed from: e */
    private C1302b f17709e;

    public AbstractC4382C(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        this.f17705a = interfaceC4433n;
        this.f17706b = interfaceC4410b0;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC4433n m19472a() {
        return this.f17705a;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4410b0 m19473b() {
        return this.f17706b;
    }

    /* JADX INFO: renamed from: c */
    public long m19474c() {
        return this.f17707c;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC4414d0 m19475d() {
        return this.f17706b.mo19658x0();
    }

    /* JADX INFO: renamed from: e */
    public int m19476e() {
        return this.f17708d;
    }

    /* JADX INFO: renamed from: f */
    public C1302b m19477f() {
        return this.f17709e;
    }

    /* JADX INFO: renamed from: g */
    public Uri m19478g() {
        return this.f17706b.mo19653h().m10936v();
    }

    /* JADX INFO: renamed from: h */
    public void m19479h(long j10) {
        this.f17707c = j10;
    }

    /* JADX INFO: renamed from: i */
    public void m19480i(int i10) {
        this.f17708d = i10;
    }

    /* JADX INFO: renamed from: j */
    public void m19481j(C1302b c1302b) {
        this.f17709e = c1302b;
    }
}
