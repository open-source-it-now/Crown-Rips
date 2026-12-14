package p267W2;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import p014B1.C0128i;
import p014B1.InterfaceC0123d;
import p098I1.AbstractC0924k;
import p279X2.AbstractC2806a;

/* JADX INFO: renamed from: W2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2750a extends AbstractC2806a {

    /* JADX INFO: renamed from: c */
    private final int f9794c;

    /* JADX INFO: renamed from: d */
    private final int f9795d;

    /* JADX INFO: renamed from: e */
    private InterfaceC0123d f9796e;

    public C2750a(int i10, int i11) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 > 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i11 > 0));
        this.f9794c = i10;
        this.f9795d = i11;
    }

    @Override // p279X2.AbstractC2806a, p279X2.InterfaceC2809d
    /* JADX INFO: renamed from: b */
    public InterfaceC0123d mo10679b() {
        if (this.f9796e == null) {
            this.f9796e = new C0128i(String.format(null, "i%dr%d", Integer.valueOf(this.f9794c), Integer.valueOf(this.f9795d)));
        }
        return this.f9796e;
    }

    @Override // p279X2.AbstractC2806a
    /* JADX INFO: renamed from: d */
    public void mo10680d(Bitmap bitmap) {
        NativeBlurFilter.m19454a(bitmap, this.f9794c, this.f9795d);
    }
}
