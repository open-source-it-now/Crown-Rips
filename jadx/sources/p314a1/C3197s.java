package p314a1;

import android.graphics.Paint;
import java.util.List;
import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2465t;
import p241U0.InterfaceC2448c;
import p301Z0.C3101a;
import p301Z0.C3102b;
import p301Z0.C3104d;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3197s implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11431a;

    /* JADX INFO: renamed from: b */
    private final C3102b f11432b;

    /* JADX INFO: renamed from: c */
    private final List f11433c;

    /* JADX INFO: renamed from: d */
    private final C3101a f11434d;

    /* JADX INFO: renamed from: e */
    private final C3104d f11435e;

    /* JADX INFO: renamed from: f */
    private final C3102b f11436f;

    /* JADX INFO: renamed from: g */
    private final b f11437g;

    /* JADX INFO: renamed from: h */
    private final c f11438h;

    /* JADX INFO: renamed from: i */
    private final float f11439i;

    /* JADX INFO: renamed from: j */
    private final boolean f11440j;

    /* JADX INFO: renamed from: a1.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f11441a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f11442b;

        static {
            int[] iArr = new int[c.values().length];
            f11442b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11442b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11442b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f11441a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11441a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11441a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: a1.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        /* JADX INFO: renamed from: b */
        public Paint.Cap m12448b() {
            int i10 = a.f11441a[ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: renamed from: a1.s$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        /* JADX INFO: renamed from: b */
        public Paint.Join m12450b() {
            int i10 = a.f11442b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public C3197s(String str, C3102b c3102b, List list, C3101a c3101a, C3104d c3104d, C3102b c3102b2, b bVar, c cVar, float f10, boolean z10) {
        this.f11431a = str;
        this.f11432b = c3102b;
        this.f11433c = list;
        this.f11434d = c3101a;
        this.f11435e = c3104d;
        this.f11436f = c3102b2;
        this.f11437g = bVar;
        this.f11438h = cVar;
        this.f11439i = f10;
        this.f11440j = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2465t(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public b m12437b() {
        return this.f11437g;
    }

    /* JADX INFO: renamed from: c */
    public C3101a m12438c() {
        return this.f11434d;
    }

    /* JADX INFO: renamed from: d */
    public C3102b m12439d() {
        return this.f11432b;
    }

    /* JADX INFO: renamed from: e */
    public c m12440e() {
        return this.f11438h;
    }

    /* JADX INFO: renamed from: f */
    public List m12441f() {
        return this.f11433c;
    }

    /* JADX INFO: renamed from: g */
    public float m12442g() {
        return this.f11439i;
    }

    /* JADX INFO: renamed from: h */
    public String m12443h() {
        return this.f11431a;
    }

    /* JADX INFO: renamed from: i */
    public C3104d m12444i() {
        return this.f11435e;
    }

    /* JADX INFO: renamed from: j */
    public C3102b m12445j() {
        return this.f11436f;
    }

    /* JADX INFO: renamed from: k */
    public boolean m12446k() {
        return this.f11440j;
    }
}
