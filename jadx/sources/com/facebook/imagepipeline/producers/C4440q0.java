package com.facebook.imagepipeline.producers;

import p098I1.AbstractC0924k;
import p135L2.C1306f;
import p207R2.C2141k;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4440q0 implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4442r0[] f17979a;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.q0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final InterfaceC4410b0 f17980c;

        /* JADX INFO: renamed from: d */
        private final int f17981d;

        /* JADX INFO: renamed from: e */
        private final C1306f f17982e;

        public a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0, int i10) {
            super(interfaceC4433n);
            this.f17980c = interfaceC4410b0;
            this.f17981d = i10;
            this.f17982e = interfaceC4410b0.mo19653h().m10932r();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC4445t, com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: g */
        protected void mo6566g(Throwable th) {
            if (C4440q0.this.m19760e(this.f17981d + 1, m19767o(), this.f17980c)) {
                return;
            }
            m19767o().onFailure(th);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void mo6567h(C2141k c2141k, int i10) {
            if (c2141k != null && (AbstractC4411c.m19660e(i10) || C4444s0.m19766c(c2141k, this.f17982e))) {
                m19767o().mo19667c(c2141k, i10);
            } else if (AbstractC4411c.m19659d(i10)) {
                C2141k.m8189h(c2141k);
                if (C4440q0.this.m19760e(this.f17981d + 1, m19767o(), this.f17980c)) {
                    return;
                }
                m19767o().mo19667c(null, 1);
            }
        }
    }

    public C4440q0(InterfaceC4442r0... interfaceC4442r0Arr) {
        InterfaceC4442r0[] interfaceC4442r0Arr2 = (InterfaceC4442r0[]) AbstractC0924k.m3502g(interfaceC4442r0Arr);
        this.f17979a = interfaceC4442r0Arr2;
        AbstractC0924k.m3500e(0, interfaceC4442r0Arr2.length);
    }

    /* JADX INFO: renamed from: d */
    private int m19759d(int i10, C1306f c1306f) {
        while (true) {
            InterfaceC4442r0[] interfaceC4442r0Arr = this.f17979a;
            if (i10 >= interfaceC4442r0Arr.length) {
                return -1;
            }
            if (interfaceC4442r0Arr[i10].mo19522b(c1306f)) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public boolean m19760e(int i10, InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        int iM19759d = m19759d(i10, interfaceC4410b0.mo19653h().m10932r());
        if (iM19759d == -1) {
            return false;
        }
        this.f17979a[iM19759d].mo19467a(new a(interfaceC4433n, interfaceC4410b0, iM19759d), interfaceC4410b0);
        return true;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        if (interfaceC4410b0.mo19653h().m10932r() == null) {
            interfaceC4433n.mo19667c(null, 1);
        } else {
            if (m19760e(0, interfaceC4433n, interfaceC4410b0)) {
                return;
            }
            interfaceC4433n.mo19667c(null, 1);
        }
    }
}
