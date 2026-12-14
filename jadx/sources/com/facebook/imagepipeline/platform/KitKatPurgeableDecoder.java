package com.facebook.imagepipeline.platform;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.imagepipeline.memory.C4370d;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import p098I1.AbstractC0924k;
import p134L1.InterfaceC1296h;
import p146M1.AbstractC1460a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {

    /* JADX INFO: renamed from: c */
    private final C4370d f17693c;

    public KitKatPurgeableDecoder(C4370d c4370d) {
        this.f17693c = c4370d;
    }

    /* JADX INFO: renamed from: h */
    private static void m19466h(byte[] bArr, int i10) {
        bArr[i10] = -1;
        bArr[i10 + 1] = -39;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* JADX INFO: renamed from: c */
    protected Bitmap mo19450c(AbstractC1460a abstractC1460a, BitmapFactory.Options options) {
        InterfaceC1296h interfaceC1296h = (InterfaceC1296h) abstractC1460a.m5392B();
        int size = interfaceC1296h.size();
        AbstractC1460a abstractC1460aM19435a = this.f17693c.m19435a(size);
        try {
            byte[] bArr = (byte[]) abstractC1460aM19435a.m5392B();
            interfaceC1296h.mo4856r(0, bArr, 0, size);
            return (Bitmap) AbstractC0924k.m3503h(BitmapFactory.decodeByteArray(bArr, 0, size, options), "BitmapFactory returned null");
        } finally {
            AbstractC1460a.m5390v(abstractC1460aM19435a);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    /* JADX INFO: renamed from: d */
    protected Bitmap mo19451d(AbstractC1460a abstractC1460a, int i10, BitmapFactory.Options options) {
        byte[] bArr = DalvikPurgeableDecoder.m19448e(abstractC1460a, i10) ? null : DalvikPurgeableDecoder.f17679b;
        InterfaceC1296h interfaceC1296h = (InterfaceC1296h) abstractC1460a.m5392B();
        AbstractC0924k.m3497b(Boolean.valueOf(i10 <= interfaceC1296h.size()));
        int i11 = i10 + 2;
        AbstractC1460a abstractC1460aM19435a = this.f17693c.m19435a(i11);
        try {
            byte[] bArr2 = (byte[]) abstractC1460aM19435a.m5392B();
            interfaceC1296h.mo4856r(0, bArr2, 0, i10);
            if (bArr != null) {
                m19466h(bArr2, i10);
                i10 = i11;
            }
            return (Bitmap) AbstractC0924k.m3503h(BitmapFactory.decodeByteArray(bArr2, 0, i10, options), "BitmapFactory returned null");
        } finally {
            AbstractC1460a.m5390v(abstractC1460aM19435a);
        }
    }
}
