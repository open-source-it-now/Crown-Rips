package p227Sa;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8224b;

/* JADX INFO: renamed from: Sa.d */
/* JADX INFO: loaded from: classes.dex */
public class C2349d implements InterfaceC8224b {

    /* JADX INFO: renamed from: a */
    private final String f8108a;

    /* JADX INFO: renamed from: b */
    private final int f8109b;

    /* JADX INFO: renamed from: c */
    private final int f8110c;

    /* JADX INFO: renamed from: d */
    private final C2347b f8111d;

    /* JADX INFO: renamed from: e */
    public static final C2349d f8092e = new C2349d("lightsaberkem128r3", 2, 128, false, false);

    /* JADX INFO: renamed from: f */
    public static final C2349d f8093f = new C2349d("saberkem128r3", 3, 128, false, false);

    /* JADX INFO: renamed from: i */
    public static final C2349d f8094i = new C2349d("firesaberkem128r3", 4, 128, false, false);

    /* JADX INFO: renamed from: n */
    public static final C2349d f8095n = new C2349d("lightsaberkem192r3", 2, JfifUtil.MARKER_SOFn, false, false);

    /* JADX INFO: renamed from: o */
    public static final C2349d f8096o = new C2349d("saberkem192r3", 3, JfifUtil.MARKER_SOFn, false, false);

    /* JADX INFO: renamed from: p */
    public static final C2349d f8097p = new C2349d("firesaberkem192r3", 4, JfifUtil.MARKER_SOFn, false, false);

    /* JADX INFO: renamed from: q */
    public static final C2349d f8098q = new C2349d("lightsaberkem256r3", 2, UserVerificationMethods.USER_VERIFY_HANDPRINT, false, false);

    /* JADX INFO: renamed from: r */
    public static final C2349d f8099r = new C2349d("saberkem256r3", 3, UserVerificationMethods.USER_VERIFY_HANDPRINT, false, false);

    /* JADX INFO: renamed from: s */
    public static final C2349d f8100s = new C2349d("firesaberkem256r3", 4, UserVerificationMethods.USER_VERIFY_HANDPRINT, false, false);

    /* JADX INFO: renamed from: t */
    public static final C2349d f8101t = new C2349d("lightsaberkem90sr3", 2, UserVerificationMethods.USER_VERIFY_HANDPRINT, true, false);

    /* JADX INFO: renamed from: u */
    public static final C2349d f8102u = new C2349d("saberkem90sr3", 3, UserVerificationMethods.USER_VERIFY_HANDPRINT, true, false);

    /* JADX INFO: renamed from: v */
    public static final C2349d f8103v = new C2349d("firesaberkem90sr3", 4, UserVerificationMethods.USER_VERIFY_HANDPRINT, true, false);

    /* JADX INFO: renamed from: w */
    public static final C2349d f8104w = new C2349d("ulightsaberkemr3", 2, UserVerificationMethods.USER_VERIFY_HANDPRINT, false, true);

    /* JADX INFO: renamed from: x */
    public static final C2349d f8105x = new C2349d("usaberkemr3", 3, UserVerificationMethods.USER_VERIFY_HANDPRINT, false, true);

    /* JADX INFO: renamed from: y */
    public static final C2349d f8106y = new C2349d("ufiresaberkemr3", 4, UserVerificationMethods.USER_VERIFY_HANDPRINT, false, true);

    /* JADX INFO: renamed from: z */
    public static final C2349d f8107z = new C2349d("ulightsaberkem90sr3", 2, UserVerificationMethods.USER_VERIFY_HANDPRINT, true, true);

    /* JADX INFO: renamed from: A */
    public static final C2349d f8090A = new C2349d("usaberkem90sr3", 3, UserVerificationMethods.USER_VERIFY_HANDPRINT, true, true);

    /* JADX INFO: renamed from: B */
    public static final C2349d f8091B = new C2349d("ufiresaberkem90sr3", 4, UserVerificationMethods.USER_VERIFY_HANDPRINT, true, true);

    public C2349d(String str, int i10, int i11, boolean z10, boolean z11) {
        this.f8108a = str;
        this.f8109b = i10;
        this.f8110c = i11;
        this.f8111d = new C2347b(i10, i11, z10, z11);
    }
}
