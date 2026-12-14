package p387fa;

/* JADX INFO: renamed from: fa.Q0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6564Q0 {

    /* JADX INFO: renamed from: a */
    private String f25791a;

    /* JADX INFO: renamed from: b */
    private int f25792b = 0;

    public C6564Q0(String str) {
        this.f25791a = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m28897a() {
        return this.f25792b != -1;
    }

    /* JADX INFO: renamed from: b */
    public String m28898b() {
        int i10 = this.f25792b;
        if (i10 == -1) {
            return null;
        }
        int iIndexOf = this.f25791a.indexOf(46, i10);
        if (iIndexOf == -1) {
            String strSubstring = this.f25791a.substring(this.f25792b);
            this.f25792b = -1;
            return strSubstring;
        }
        String strSubstring2 = this.f25791a.substring(this.f25792b, iIndexOf);
        this.f25792b = iIndexOf + 1;
        return strSubstring2;
    }
}
