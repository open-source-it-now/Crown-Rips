package p071Fa;

import java.security.SecureRandom;

/* JADX INFO: renamed from: Fa.c */
/* JADX INFO: loaded from: classes.dex */
public class C0756c {

    /* JADX INFO: renamed from: d */
    public static final C0756c f2430d = new C0756c("dilithium2", 2, false);

    /* JADX INFO: renamed from: e */
    public static final C0756c f2431e = new C0756c("dilithium3", 3, false);

    /* JADX INFO: renamed from: f */
    public static final C0756c f2432f = new C0756c("dilithium5", 5, false);

    /* JADX INFO: renamed from: a */
    private final int f2433a;

    /* JADX INFO: renamed from: b */
    private final String f2434b;

    /* JADX INFO: renamed from: c */
    private final boolean f2435c;

    private C0756c(String str, int i10, boolean z10) {
        this.f2434b = str;
        this.f2433a = i10;
        this.f2435c = z10;
    }

    /* JADX INFO: renamed from: a */
    C0754a m2992a(SecureRandom secureRandom) {
        return new C0754a(this.f2433a, secureRandom, this.f2435c);
    }

    /* JADX INFO: renamed from: b */
    public String m2993b() {
        return this.f2434b;
    }
}
