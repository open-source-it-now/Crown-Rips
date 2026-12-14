package p215Ra;

import la.InterfaceC8224b;
import la.InterfaceC8232j;
import na.C8386e;
import na.C8388g;

/* JADX INFO: renamed from: Ra.f */
/* JADX INFO: loaded from: classes.dex */
public class C2231f implements InterfaceC8224b {

    /* JADX INFO: renamed from: p */
    public static final C2231f f7491p;

    /* JADX INFO: renamed from: q */
    public static final C2231f f7492q;

    /* JADX INFO: renamed from: r */
    public static final C2231f f7493r;

    /* JADX INFO: renamed from: s */
    public static final C2231f f7494s;

    /* JADX INFO: renamed from: t */
    public static final C2231f f7495t;

    /* JADX INFO: renamed from: u */
    public static final C2231f f7496u;

    /* JADX INFO: renamed from: a */
    private final int f7497a;

    /* JADX INFO: renamed from: b */
    private final int f7498b;

    /* JADX INFO: renamed from: c */
    private final int f7499c;

    /* JADX INFO: renamed from: d */
    private final int f7500d;

    /* JADX INFO: renamed from: e */
    private final int f7501e;

    /* JADX INFO: renamed from: f */
    private final int f7502f;

    /* JADX INFO: renamed from: i */
    private final InterfaceC8232j f7503i;

    /* JADX INFO: renamed from: n */
    private final EnumC2235j f7504n;

    /* JADX INFO: renamed from: o */
    private final String f7505o;

    static {
        EnumC2235j enumC2235j = EnumC2235j.CLASSIC;
        f7491p = new C2231f("rainbow-III-classic", 3, enumC2235j);
        EnumC2235j enumC2235j2 = EnumC2235j.CIRCUMZENITHAL;
        f7492q = new C2231f("rainbow-III-circumzenithal", 3, enumC2235j2);
        EnumC2235j enumC2235j3 = EnumC2235j.COMPRESSED;
        f7493r = new C2231f("rainbow-III-compressed", 3, enumC2235j3);
        f7494s = new C2231f("rainbow-V-classic", 5, enumC2235j);
        f7495t = new C2231f("rainbow-V-circumzenithal", 5, enumC2235j2);
        f7496u = new C2231f("rainbow-V-compressed", 5, enumC2235j3);
    }

    private C2231f(String str, int i10, EnumC2235j enumC2235j) {
        InterfaceC8232j c8386e;
        this.f7505o = str;
        if (i10 == 3) {
            this.f7497a = 68;
            this.f7499c = 32;
            this.f7500d = 48;
            c8386e = new C8386e();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException("No valid version. Please choose one of the following: 3, 5");
            }
            this.f7497a = 96;
            this.f7499c = 36;
            this.f7500d = 64;
            c8386e = new C8388g();
        }
        this.f7503i = c8386e;
        int i11 = this.f7497a;
        int i12 = this.f7499c;
        this.f7498b = i11 + i12;
        int i13 = this.f7500d;
        this.f7501e = i11 + i12 + i13;
        this.f7502f = i12 + i13;
        this.f7504n = enumC2235j;
    }

    /* JADX INFO: renamed from: a */
    InterfaceC8232j m8565a() {
        return this.f7503i;
    }

    /* JADX INFO: renamed from: b */
    int m8566b() {
        return 32;
    }

    /* JADX INFO: renamed from: c */
    int m8567c() {
        return 32;
    }

    /* JADX INFO: renamed from: d */
    int m8568d() {
        return this.f7502f;
    }

    /* JADX INFO: renamed from: e */
    int m8569e() {
        return this.f7501e;
    }

    /* JADX INFO: renamed from: f */
    int m8570f() {
        return this.f7499c;
    }

    /* JADX INFO: renamed from: g */
    int m8571g() {
        return this.f7500d;
    }

    /* JADX INFO: renamed from: h */
    int m8572h() {
        return this.f7497a;
    }

    /* JADX INFO: renamed from: i */
    EnumC2235j m8573i() {
        return this.f7504n;
    }
}
