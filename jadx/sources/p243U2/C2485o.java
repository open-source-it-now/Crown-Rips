package p243U2;

import android.graphics.Bitmap;
import p134L1.InterfaceC1292d;

/* JADX INFO: renamed from: U2.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2485o implements InterfaceC2474d {

    /* JADX INFO: renamed from: a */
    protected final InterfaceC2492v f8723a = new C2475e();

    /* JADX INFO: renamed from: b */
    private final int f8724b;

    /* JADX INFO: renamed from: c */
    private int f8725c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2470A f8726d;

    /* JADX INFO: renamed from: e */
    private int f8727e;

    public C2485o(int i10, int i11, InterfaceC2470A interfaceC2470A, InterfaceC1292d interfaceC1292d) {
        this.f8724b = i10;
        this.f8725c = i11;
        this.f8726d = interfaceC2470A;
        if (interfaceC1292d != null) {
            interfaceC1292d.mo4851a(this);
        }
    }

    /* JADX INFO: renamed from: h */
    private Bitmap m9573h(int i10) {
        this.f8726d.mo9523a(i10);
        return Bitmap.createBitmap(1, i10, Bitmap.Config.ALPHA_8);
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m9574k(int i10) {
        Bitmap bitmap;
        while (this.f8727e > i10 && (bitmap = (Bitmap) this.f8723a.pop()) != null) {
            int iMo9549a = this.f8723a.mo9549a(bitmap);
            this.f8727e -= iMo9549a;
            this.f8726d.mo9527e(iMo9549a);
        }
    }

    @Override // p134L1.InterfaceC1294f
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap get(int i10) {
        try {
            int i11 = this.f8727e;
            int i12 = this.f8724b;
            if (i11 > i12) {
                m9574k(i12);
            }
            Bitmap bitmap = (Bitmap) this.f8723a.get(i10);
            if (bitmap == null) {
                return m9573h(i10);
            }
            int iMo9549a = this.f8723a.mo9549a(bitmap);
            this.f8727e -= iMo9549a;
            this.f8726d.mo9524b(iMo9549a);
            return bitmap;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p134L1.InterfaceC1294f, p146M1.InterfaceC1467h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo4003a(Bitmap bitmap) {
        int iMo9549a = this.f8723a.mo9549a(bitmap);
        if (iMo9549a <= this.f8725c) {
            this.f8726d.mo9529g(iMo9549a);
            this.f8723a.put(bitmap);
            synchronized (this) {
                this.f8727e += iMo9549a;
            }
        }
    }
}
