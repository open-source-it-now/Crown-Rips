package p207R2;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;
import p098I1.AbstractC0924k;
import p146M1.AbstractC1460a;
import p146M1.InterfaceC1467h;

/* JADX INFO: renamed from: R2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2132b extends AbstractC2131a implements InterfaceC2136f {

    /* JADX INFO: renamed from: o */
    private static boolean f7280o = false;

    /* JADX INFO: renamed from: d */
    private AbstractC1460a f7281d;

    /* JADX INFO: renamed from: e */
    private volatile Bitmap f7282e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2146p f7283f;

    /* JADX INFO: renamed from: i */
    private final int f7284i;

    /* JADX INFO: renamed from: n */
    private final int f7285n;

    protected C2132b(Bitmap bitmap, InterfaceC1467h interfaceC1467h, InterfaceC2146p interfaceC2146p, int i10, int i11) {
        this.f7282e = (Bitmap) AbstractC0924k.m3502g(bitmap);
        this.f7281d = AbstractC1460a.m5385f1(this.f7282e, (InterfaceC1467h) AbstractC0924k.m3502g(interfaceC1467h));
        this.f7283f = interfaceC2146p;
        this.f7284i = i10;
        this.f7285n = i11;
    }

    /* JADX INFO: renamed from: f1 */
    private synchronized AbstractC1460a m8168f1() {
        AbstractC1460a abstractC1460a;
        abstractC1460a = this.f7281d;
        this.f7281d = null;
        this.f7282e = null;
        return abstractC1460a;
    }

    /* JADX INFO: renamed from: g1 */
    private static int m8169g1(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    /* JADX INFO: renamed from: k1 */
    private static int m8170k1(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    /* JADX INFO: renamed from: m1 */
    public static boolean m8171m1() {
        return f7280o;
    }

    @Override // p207R2.InterfaceC2136f
    /* JADX INFO: renamed from: F1 */
    public int mo8172F1() {
        return this.f7285n;
    }

    @Override // p207R2.AbstractC2131a, p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: K0 */
    public InterfaceC2146p mo8165K0() {
        return this.f7283f;
    }

    @Override // p207R2.InterfaceC2136f
    /* JADX INFO: renamed from: P */
    public synchronized AbstractC1460a mo8173P() {
        return AbstractC1460a.m5388o(this.f7281d);
    }

    @Override // p207R2.InterfaceC2134d
    /* JADX INFO: renamed from: Z0 */
    public Bitmap mo8174Z0() {
        return this.f7282e;
    }

    @Override // p207R2.InterfaceC2136f
    /* JADX INFO: renamed from: c0 */
    public int mo8175c0() {
        return this.f7284i;
    }

    @Override // p207R2.InterfaceC2135e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC1460a abstractC1460aM8168f1 = m8168f1();
        if (abstractC1460aM8168f1 != null) {
            abstractC1460aM8168f1.close();
        }
    }

    @Override // p207R2.InterfaceC2135e, p207R2.InterfaceC2143m
    public int getHeight() {
        int i10;
        return (this.f7284i % 180 != 0 || (i10 = this.f7285n) == 5 || i10 == 7) ? m8170k1(this.f7282e) : m8169g1(this.f7282e);
    }

    @Override // p207R2.InterfaceC2135e, p207R2.InterfaceC2143m
    public int getWidth() {
        int i10;
        return (this.f7284i % 180 != 0 || (i10 = this.f7285n) == 5 || i10 == 7) ? m8169g1(this.f7282e) : m8170k1(this.f7282e);
    }

    @Override // p207R2.InterfaceC2135e
    public synchronized boolean isClosed() {
        return this.f7281d == null;
    }

    @Override // p207R2.InterfaceC2135e
    /* JADX INFO: renamed from: y */
    public int mo8176y() {
        return BitmapUtil.getSizeInBytes(this.f7282e);
    }

    protected C2132b(AbstractC1460a abstractC1460a, InterfaceC2146p interfaceC2146p, int i10, int i11) {
        AbstractC1460a abstractC1460a2 = (AbstractC1460a) AbstractC0924k.m3502g(abstractC1460a.mo5396j());
        this.f7281d = abstractC1460a2;
        this.f7282e = (Bitmap) abstractC1460a2.m5392B();
        this.f7283f = interfaceC2146p;
        this.f7284i = i10;
        this.f7285n = i11;
    }
}
