package la;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.math.BigInteger;
import java.security.Permission;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import p450ka.AbstractC7928a;
import p587vb.AbstractC9280c;
import qa.C8835b;
import qa.C8836c;
import qa.C8837d;
import qa.C8838e;

/* JADX INFO: renamed from: la.g */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8229g {

    /* JADX INFO: renamed from: a */
    private static final Logger f31173a = Logger.getLogger(AbstractC8229g.class.getName());

    /* JADX INFO: renamed from: b */
    private static final Permission f31174b = new C8228f("globalConfig");

    /* JADX INFO: renamed from: c */
    private static final Permission f31175c = new C8228f("threadLocalConfig");

    /* JADX INFO: renamed from: d */
    private static final Permission f31176d = new C8228f("defaultRandomConfig");

    /* JADX INFO: renamed from: e */
    private static final Permission f31177e = new C8228f("constraints");

    /* JADX INFO: renamed from: f */
    private static final ThreadLocal f31178f = new ThreadLocal();

    /* JADX INFO: renamed from: g */
    private static final Map f31179g = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: h */
    private static final InterfaceC8236n f31180h = new c(null);

    /* JADX INFO: renamed from: i */
    private static final InterfaceC8227e f31181i;

    /* JADX INFO: renamed from: j */
    private static final AtomicReference f31182j;

    /* JADX INFO: renamed from: k */
    private static final boolean f31183k;

    /* JADX INFO: renamed from: l */
    private static final AtomicReference f31184l;

    /* JADX INFO: renamed from: la.g$b */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final b f31185c = new b("ecImplicitlyCA", AbstractC7928a.class);

        /* JADX INFO: renamed from: d */
        public static final b f31186d = new b("dhDefaultParams", C8835b.class);

        /* JADX INFO: renamed from: e */
        public static final b f31187e = new b("dsaDefaultParams", C8837d.class);

        /* JADX INFO: renamed from: a */
        private final String f31188a;

        /* JADX INFO: renamed from: b */
        private final Class f31189b;

        private b(String str, Class cls) {
            this.f31188a = str;
            this.f31189b = cls;
        }
    }

    /* JADX INFO: renamed from: la.g$c */
    private static class c implements InterfaceC8236n {

        /* JADX INFO: renamed from: a */
        final ThreadLocal f31190a;

        private c() {
            this.f31190a = new ThreadLocal();
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    static {
        a aVar = new a();
        f31181i = aVar;
        f31182j = new AtomicReference();
        AtomicReference atomicReference = new AtomicReference();
        f31184l = atomicReference;
        C8837d c8837d = new C8837d(new BigInteger("fca682ce8e12caba26efccf7110e526db078b05edecbcd1eb4a208f3ae1617ae01f35b91a47e6df63413c5e12ed0899bcd132acd50d99151bdc43ee737592e17", 16), new BigInteger("962eddcc369cba8ebb260ee6b6a126d9346e38c5", 16), new BigInteger("678471b27a9cf44ee91a49c5147db1a9aaf244f05a434d6486931d2d14271b9e35030b71fd73da179069b32e2935630e1c2062354d0da20a6c416e50be794ca4", 16), new C8838e(AbstractC9280c.m39763a("b869c82b35d70e1b1ff91b28e37a62ecdc34409b"), 123));
        C8837d c8837d2 = new C8837d(new BigInteger("e9e642599d355f37c97ffd3567120b8e25c9cd43e927b3a9670fbec5d890141922d2c3b3ad2480093799869d1e846aab49fab0ad26d2ce6a22219d470bce7d777d4a21fbe9c270b57f607002f3cef8393694cf45ee3688c11a8c56ab127a3daf", 16), new BigInteger("9cdbd84c9f1ac2f38d0f80f42ab952e7338bf511", 16), new BigInteger("30470ad5a005fb14ce2d9dcd87e38bc7d1b1c5facbaecbe95f190aa7a31d23c4dbbcbe06174544401a5b2c020965d8c2bd2171d3668445771f74ba084d2029d83c1c158547f3a9f1a2715be23d51ae4d3e5a1f6a7064f316933a346d3f529252", 16), new C8838e(AbstractC9280c.m39763a("77d0f8c4dad15eb8c4f2f8d6726cefd96d5bb399"), 263));
        C8837d c8837d3 = new C8837d(new BigInteger("fd7f53811d75122952df4a9c2eece4e7f611b7523cef4400c31e3f80b6512669455d402251fb593d8d58fabfc5f5ba30f6cb9b556cd7813b801d346ff26660b76b9950a5a49f9fe8047b1022c24fbba9d7feb7c61bf83b57e7c6a8a6150f04fb83f6d3c51ec3023554135a169132f675f3ae2b61d72aeff22203199dd14801c7", 16), new BigInteger("9760508f15230bccb292b982a2eb840bf0581cf5", 16), new BigInteger("f7e1a085d69b3ddecbbcab5c36b857b97994afbbfa3aea82f9574c0b3d0782675159578ebad4594fe67107108180b449167123e84c281613b7cf09328cc8a6e13c167a8b547c8d28e0a3ae1e2bb3a675916ea37f0bfa213562f1fb627a01243bcca4f1bea8519089a883dfe15ae59f06928b665e807b552564014c3bfecf492a", 16), new C8838e(AbstractC9280c.m39763a("8d5155894229d5e689ee01e6018a237e2cae64cd"), 92));
        C8837d c8837d4 = new C8837d(new BigInteger("95475cf5d93e596c3fcd1d902add02f427f5f3c7210313bb45fb4d5bb2e5fe1cbd678cd4bbdd84c9836be1f31c0777725aeb6c2fc38b85f48076fa76bcd8146cc89a6fb2f706dd719898c2083dc8d896f84062e2c9c94d137b054a8d8096adb8d51952398eeca852a0af12df83e475aa65d4ec0c38a9560d5661186ff98b9fc9eb60eee8b030376b236bc73be3acdbd74fd61c1d2475fa3077b8f080467881ff7e1ca56fee066d79506ade51edbb5443a563927dbc4ba520086746175c8885925ebc64c6147906773496990cb714ec667304e261faee33b3cbdf008e0c3fa90650d97d3909c9275bf4ac86ffcb3d03e6dfc8ada5934242dd6d3bcca2a406cb0b", 16), new BigInteger("f8183668ba5fc5bb06b5981e6d8b795d30b8978d43ca0ec572e37e09939a9773", 16), new BigInteger("42debb9da5b3d88cc956e08787ec3f3a09bba5f48b889a74aaf53174aa0fbe7e3c5b8fcd7a53bef563b0e98560328960a9517f4014d3325fc7962bf1e049370d76d1314a76137e792f3f0db859d095e4a5b932024f079ecf2ef09c797452b0770e1350782ed57ddf794979dcef23cb96f183061965c4ebc93c9c71c56b925955a75f94cccf1449ac43d586d0beee43251b0b2287349d68de0d144403f13e802f4146d882e057af19b6f6275c6676c8fa0e3ca2713a3257fd1b27d0639f695e347d8d1cf9ac819a26ca9b04cb0eb9b7b035988d15bbac65212a55239cfc7e58fae38d7250ab9991ffbc97134025fe8ce04c4399ad96569be91a546f4978693c7a", 16), new C8838e(AbstractC9280c.m39763a("b0b4417601b59cbc9d8ac8f935cadaec4f5fbb2f23785609ae466748d9b5a536"), 497));
        m35278d(b.f31187e, c8837d, c8837d2, c8837d3, c8837d4);
        m35278d(b.f31186d, m35280f(c8837d), m35280f(c8837d2), m35280f(c8837d3), m35280f(c8837d4));
        atomicReference.set(m35277c());
        f31183k = atomicReference.get() != aVar;
    }

    /* JADX INFO: renamed from: a */
    public static void m35275a(InterfaceC8225c interfaceC8225c) {
        ((InterfaceC8227e) f31184l.get()).mo35274a(interfaceC8225c);
    }

    /* JADX INFO: renamed from: b */
    private static int m35276b(int i10) {
        if (i10 <= 1024) {
            return 160;
        }
        if (i10 <= 2048) {
            return 224;
        }
        if (i10 <= 3072) {
            return UserVerificationMethods.USER_VERIFY_HANDPRINT;
        }
        if (i10 <= 7680) {
            return 384;
        }
        return UserVerificationMethods.USER_VERIFY_NONE;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC8227e m35277c() {
        return f31181i;
    }

    /* JADX INFO: renamed from: d */
    private static void m35278d(b bVar, Object... objArr) {
        if (!bVar.f31189b.isAssignableFrom(objArr[0].getClass())) {
            throw new IllegalArgumentException("Bad property value passed");
        }
        m35279e(bVar, objArr);
        f31179g.put(bVar.f31188a, objArr);
    }

    /* JADX INFO: renamed from: e */
    private static void m35279e(b bVar, Object[] objArr) {
        ThreadLocal threadLocal = f31178f;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
        }
        map.put(bVar.f31188a, objArr);
    }

    /* JADX INFO: renamed from: f */
    private static C8835b m35280f(C8837d c8837d) {
        return new C8835b(c8837d.m37751b(), c8837d.m37750a(), c8837d.m37752c(), m35276b(c8837d.m37751b().bitLength()), 0, null, new C8836c(c8837d.m37753d().m37755b(), c8837d.m37753d().m37754a()));
    }

    /* JADX INFO: renamed from: la.g$a */
    static class a implements InterfaceC8227e {
        a() {
        }

        @Override // la.InterfaceC8227e
        /* JADX INFO: renamed from: a */
        public void mo35274a(InterfaceC8225c interfaceC8225c) {
        }
    }
}
