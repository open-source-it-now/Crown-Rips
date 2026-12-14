package p290Y1;

import android.content.Context;
import java.util.Set;
import p014B1.InterfaceC0123d;
import p098I1.C0919f;
import p123K2.InterfaceC1195k;
import p147M2.C1510t;
import p218S1.InterfaceC2295c;
import p231T2.InterfaceC2361e;
import p279X2.C2807b;
import p291Y2.C2918b;
import p340c2.AbstractC4066b;
import p416i2.InterfaceC6832a;
import p579v2.InterfaceC9219g;

/* JADX INFO: renamed from: Y1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2914f extends AbstractC4066b {

    /* JADX INFO: renamed from: t */
    private final C1510t f10454t;

    /* JADX INFO: renamed from: u */
    private final C2916h f10455u;

    /* JADX INFO: renamed from: v */
    private C0919f f10456v;

    /* JADX INFO: renamed from: Y1.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f10457a;

        static {
            int[] iArr = new int[AbstractC4066b.c.values().length];
            f10457a = iArr;
            try {
                iArr[AbstractC4066b.c.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10457a[AbstractC4066b.c.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10457a[AbstractC4066b.c.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C2914f(Context context, C2916h c2916h, C1510t c1510t, Set set, Set set2) {
        super(context, set, set2);
        this.f10454t = c1510t;
        this.f10455u = c2916h;
    }

    /* JADX INFO: renamed from: F */
    public static C2807b.c m11425F(AbstractC4066b.c cVar) {
        int i10 = a.f10457a[cVar.ordinal()];
        if (i10 == 1) {
            return C2807b.c.FULL_FETCH;
        }
        if (i10 == 2) {
            return C2807b.c.DISK_CACHE;
        }
        if (i10 == 3) {
            return C2807b.c.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + cVar + "is not supported. ");
    }

    /* JADX INFO: renamed from: G */
    private InterfaceC0123d m11426G() {
        C2807b c2807b = (C2807b) m18440l();
        InterfaceC1195k interfaceC1195kM5588p = this.f10454t.m5588p();
        if (interfaceC1195kM5588p == null || c2807b == null) {
            return null;
        }
        return c2807b.m10926l() != null ? interfaceC1195kM5588p.mo4463c(c2807b, m18433d()) : interfaceC1195kM5588p.mo4464d(c2807b, m18433d());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4066b
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public InterfaceC2295c mo11431g(InterfaceC6832a interfaceC6832a, String str, C2807b c2807b, Object obj, AbstractC4066b.c cVar) {
        return this.f10454t.m5583k(c2807b, obj, m11425F(cVar), m11428I(interfaceC6832a), str);
    }

    /* JADX INFO: renamed from: I */
    protected InterfaceC2361e m11428I(InterfaceC6832a interfaceC6832a) {
        if (interfaceC6832a instanceof C2913e) {
            return ((C2913e) interfaceC6832a).m11413p0();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4066b
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C2913e mo11432v() {
        if (C2918b.m11442d()) {
            C2918b.m11439a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            InterfaceC6832a interfaceC6832aM18442n = m18442n();
            String strM18424c = AbstractC4066b.m18424c();
            C2913e c2913eM11436c = interfaceC6832aM18442n instanceof C2913e ? (C2913e) interfaceC6832aM18442n : this.f10455u.m11436c();
            c2913eM11436c.m11414r0(m18449w(c2913eM11436c, strM18424c), strM18424c, m11426G(), m18433d(), this.f10456v);
            c2913eM11436c.m11416s0(null, this);
            return c2913eM11436c;
        } finally {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public C2914f m11430K(InterfaceC9219g interfaceC9219g) {
        return (C2914f) m18444p();
    }
}
