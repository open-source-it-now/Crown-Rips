package p108J;

import android.util.Base64;
import java.util.List;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: J.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1016f {

    /* JADX INFO: renamed from: a */
    private final String f3339a;

    /* JADX INFO: renamed from: b */
    private final String f3340b;

    /* JADX INFO: renamed from: c */
    private final String f3341c;

    /* JADX INFO: renamed from: d */
    private final List f3342d;

    /* JADX INFO: renamed from: e */
    private final int f3343e;

    /* JADX INFO: renamed from: f */
    private final String f3344f;

    /* JADX INFO: renamed from: g */
    private final String f3345g;

    /* JADX INFO: renamed from: h */
    private final String f3346h;

    public C1016f(String str, String str2, String str3, List list) {
        this(str, str2, str3, list, null, null);
    }

    /* JADX INFO: renamed from: a */
    private String m3886a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    /* JADX INFO: renamed from: b */
    public List m3887b() {
        return this.f3342d;
    }

    /* JADX INFO: renamed from: c */
    public int m3888c() {
        return this.f3343e;
    }

    /* JADX INFO: renamed from: d */
    String m3889d() {
        return this.f3346h;
    }

    /* JADX INFO: renamed from: e */
    public String m3890e() {
        return this.f3339a;
    }

    /* JADX INFO: renamed from: f */
    public String m3891f() {
        return this.f3340b;
    }

    /* JADX INFO: renamed from: g */
    public String m3892g() {
        return this.f3341c;
    }

    /* JADX INFO: renamed from: h */
    public String m3893h() {
        return this.f3344f;
    }

    /* JADX INFO: renamed from: i */
    public String m3894i() {
        return this.f3345g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f3339a + ", mProviderPackage: " + this.f3340b + ", mQuery: " + this.f3341c + ", mSystemFont: " + this.f3344f + ", mVariationSettings: " + this.f3345g + ", mCertificates:");
        for (int i10 = 0; i10 < this.f3342d.size(); i10++) {
            sb2.append(" [");
            List list = (List) this.f3342d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f3343e);
        return sb2.toString();
    }

    public C1016f(String str, String str2, String str3, List list, String str4, String str5) {
        this.f3339a = (String) AbstractC1455f.m5377g(str);
        this.f3340b = (String) AbstractC1455f.m5377g(str2);
        this.f3341c = (String) AbstractC1455f.m5377g(str3);
        this.f3342d = (List) AbstractC1455f.m5377g(list);
        this.f3343e = 0;
        this.f3344f = str4;
        this.f3345g = str5;
        this.f3346h = m3886a(str, str2, str3, str4, str5);
    }
}
