package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import p098I1.AbstractC0924k;
import p134L1.InterfaceC1292d;
import p243U2.C2496z;
import p243U2.InterfaceC2470A;
import p243U2.InterfaceC2487q;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4372f extends AbstractC4367a {

    /* JADX INFO: renamed from: k */
    private final int[] f17673k;

    AbstractC4372f(InterfaceC1292d interfaceC1292d, C2496z c2496z, InterfaceC2470A interfaceC2470A) {
        super(interfaceC1292d, c2496z, interfaceC2470A);
        SparseIntArray sparseIntArray = (SparseIntArray) AbstractC0924k.m3502g(c2496z.f8773c);
        this.f17673k = new int[sparseIntArray.size()];
        int i10 = 0;
        while (true) {
            int[] iArr = this.f17673k;
            if (i10 >= iArr.length) {
                m19415t();
                return;
            } else {
                iArr[i10] = sparseIntArray.keyAt(i10);
                i10++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void mo19409l(InterfaceC2487q interfaceC2487q) {
        AbstractC0924k.m3502g(interfaceC2487q);
        interfaceC2487q.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int mo19412p(InterfaceC2487q interfaceC2487q) {
        AbstractC0924k.m3502g(interfaceC2487q);
        return interfaceC2487q.mo9531c();
    }

    /* JADX INFO: renamed from: D */
    int m19443D() {
        return this.f17673k[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public boolean mo19417v(InterfaceC2487q interfaceC2487q) {
        AbstractC0924k.m3502g(interfaceC2487q);
        return !interfaceC2487q.isClosed();
    }

    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: o */
    protected int mo19411o(int i10) {
        if (i10 <= 0) {
            throw new AbstractC4367a.b(Integer.valueOf(i10));
        }
        for (int i11 : this.f17673k) {
            if (i11 >= i10) {
                return i11;
            }
        }
        return i10;
    }

    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: q */
    protected int mo19413q(int i10) {
        return i10;
    }
}
