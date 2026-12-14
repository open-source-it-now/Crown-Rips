package com.facebook.imagepipeline.memory;

import android.graphics.Bitmap;
import p098I1.AbstractC0924k;
import p134L1.InterfaceC1292d;
import p243U2.C2496z;
import p243U2.InterfaceC2470A;
import p243U2.InterfaceC2474d;

/* JADX INFO: renamed from: com.facebook.imagepipeline.memory.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4369c extends AbstractC4367a implements InterfaceC2474d {
    public C4369c(InterfaceC1292d interfaceC1292d, C2496z c2496z, InterfaceC2470A interfaceC2470A, boolean z10) {
        super(interfaceC1292d, c2496z, interfaceC2470A, z10);
        m19415t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Bitmap mo19397h(int i10) {
        return Bitmap.createBitmap(1, (int) Math.ceil(((double) i10) / 2.0d), Bitmap.Config.RGB_565);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void mo19409l(Bitmap bitmap) {
        AbstractC0924k.m3502g(bitmap);
        bitmap.recycle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public int mo19412p(Bitmap bitmap) {
        AbstractC0924k.m3502g(bitmap);
        return bitmap.getAllocationByteCount();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Bitmap mo19414r(C4368b c4368b) {
        Bitmap bitmap = (Bitmap) super.mo19414r(c4368b);
        if (bitmap != null) {
            bitmap.eraseColor(0);
        }
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public boolean mo19417v(Bitmap bitmap) {
        AbstractC0924k.m3502g(bitmap);
        return !bitmap.isRecycled() && bitmap.isMutable();
    }

    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: o */
    protected int mo19411o(int i10) {
        return i10;
    }

    @Override // com.facebook.imagepipeline.memory.AbstractC4367a
    /* JADX INFO: renamed from: q */
    protected int mo19413q(int i10) {
        return i10;
    }
}
