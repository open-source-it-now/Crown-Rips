package com.facebook.imagepipeline.producers;

import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4411c implements InterfaceC4433n {

    /* JADX INFO: renamed from: a */
    private boolean f17857a = false;

    /* JADX INFO: renamed from: d */
    public static boolean m19659d(int i10) {
        return (i10 & 1) == 1;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m19660e(int i10) {
        return !m19659d(i10);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m19662l(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m19663m(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    /* JADX INFO: renamed from: n */
    public static int m19664n(int i10, int i11) {
        return i10 & (~i11);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4433n
    /* JADX INFO: renamed from: a */
    public synchronized void mo19665a() {
        if (this.f17857a) {
            return;
        }
        this.f17857a = true;
        try {
            mo6565f();
        } catch (Exception e10) {
            m19668j(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4433n
    /* JADX INFO: renamed from: b */
    public synchronized void mo19666b(float f10) {
        if (this.f17857a) {
            return;
        }
        try {
            mo6568i(f10);
        } catch (Exception e10) {
            m19668j(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4433n
    /* JADX INFO: renamed from: c */
    public synchronized void mo19667c(Object obj, int i10) {
        if (this.f17857a) {
            return;
        }
        this.f17857a = m19659d(i10);
        try {
            mo6567h(obj, i10);
        } catch (Exception e10) {
            m19668j(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    protected abstract void mo6565f();

    /* JADX INFO: renamed from: g */
    protected abstract void mo6566g(Throwable th);

    /* JADX INFO: renamed from: h */
    protected abstract void mo6567h(Object obj, int i10);

    /* JADX INFO: renamed from: i */
    protected abstract void mo6568i(float f10);

    /* JADX INFO: renamed from: j */
    protected void m19668j(Exception exc) {
        AbstractC1026a.m3948J(getClass(), "unhandled exception", exc);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4433n
    public synchronized void onFailure(Throwable th) {
        if (this.f17857a) {
            return;
        }
        this.f17857a = true;
        try {
            mo6566g(th);
        } catch (Exception e10) {
            m19668j(e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m19661k(boolean z10) {
        return z10 ? 1 : 0;
    }
}
