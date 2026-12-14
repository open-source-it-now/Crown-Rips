package p329b2;

/* JADX INFO: renamed from: b2.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3982d {

    /* JADX INFO: renamed from: a */
    private boolean f16503a;

    /* JADX INFO: renamed from: b */
    private int f16504b;

    /* JADX INFO: renamed from: c */
    private int f16505c;

    public C3982d() {
        m18188a();
    }

    /* JADX INFO: renamed from: a */
    public void m18188a() {
        this.f16503a = false;
        this.f16504b = 4;
        m18190c();
    }

    /* JADX INFO: renamed from: b */
    public void m18189b() {
        this.f16505c++;
    }

    /* JADX INFO: renamed from: c */
    public void m18190c() {
        this.f16505c = 0;
    }

    /* JADX INFO: renamed from: d */
    public void m18191d(boolean z10) {
        this.f16503a = z10;
    }

    /* JADX INFO: renamed from: e */
    public boolean m18192e() {
        return this.f16503a && this.f16505c < this.f16504b;
    }
}
