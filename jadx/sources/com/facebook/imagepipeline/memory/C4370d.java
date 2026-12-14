package com.facebook.imagepipeline.memory;

import p098I1.AbstractC0924k;
import p134L1.InterfaceC1292d;
import p146M1.AbstractC1460a;
import p146M1.InterfaceC1467h;
import p243U2.C2491u;
import p243U2.C2496z;
import p243U2.InterfaceC2470A;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4370d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1467h f17669a;

    /* JADX INFO: renamed from: b */
    final b f17670b;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1467h {
        a() {
        }

        @Override // p146M1.InterfaceC1467h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo4003a(byte[] bArr) {
            C4370d.this.m19436b(bArr);
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.memory.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends C4371e {
        public b(InterfaceC1292d interfaceC1292d, C2496z c2496z, InterfaceC2470A interfaceC2470A) {
            super(interfaceC1292d, c2496z, interfaceC2470A);
        }

        @Override // com.facebook.imagepipeline.memory.AbstractC4367a
        /* JADX INFO: renamed from: y */
        C4368b mo19418y(int i10) {
            return new C4374h(mo19413q(i10), this.f17654c.f8777g, 0);
        }
    }

    public C4370d(InterfaceC1292d interfaceC1292d, C2496z c2496z) {
        AbstractC0924k.m3497b(Boolean.valueOf(c2496z.f8777g > 0));
        this.f17670b = new b(interfaceC1292d, c2496z, C2491u.m9587h());
        this.f17669a = new a();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1460a m19435a(int i10) {
        return AbstractC1460a.m5385f1((byte[]) this.f17670b.get(i10), this.f17669a);
    }

    /* JADX INFO: renamed from: b */
    public void m19436b(byte[] bArr) {
        this.f17670b.mo4003a(bArr);
    }
}
