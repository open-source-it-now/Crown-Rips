package p135L2;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import p098I1.AbstractC0922i;
import p183P2.InterfaceC1902c;

/* JADX INFO: renamed from: L2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1303c {

    /* JADX INFO: renamed from: m */
    private static final C1303c f4294m = m4880b().m4882a();

    /* JADX INFO: renamed from: a */
    public final int f4295a;

    /* JADX INFO: renamed from: b */
    public final int f4296b;

    /* JADX INFO: renamed from: c */
    public final boolean f4297c;

    /* JADX INFO: renamed from: d */
    public final boolean f4298d;

    /* JADX INFO: renamed from: e */
    public final boolean f4299e;

    /* JADX INFO: renamed from: f */
    public final boolean f4300f;

    /* JADX INFO: renamed from: g */
    public final boolean f4301g;

    /* JADX INFO: renamed from: h */
    public final Bitmap.Config f4302h;

    /* JADX INFO: renamed from: i */
    public final Bitmap.Config f4303i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC1902c f4304j;

    /* JADX INFO: renamed from: k */
    public final ColorSpace f4305k;

    /* JADX INFO: renamed from: l */
    private final boolean f4306l;

    public C1303c(C1304d c1304d) {
        this.f4295a = c1304d.m4893l();
        this.f4296b = c1304d.m4892k();
        this.f4297c = c1304d.m4889h();
        this.f4298d = c1304d.m4895n();
        this.f4299e = c1304d.m4894m();
        this.f4300f = c1304d.m4888g();
        this.f4301g = c1304d.m4891j();
        this.f4302h = c1304d.m4884c();
        this.f4303i = c1304d.m4883b();
        this.f4304j = c1304d.m4887f();
        c1304d.m4885d();
        this.f4305k = c1304d.m4886e();
        this.f4306l = c1304d.m4890i();
    }

    /* JADX INFO: renamed from: a */
    public static C1303c m4879a() {
        return f4294m;
    }

    /* JADX INFO: renamed from: b */
    public static C1304d m4880b() {
        return new C1304d();
    }

    /* JADX INFO: renamed from: c */
    protected AbstractC0922i.a m4881c() {
        return AbstractC0922i.m3490b(this).m3493a("minDecodeIntervalMs", this.f4295a).m3493a("maxDimensionPx", this.f4296b).m3495c("decodePreviewFrame", this.f4297c).m3495c("useLastFrameForPreview", this.f4298d).m3495c("useEncodedImageForPreview", this.f4299e).m3495c("decodeAllFrames", this.f4300f).m3495c("forceStaticImage", this.f4301g).m3494b("bitmapConfigName", this.f4302h.name()).m3494b("animatedBitmapConfigName", this.f4303i.name()).m3494b("customImageDecoder", this.f4304j).m3494b("bitmapTransformation", null).m3494b("colorSpace", this.f4305k);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1303c c1303c = (C1303c) obj;
        if (this.f4295a != c1303c.f4295a || this.f4296b != c1303c.f4296b || this.f4297c != c1303c.f4297c || this.f4298d != c1303c.f4298d || this.f4299e != c1303c.f4299e || this.f4300f != c1303c.f4300f || this.f4301g != c1303c.f4301g) {
            return false;
        }
        boolean z10 = this.f4306l;
        if (z10 || this.f4302h == c1303c.f4302h) {
            return (z10 || this.f4303i == c1303c.f4303i) && this.f4304j == c1303c.f4304j && this.f4305k == c1303c.f4305k;
        }
        return false;
    }

    public int hashCode() {
        int iOrdinal = (((((((((((this.f4295a * 31) + this.f4296b) * 31) + (this.f4297c ? 1 : 0)) * 31) + (this.f4298d ? 1 : 0)) * 31) + (this.f4299e ? 1 : 0)) * 31) + (this.f4300f ? 1 : 0)) * 31) + (this.f4301g ? 1 : 0);
        if (!this.f4306l) {
            iOrdinal = (iOrdinal * 31) + this.f4302h.ordinal();
        }
        if (!this.f4306l) {
            int i10 = iOrdinal * 31;
            Bitmap.Config config = this.f4303i;
            iOrdinal = i10 + (config != null ? config.ordinal() : 0);
        }
        int i11 = iOrdinal * 31;
        InterfaceC1902c interfaceC1902c = this.f4304j;
        int iHashCode = (i11 + (interfaceC1902c != null ? interfaceC1902c.hashCode() : 0)) * 961;
        ColorSpace colorSpace = this.f4305k;
        return iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0);
    }

    public String toString() {
        return "ImageDecodeOptions{" + m4881c().toString() + "}";
    }
}
