package p207R2;

import android.graphics.ColorSpace;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.HeifExifUtil;
import com.facebook.imageutils.ImageMetaData;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.WebpUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import p039D2.C0433b;
import p039D2.C0434c;
import p039D2.C0436e;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0927n;
import p134L1.C1298j;
import p134L1.InterfaceC1296h;
import p135L2.C1302b;
import p146M1.AbstractC1460a;

/* JADX INFO: renamed from: R2.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2141k implements Closeable {

    /* JADX INFO: renamed from: t */
    private static boolean f7290t;

    /* JADX INFO: renamed from: a */
    private final AbstractC1460a f7291a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0927n f7292b;

    /* JADX INFO: renamed from: c */
    private C0434c f7293c;

    /* JADX INFO: renamed from: d */
    private int f7294d;

    /* JADX INFO: renamed from: e */
    private int f7295e;

    /* JADX INFO: renamed from: f */
    private int f7296f;

    /* JADX INFO: renamed from: i */
    private int f7297i;

    /* JADX INFO: renamed from: n */
    private int f7298n;

    /* JADX INFO: renamed from: o */
    private int f7299o;

    /* JADX INFO: renamed from: p */
    private C1302b f7300p;

    /* JADX INFO: renamed from: q */
    private ColorSpace f7301q;

    /* JADX INFO: renamed from: r */
    private String f7302r;

    /* JADX INFO: renamed from: s */
    private boolean f7303s;

    public C2141k(AbstractC1460a abstractC1460a) {
        this.f7293c = C0434c.f1511d;
        this.f7294d = -1;
        this.f7295e = 0;
        this.f7296f = -1;
        this.f7297i = -1;
        this.f7298n = 1;
        this.f7299o = -1;
        AbstractC0924k.m3497b(Boolean.valueOf(AbstractC1460a.m5391x0(abstractC1460a)));
        this.f7291a = abstractC1460a.clone();
        this.f7292b = null;
    }

    /* JADX INFO: renamed from: H1 */
    private void m8184H1() {
        if (this.f7296f < 0 || this.f7297i < 0) {
            m8216v1();
        }
    }

    /* JADX INFO: renamed from: I1 */
    private ImageMetaData m8185I1() throws Throwable {
        InputStream inputStreamM8193B;
        try {
            inputStreamM8193B = m8193B();
            try {
                ImageMetaData imageMetaDataDecodeDimensionsAndColorSpace = BitmapUtil.decodeDimensionsAndColorSpace(inputStreamM8193B);
                this.f7301q = imageMetaDataDecodeDimensionsAndColorSpace.getColorSpace();
                Pair<Integer, Integer> dimensions = imageMetaDataDecodeDimensionsAndColorSpace.getDimensions();
                if (dimensions != null) {
                    this.f7296f = ((Integer) dimensions.getFirst()).intValue();
                    this.f7297i = ((Integer) dimensions.getSecond()).intValue();
                }
                if (inputStreamM8193B != null) {
                    try {
                        inputStreamM8193B.close();
                    } catch (IOException unused) {
                    }
                }
                return imageMetaDataDecodeDimensionsAndColorSpace;
            } catch (Throwable th) {
                th = th;
                if (inputStreamM8193B != null) {
                    try {
                        inputStreamM8193B.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamM8193B = null;
        }
    }

    /* JADX INFO: renamed from: J1 */
    private Pair m8186J1() {
        InputStream inputStreamM8193B = m8193B();
        if (inputStreamM8193B == null) {
            return null;
        }
        Pair<Integer, Integer> size = WebpUtil.getSize(inputStreamM8193B);
        if (size != null) {
            this.f7296f = ((Integer) size.getFirst()).intValue();
            this.f7297i = ((Integer) size.getSecond()).intValue();
        }
        return size;
    }

    /* JADX INFO: renamed from: f1 */
    private void m8187f1() {
        C0434c c0434cM1685d = C0436e.m1685d(m8193B());
        this.f7293c = c0434cM1685d;
        Pair<Integer, Integer> pairM8186J1 = C0433b.m1681b(c0434cM1685d) ? m8186J1() : m8185I1().getDimensions();
        if (c0434cM1685d == C0433b.f1495b && this.f7294d == -1) {
            if (pairM8186J1 != null) {
                int orientation = JfifUtil.getOrientation(m8193B());
                this.f7295e = orientation;
                this.f7294d = JfifUtil.getAutoRotateAngleFromOrientation(orientation);
                return;
            }
            return;
        }
        if (c0434cM1685d == C0433b.f1505l && this.f7294d == -1) {
            int orientation2 = HeifExifUtil.getOrientation(m8193B());
            this.f7295e = orientation2;
            this.f7294d = JfifUtil.getAutoRotateAngleFromOrientation(orientation2);
        } else if (this.f7294d == -1) {
            this.f7294d = 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static C2141k m8188g(C2141k c2141k) {
        if (c2141k != null) {
            return c2141k.m8207c();
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static void m8189h(C2141k c2141k) {
        if (c2141k != null) {
            c2141k.close();
        }
    }

    /* JADX INFO: renamed from: k1 */
    public static boolean m8190k1(C2141k c2141k) {
        return c2141k.f7294d >= 0 && c2141k.f7296f >= 0 && c2141k.f7297i >= 0;
    }

    /* JADX INFO: renamed from: q1 */
    public static boolean m8191q1(C2141k c2141k) {
        return c2141k != null && c2141k.m8212m1();
    }

    /* JADX INFO: renamed from: A */
    public C0434c m8192A() {
        m8184H1();
        return this.f7293c;
    }

    /* JADX INFO: renamed from: B */
    public InputStream m8193B() {
        InterfaceC0927n interfaceC0927n = this.f7292b;
        if (interfaceC0927n != null) {
            return (InputStream) interfaceC0927n.get();
        }
        AbstractC1460a abstractC1460aM5388o = AbstractC1460a.m5388o(this.f7291a);
        if (abstractC1460aM5388o == null) {
            return null;
        }
        try {
            return new C1298j((InterfaceC1296h) abstractC1460aM5388o.m5392B());
        } finally {
            AbstractC1460a.m5390v(abstractC1460aM5388o);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public String m8194C0() {
        return this.f7302r;
    }

    /* JADX INFO: renamed from: F */
    public InputStream m8195F() {
        return (InputStream) AbstractC0924k.m3502g(m8193B());
    }

    /* JADX INFO: renamed from: F1 */
    public int m8196F1() {
        m8184H1();
        return this.f7295e;
    }

    /* JADX INFO: renamed from: K1 */
    public void m8197K1(C1302b c1302b) {
        this.f7300p = c1302b;
    }

    /* JADX INFO: renamed from: L1 */
    public void m8198L1(int i10) {
        this.f7295e = i10;
    }

    /* JADX INFO: renamed from: M1 */
    public void m8199M1(int i10) {
        this.f7297i = i10;
    }

    /* JADX INFO: renamed from: N1 */
    public void m8200N1(C0434c c0434c) {
        this.f7293c = c0434c;
    }

    /* JADX INFO: renamed from: O1 */
    public void m8201O1(int i10) {
        this.f7294d = i10;
    }

    /* JADX INFO: renamed from: P1 */
    public void m8202P1(int i10) {
        this.f7298n = i10;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m8203Q1(String str) {
        this.f7302r = str;
    }

    /* JADX INFO: renamed from: R1 */
    public void m8204R1(int i10) {
        this.f7296f = i10;
    }

    /* JADX INFO: renamed from: U */
    public int m8205U() {
        return this.f7298n;
    }

    /* JADX INFO: renamed from: Y0 */
    protected boolean m8206Y0() {
        return this.f7303s;
    }

    /* JADX INFO: renamed from: c */
    public C2141k m8207c() {
        C2141k c2141k;
        InterfaceC0927n interfaceC0927n = this.f7292b;
        if (interfaceC0927n != null) {
            c2141k = new C2141k(interfaceC0927n, this.f7299o);
        } else {
            AbstractC1460a abstractC1460aM5388o = AbstractC1460a.m5388o(this.f7291a);
            if (abstractC1460aM5388o == null) {
                c2141k = null;
            } else {
                try {
                    c2141k = new C2141k(abstractC1460aM5388o);
                } catch (Throwable th) {
                    AbstractC1460a.m5390v(abstractC1460aM5388o);
                    throw th;
                }
            }
            AbstractC1460a.m5390v(abstractC1460aM5388o);
        }
        if (c2141k != null) {
            c2141k.m8210i(this);
        }
        return c2141k;
    }

    /* JADX INFO: renamed from: c0 */
    public int m8208c0() {
        m8184H1();
        return this.f7294d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC1460a.m5390v(this.f7291a);
    }

    /* JADX INFO: renamed from: g1 */
    public boolean m8209g1(int i10) {
        C0434c c0434c = this.f7293c;
        if ((c0434c != C0433b.f1495b && c0434c != C0433b.f1506m) || this.f7292b != null) {
            return true;
        }
        AbstractC0924k.m3502g(this.f7291a);
        InterfaceC1296h interfaceC1296h = (InterfaceC1296h) this.f7291a.m5392B();
        return i10 >= 2 && interfaceC1296h.mo4855n(i10 + (-2)) == -1 && interfaceC1296h.mo4855n(i10 - 1) == -39;
    }

    public int getHeight() {
        m8184H1();
        return this.f7297i;
    }

    public int getWidth() {
        m8184H1();
        return this.f7296f;
    }

    /* JADX INFO: renamed from: i */
    public void m8210i(C2141k c2141k) {
        this.f7293c = c2141k.m8192A();
        this.f7296f = c2141k.getWidth();
        this.f7297i = c2141k.getHeight();
        this.f7294d = c2141k.m8208c0();
        this.f7295e = c2141k.m8196F1();
        this.f7298n = c2141k.m8205U();
        this.f7299o = c2141k.m8217x0();
        this.f7300p = c2141k.m8213o();
        this.f7301q = c2141k.m8214p();
        this.f7303s = c2141k.m8206Y0();
    }

    /* JADX INFO: renamed from: j */
    public AbstractC1460a m8211j() {
        return AbstractC1460a.m5388o(this.f7291a);
    }

    /* JADX INFO: renamed from: m1 */
    public synchronized boolean m8212m1() {
        return AbstractC1460a.m5391x0(this.f7291a) || this.f7292b != null;
    }

    /* JADX INFO: renamed from: o */
    public C1302b m8213o() {
        return this.f7300p;
    }

    /* JADX INFO: renamed from: p */
    public ColorSpace m8214p() {
        m8184H1();
        return this.f7301q;
    }

    /* JADX INFO: renamed from: v */
    public String m8215v(int i10) {
        AbstractC1460a abstractC1460aM8211j = m8211j();
        if (abstractC1460aM8211j == null) {
            return "";
        }
        int iMin = Math.min(m8217x0(), i10);
        byte[] bArr = new byte[iMin];
        try {
            InterfaceC1296h interfaceC1296h = (InterfaceC1296h) abstractC1460aM8211j.m5392B();
            if (interfaceC1296h == null) {
                abstractC1460aM8211j.close();
                return "";
            }
            interfaceC1296h.mo4856r(0, bArr, 0, iMin);
            abstractC1460aM8211j.close();
            StringBuilder sb2 = new StringBuilder(iMin * 2);
            for (int i11 = 0; i11 < iMin; i11++) {
                sb2.append(String.format("%02X", Byte.valueOf(bArr[i11])));
            }
            return sb2.toString();
        } catch (Throwable th) {
            abstractC1460aM8211j.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: v1 */
    public void m8216v1() {
        if (!f7290t) {
            m8187f1();
        } else {
            if (this.f7303s) {
                return;
            }
            m8187f1();
            this.f7303s = true;
        }
    }

    /* JADX INFO: renamed from: x0 */
    public int m8217x0() {
        AbstractC1460a abstractC1460a = this.f7291a;
        return (abstractC1460a == null || abstractC1460a.m5392B() == null) ? this.f7299o : ((InterfaceC1296h) this.f7291a.m5392B()).size();
    }

    public C2141k(InterfaceC0927n interfaceC0927n) {
        this.f7293c = C0434c.f1511d;
        this.f7294d = -1;
        this.f7295e = 0;
        this.f7296f = -1;
        this.f7297i = -1;
        this.f7298n = 1;
        this.f7299o = -1;
        AbstractC0924k.m3502g(interfaceC0927n);
        this.f7291a = null;
        this.f7292b = interfaceC0927n;
    }

    public C2141k(InterfaceC0927n interfaceC0927n, int i10) {
        this(interfaceC0927n);
        this.f7299o = i10;
    }
}
