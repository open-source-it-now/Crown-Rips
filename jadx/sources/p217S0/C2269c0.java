package p217S0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: S0.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2269c0 {

    /* JADX INFO: renamed from: b */
    private final C2276j f7749b;

    /* JADX INFO: renamed from: a */
    private final Map f7748a = new HashMap();

    /* JADX INFO: renamed from: d */
    private boolean f7751d = true;

    /* JADX INFO: renamed from: c */
    private final C2250L f7750c = null;

    public C2269c0(C2276j c2276j) {
        this.f7749b = c2276j;
    }

    /* JADX INFO: renamed from: d */
    private void m8841d() {
        C2276j c2276j = this.f7749b;
        if (c2276j != null) {
            c2276j.invalidate();
        }
        C2250L c2250l = this.f7750c;
        if (c2250l != null) {
            c2250l.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: b */
    public String m8843b(String str, String str2) {
        return m8842a(str2);
    }

    /* JADX INFO: renamed from: c */
    public final String m8844c(String str, String str2) {
        if (this.f7751d && this.f7748a.containsKey(str2)) {
            return (String) this.f7748a.get(str2);
        }
        String strM8843b = m8843b(str, str2);
        if (this.f7751d) {
            this.f7748a.put(str2, strM8843b);
        }
        return strM8843b;
    }

    /* JADX INFO: renamed from: e */
    public void m8845e(String str, String str2) {
        this.f7748a.put(str, str2);
        m8841d();
    }

    /* JADX INFO: renamed from: a */
    public String m8842a(String str) {
        return str;
    }
}
