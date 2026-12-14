package p392g2;

import java.util.Arrays;

/* JADX INFO: renamed from: g2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6650d {

    /* JADX INFO: renamed from: a */
    private a f25962a = a.BITMAP_ONLY;

    /* JADX INFO: renamed from: b */
    private boolean f25963b = false;

    /* JADX INFO: renamed from: c */
    private float[] f25964c = null;

    /* JADX INFO: renamed from: d */
    private int f25965d = 0;

    /* JADX INFO: renamed from: e */
    private float f25966e = 0.0f;

    /* JADX INFO: renamed from: f */
    private int f25967f = 0;

    /* JADX INFO: renamed from: g */
    private float f25968g = 0.0f;

    /* JADX INFO: renamed from: h */
    private boolean f25969h = false;

    /* JADX INFO: renamed from: i */
    private boolean f25970i = false;

    /* JADX INFO: renamed from: j */
    private boolean f25971j = false;

    /* JADX INFO: renamed from: g2.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    /* JADX INFO: renamed from: a */
    public static C6650d m29116a(float f10) {
        return new C6650d().m29128m(f10);
    }

    /* JADX INFO: renamed from: e */
    private float[] m29117e() {
        if (this.f25964c == null) {
            this.f25964c = new float[8];
        }
        return this.f25964c;
    }

    /* JADX INFO: renamed from: b */
    public int m29118b() {
        return this.f25967f;
    }

    /* JADX INFO: renamed from: c */
    public float m29119c() {
        return this.f25966e;
    }

    /* JADX INFO: renamed from: d */
    public float[] m29120d() {
        return this.f25964c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C6650d c6650d = (C6650d) obj;
        if (this.f25963b == c6650d.f25963b && this.f25965d == c6650d.f25965d && Float.compare(c6650d.f25966e, this.f25966e) == 0 && this.f25967f == c6650d.f25967f && Float.compare(c6650d.f25968g, this.f25968g) == 0 && this.f25962a == c6650d.f25962a && this.f25969h == c6650d.f25969h && this.f25970i == c6650d.f25970i) {
            return Arrays.equals(this.f25964c, c6650d.f25964c);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m29121f() {
        return this.f25965d;
    }

    /* JADX INFO: renamed from: g */
    public float m29122g() {
        return this.f25968g;
    }

    /* JADX INFO: renamed from: h */
    public boolean m29123h() {
        return this.f25970i;
    }

    public int hashCode() {
        a aVar = this.f25962a;
        int iHashCode = (((aVar != null ? aVar.hashCode() : 0) * 31) + (this.f25963b ? 1 : 0)) * 31;
        float[] fArr = this.f25964c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f25965d) * 31;
        float f10 = this.f25966e;
        int iFloatToIntBits = (((iHashCode2 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + this.f25967f) * 31;
        float f11 = this.f25968g;
        return ((((iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31) + (this.f25969h ? 1 : 0)) * 31) + (this.f25970i ? 1 : 0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m29124i() {
        return this.f25971j;
    }

    /* JADX INFO: renamed from: j */
    public boolean m29125j() {
        return this.f25963b;
    }

    /* JADX INFO: renamed from: k */
    public a m29126k() {
        return this.f25962a;
    }

    /* JADX INFO: renamed from: l */
    public boolean m29127l() {
        return this.f25969h;
    }

    /* JADX INFO: renamed from: m */
    public C6650d m29128m(float f10) {
        Arrays.fill(m29117e(), f10);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C6650d m29129n(int i10) {
        this.f25965d = i10;
        this.f25962a = a.OVERLAY_COLOR;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C6650d m29130o(boolean z10) {
        this.f25970i = z10;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C6650d m29131p(a aVar) {
        this.f25962a = aVar;
        return this;
    }
}
