package p289Y0;

import androidx.collection.C3497k;
import p217S0.C2277k;

/* JADX INFO: renamed from: Y0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2906g {

    /* JADX INFO: renamed from: b */
    private static final C2906g f10421b = new C2906g();

    /* JADX INFO: renamed from: a */
    private final C3497k f10422a = new C3497k(20);

    C2906g() {
    }

    /* JADX INFO: renamed from: b */
    public static C2906g m11370b() {
        return f10421b;
    }

    /* JADX INFO: renamed from: a */
    public C2277k m11371a(String str) {
        if (str == null) {
            return null;
        }
        return (C2277k) this.f10422a.get(str);
    }

    /* JADX INFO: renamed from: c */
    public void m11372c(String str, C2277k c2277k) {
        if (str == null) {
            return;
        }
        this.f10422a.put(str, c2277k);
    }
}
