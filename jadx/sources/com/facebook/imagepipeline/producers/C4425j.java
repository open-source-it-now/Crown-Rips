package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import p098I1.AbstractC0924k;
import p146M1.AbstractC1460a;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2136f;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4425j implements InterfaceC4408a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4408a0 f17901a;

    /* JADX INFO: renamed from: b */
    private final int f17902b;

    /* JADX INFO: renamed from: c */
    private final int f17903c;

    /* JADX INFO: renamed from: d */
    private final boolean f17904d;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a extends AbstractC4445t {

        /* JADX INFO: renamed from: c */
        private final int f17905c;

        /* JADX INFO: renamed from: d */
        private final int f17906d;

        a(InterfaceC4433n interfaceC4433n, int i10, int i11) {
            super(interfaceC4433n);
            this.f17905c = i10;
            this.f17906d = i11;
        }

        /* JADX INFO: renamed from: p */
        private void m19707p(AbstractC1460a abstractC1460a) {
            InterfaceC2135e interfaceC2135e;
            Bitmap bitmapMo8174Z0;
            int rowBytes;
            if (abstractC1460a == null || !abstractC1460a.mo5394U() || (interfaceC2135e = (InterfaceC2135e) abstractC1460a.m5392B()) == null || interfaceC2135e.isClosed() || !(interfaceC2135e instanceof InterfaceC2136f) || (bitmapMo8174Z0 = ((InterfaceC2136f) interfaceC2135e).mo8174Z0()) == null || (rowBytes = bitmapMo8174Z0.getRowBytes() * bitmapMo8174Z0.getHeight()) < this.f17905c || rowBytes > this.f17906d) {
                return;
            }
            bitmapMo8174Z0.prepareToDraw();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC4411c
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void mo6567h(AbstractC1460a abstractC1460a, int i10) {
            m19707p(abstractC1460a);
            m19767o().mo19667c(abstractC1460a, i10);
        }
    }

    public C4425j(InterfaceC4408a0 interfaceC4408a0, int i10, int i11, boolean z10) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 <= i11));
        this.f17901a = (InterfaceC4408a0) AbstractC0924k.m3502g(interfaceC4408a0);
        this.f17902b = i10;
        this.f17903c = i11;
        this.f17904d = z10;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4408a0
    /* JADX INFO: renamed from: a */
    public void mo19467a(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0) {
        if (!interfaceC4410b0.mo19657v() || this.f17904d) {
            this.f17901a.mo19467a(new a(interfaceC4433n, this.f17902b, this.f17903c), interfaceC4410b0);
        } else {
            this.f17901a.mo19467a(interfaceC4433n, interfaceC4410b0);
        }
    }
}
