package p289Y0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: Y0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2904e {

    /* JADX INFO: renamed from: c */
    public static final C2904e f10418c = new C2904e("COMPOSITION");

    /* JADX INFO: renamed from: a */
    private final List f10419a;

    /* JADX INFO: renamed from: b */
    private InterfaceC2905f f10420b;

    public C2904e(String... strArr) {
        this.f10419a = Arrays.asList(strArr);
    }

    /* JADX INFO: renamed from: b */
    private boolean m11361b() {
        List list = this.f10419a;
        return ((String) list.get(list.size() - 1)).equals("**");
    }

    /* JADX INFO: renamed from: f */
    private boolean m11362f(String str) {
        return "__container".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public C2904e m11363a(String str) {
        C2904e c2904e = new C2904e(this);
        c2904e.f10419a.add(str);
        return c2904e;
    }

    /* JADX INFO: renamed from: c */
    public boolean m11364c(String str, int i10) {
        if (i10 >= this.f10419a.size()) {
            return false;
        }
        boolean z10 = i10 == this.f10419a.size() - 1;
        String str2 = (String) this.f10419a.get(i10);
        if (!str2.equals("**")) {
            return (z10 || (i10 == this.f10419a.size() + (-2) && m11361b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z10 && ((String) this.f10419a.get(i10 + 1)).equals(str)) {
            return i10 == this.f10419a.size() + (-2) || (i10 == this.f10419a.size() + (-3) && m11361b());
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < this.f10419a.size() - 1) {
            return false;
        }
        return ((String) this.f10419a.get(i11)).equals(str);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC2905f m11365d() {
        return this.f10420b;
    }

    /* JADX INFO: renamed from: e */
    public int m11366e(String str, int i10) {
        if (m11362f(str)) {
            return 0;
        }
        if (((String) this.f10419a.get(i10)).equals("**")) {
            return (i10 != this.f10419a.size() - 1 && ((String) this.f10419a.get(i10 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2904e c2904e = (C2904e) obj;
            if (!this.f10419a.equals(c2904e.f10419a)) {
                return false;
            }
            InterfaceC2905f interfaceC2905f = this.f10420b;
            if (interfaceC2905f != null) {
                return interfaceC2905f.equals(c2904e.f10420b);
            }
            if (c2904e.f10420b == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public boolean m11367g(String str, int i10) {
        if (m11362f(str)) {
            return true;
        }
        if (i10 >= this.f10419a.size()) {
            return false;
        }
        return ((String) this.f10419a.get(i10)).equals(str) || ((String) this.f10419a.get(i10)).equals("**") || ((String) this.f10419a.get(i10)).equals("*");
    }

    /* JADX INFO: renamed from: h */
    public boolean m11368h(String str, int i10) {
        return "__container".equals(str) || i10 < this.f10419a.size() - 1 || ((String) this.f10419a.get(i10)).equals("**");
    }

    public int hashCode() {
        int iHashCode = this.f10419a.hashCode() * 31;
        InterfaceC2905f interfaceC2905f = this.f10420b;
        return iHashCode + (interfaceC2905f != null ? interfaceC2905f.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public C2904e m11369i(InterfaceC2905f interfaceC2905f) {
        C2904e c2904e = new C2904e(this);
        c2904e.f10420b = interfaceC2905f;
        return c2904e;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f10419a);
        sb2.append(",resolved=");
        sb2.append(this.f10420b != null);
        sb2.append('}');
        return sb2.toString();
    }

    private C2904e(C2904e c2904e) {
        this.f10419a = new ArrayList(c2904e.f10419a);
        this.f10420b = c2904e.f10420b;
    }
}
