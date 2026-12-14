package p083Ga;

import la.InterfaceC8224b;

/* JADX INFO: renamed from: Ga.b */
/* JADX INFO: loaded from: classes.dex */
public class C0845b implements InterfaceC8224b {

    /* JADX INFO: renamed from: d */
    public static final C0845b f2719d = new C0845b("falcon-512", 9, 40);

    /* JADX INFO: renamed from: e */
    public static final C0845b f2720e = new C0845b("falcon-1024", 10, 40);

    /* JADX INFO: renamed from: a */
    private final String f2721a;

    /* JADX INFO: renamed from: b */
    private final int f2722b;

    /* JADX INFO: renamed from: c */
    private final int f2723c;

    private C0845b(String str, int i10, int i11) {
        if (i10 < 1 || i10 > 10) {
            throw new IllegalArgumentException("Log N degree should be between 1 and 10");
        }
        this.f2721a = str;
        this.f2722b = i10;
        this.f2723c = i11;
    }

    /* JADX INFO: renamed from: a */
    public int m3284a() {
        return this.f2722b;
    }

    /* JADX INFO: renamed from: b */
    public String m3285b() {
        return this.f2721a;
    }
}
