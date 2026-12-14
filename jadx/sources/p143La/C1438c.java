package p143La;

import java.security.SecureRandom;

/* JADX INFO: renamed from: La.c */
/* JADX INFO: loaded from: classes.dex */
public class C1438c {

    /* JADX INFO: renamed from: d */
    public static final C1438c f4675d = new C1438c("ml-dsa-44", 2, 0);

    /* JADX INFO: renamed from: e */
    public static final C1438c f4676e = new C1438c("ml-dsa-65", 3, 0);

    /* JADX INFO: renamed from: f */
    public static final C1438c f4677f = new C1438c("ml-dsa-87", 5, 0);

    /* JADX INFO: renamed from: g */
    public static final C1438c f4678g = new C1438c("ml-dsa-44-with-sha512", 2, 1);

    /* JADX INFO: renamed from: h */
    public static final C1438c f4679h = new C1438c("ml-dsa-65-with-sha512", 3, 1);

    /* JADX INFO: renamed from: i */
    public static final C1438c f4680i = new C1438c("ml-dsa-87-with-sha512", 5, 1);

    /* JADX INFO: renamed from: a */
    private final int f4681a;

    /* JADX INFO: renamed from: b */
    private final String f4682b;

    /* JADX INFO: renamed from: c */
    private final int f4683c;

    private C1438c(String str, int i10, int i11) {
        this.f4682b = str;
        this.f4681a = i10;
        this.f4683c = i11;
    }

    /* JADX INFO: renamed from: a */
    C1436a m5309a(SecureRandom secureRandom) {
        return new C1436a(this.f4681a, secureRandom);
    }

    /* JADX INFO: renamed from: b */
    public String m5310b() {
        return this.f4682b;
    }
}
