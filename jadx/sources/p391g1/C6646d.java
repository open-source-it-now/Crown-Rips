package p391g1;

/* JADX INFO: renamed from: g1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6646d {

    /* JADX INFO: renamed from: a */
    private float f25931a;

    /* JADX INFO: renamed from: b */
    private float f25932b;

    public C6646d(float f10, float f11) {
        this.f25931a = f10;
        this.f25932b = f11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m29064a(float f10, float f11) {
        return this.f25931a == f10 && this.f25932b == f11;
    }

    /* JADX INFO: renamed from: b */
    public float m29065b() {
        return this.f25931a;
    }

    /* JADX INFO: renamed from: c */
    public float m29066c() {
        return this.f25932b;
    }

    /* JADX INFO: renamed from: d */
    public void m29067d(float f10, float f11) {
        this.f25931a = f10;
        this.f25932b = f11;
    }

    public String toString() {
        return m29065b() + "x" + m29066c();
    }

    public C6646d() {
        this(1.0f, 1.0f);
    }
}
