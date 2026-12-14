package p299Ya;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.HashMap;
import java.util.Map;
import la.InterfaceC8232j;
import na.C8385d;
import na.C8388g;
import na.C8389h;
import p387fa.C6611t;
import p411ha.InterfaceC6776a;

/* JADX INFO: renamed from: Ya.f */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3076f {

    /* JADX INFO: renamed from: a */
    private static Map f10994a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static Map f10995b = new HashMap();

    static {
        Map map = f10994a;
        C6611t c6611t = InterfaceC6776a.f26911c;
        map.put("SHA-256", c6611t);
        Map map2 = f10994a;
        C6611t c6611t2 = InterfaceC6776a.f26915e;
        map2.put("SHA-512", c6611t2);
        Map map3 = f10994a;
        C6611t c6611t3 = InterfaceC6776a.f26931m;
        map3.put("SHAKE128", c6611t3);
        Map map4 = f10994a;
        C6611t c6611t4 = InterfaceC6776a.f26933n;
        map4.put("SHAKE256", c6611t4);
        f10995b.put(c6611t, "SHA-256");
        f10995b.put(c6611t2, "SHA-512");
        f10995b.put(c6611t3, "SHAKE128");
        f10995b.put(c6611t4, "SHAKE256");
    }

    /* JADX INFO: renamed from: a */
    static InterfaceC8232j m11934a(C6611t c6611t) {
        if (c6611t.m29013r(InterfaceC6776a.f26911c)) {
            return new C8385d();
        }
        if (c6611t.m29013r(InterfaceC6776a.f26915e)) {
            return new C8388g();
        }
        if (c6611t.m29013r(InterfaceC6776a.f26931m)) {
            return new C8389h(128);
        }
        if (c6611t.m29013r(InterfaceC6776a.f26933n)) {
            return new C8389h(UserVerificationMethods.USER_VERIFY_HANDPRINT);
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + c6611t);
    }

    /* JADX INFO: renamed from: b */
    static String m11935b(C6611t c6611t) {
        String str = (String) f10995b.get(c6611t);
        if (str != null) {
            return str;
        }
        throw new IllegalArgumentException("unrecognized digest oid: " + c6611t);
    }

    /* JADX INFO: renamed from: c */
    static C6611t m11936c(String str) {
        C6611t c6611t = (C6611t) f10994a.get(str);
        if (c6611t != null) {
            return c6611t;
        }
        throw new IllegalArgumentException("unrecognized digest name: " + str);
    }
}
