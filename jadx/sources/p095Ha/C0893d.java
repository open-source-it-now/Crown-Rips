package p095Ha;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import la.InterfaceC8224b;
import la.InterfaceC8239q;
import na.C8389h;

/* JADX INFO: renamed from: Ha.d */
/* JADX INFO: loaded from: classes.dex */
public class C0893d implements InterfaceC8224b {

    /* JADX INFO: renamed from: i */
    private static final short[] f2875i;

    /* JADX INFO: renamed from: n */
    private static final short[] f2876n;

    /* JADX INFO: renamed from: o */
    private static final short[] f2877o;

    /* JADX INFO: renamed from: p */
    public static final C0893d f2878p;

    /* JADX INFO: renamed from: q */
    public static final C0893d f2879q;

    /* JADX INFO: renamed from: r */
    public static final C0893d f2880r;

    /* JADX INFO: renamed from: s */
    public static final C0893d f2881s;

    /* JADX INFO: renamed from: t */
    public static final C0893d f2882t;

    /* JADX INFO: renamed from: u */
    public static final C0893d f2883u;

    /* JADX INFO: renamed from: a */
    private final String f2884a;

    /* JADX INFO: renamed from: b */
    private final int f2885b;

    /* JADX INFO: renamed from: c */
    private final int f2886c;

    /* JADX INFO: renamed from: d */
    private final int f2887d;

    /* JADX INFO: renamed from: e */
    private final int f2888e;

    /* JADX INFO: renamed from: f */
    private final C0890a f2889f;

    static {
        short[] sArr = {4643, 13363, 20579, 25843, 29227, 31145, 32103, 32525, 32689, 32745, 32762, 32766, Short.MAX_VALUE};
        f2875i = sArr;
        short[] sArr2 = {5638, 15915, 23689, 28571, 31116, 32217, 32613, 32731, 32760, 32766, Short.MAX_VALUE};
        f2876n = sArr2;
        short[] sArr3 = {9142, 23462, 30338, 32361, 32725, 32765, Short.MAX_VALUE};
        f2877o = sArr3;
        f2878p = new C0893d("frodokem640aes", 640, 15, 2, sArr, new C8389h(128), new AbstractC0892c.a(640, 32768));
        f2879q = new C0893d("frodokem640shake", 640, 15, 2, sArr, new C8389h(128), new AbstractC0892c.b(640, 32768));
        f2880r = new C0893d("frodokem976aes", 976, 16, 3, sArr2, new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT), new AbstractC0892c.a(976, 65536));
        f2881s = new C0893d("frodokem976shake", 976, 16, 3, sArr2, new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT), new AbstractC0892c.b(976, 65536));
        f2882t = new C0893d("frodokem1344aes", 1344, 16, 4, sArr3, new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT), new AbstractC0892c.a(1344, 65536));
        f2883u = new C0893d("frodokem1344shake", 1344, 16, 4, sArr3, new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT), new AbstractC0892c.b(1344, 65536));
    }

    private C0893d(String str, int i10, int i11, int i12, short[] sArr, InterfaceC8239q interfaceC8239q, AbstractC0892c abstractC0892c) {
        this.f2884a = str;
        this.f2885b = i10;
        this.f2886c = i11;
        this.f2887d = i12;
        this.f2888e = i12 * 64;
        this.f2889f = new C0890a(i10, i11, i12, sArr, interfaceC8239q, abstractC0892c);
    }
}
