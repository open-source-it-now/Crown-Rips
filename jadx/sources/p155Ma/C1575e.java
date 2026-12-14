package p155Ma;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8224b;

/* JADX INFO: renamed from: Ma.e */
/* JADX INFO: loaded from: classes.dex */
public class C1575e implements InterfaceC8224b {

    /* JADX INFO: renamed from: d */
    public static final C1575e f5293d = new C1575e("ML-KEM-512", 2, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: e */
    public static final C1575e f5294e = new C1575e("ML-KEM-768", 3, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: f */
    public static final C1575e f5295f = new C1575e("ML-KEM-1024", 4, UserVerificationMethods.USER_VERIFY_HANDPRINT);

    /* JADX INFO: renamed from: a */
    private final String f5296a;

    /* JADX INFO: renamed from: b */
    private final int f5297b;

    /* JADX INFO: renamed from: c */
    private final int f5298c;

    private C1575e(String str, int i10, int i11) {
        this.f5296a = str;
        this.f5297b = i10;
        this.f5298c = i11;
    }

    /* JADX INFO: renamed from: a */
    public C1572b m5926a() {
        return new C1572b(this.f5297b);
    }

    /* JADX INFO: renamed from: b */
    public String m5927b() {
        return this.f5296a;
    }
}
