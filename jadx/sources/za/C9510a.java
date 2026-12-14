package za;

import android.support.v4.media.session.AbstractC3267b;
import bb.C4042c;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ga.InterfaceC6693a;
import gb.C6696c;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
import la.AbstractC8229g;
import la.InterfaceC8225c;
import lb.C8242c;
import p023Ba.InterfaceC0212g;
import p324ab.C3251c;
import p348cb.C4163c;
import p361db.C6086c;
import p374eb.C6206c;
import p387fa.C6611t;
import p388fb.C6627c;
import p411ha.InterfaceC6776a;
import p412hb.C6779c;
import p424ia.InterfaceC6879a;
import p425ib.C6883c;
import p438jb.C7808c;
import p451kb.C7931c;
import p475mb.C8316c;
import p487nb.C8393c;
import p514pb.C8653f;
import p514pb.C8654g;
import p538ra.InterfaceC8896a;
import p575ub.AbstractC9178i;
import p599wa.AbstractC9314a;
import p612xa.InterfaceC9358a;
import ua.C9168c;
import va.InterfaceC9276a;

/* JADX INFO: renamed from: za.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C9510a extends Provider {

    /* JADX INFO: renamed from: b */
    private static final Logger f35498b = Logger.getLogger(C9510a.class.getName());

    /* JADX INFO: renamed from: c */
    private static String f35499c = "BouncyCastle Security Provider v1.81";

    /* JADX INFO: renamed from: d */
    public static final InterfaceC9276a f35500d = new C9511b();

    /* JADX INFO: renamed from: e */
    private static final Map f35501e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final Class f35502f = AbstractC9314a.m39853a(C9510a.class, "java.security.cert.PKIXRevocationChecker");

    /* JADX INFO: renamed from: i */
    private static final String[] f35503i = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};

    /* JADX INFO: renamed from: n */
    private static final String[] f35504n = {"SipHash", "SipHash128", "Poly1305"};

    /* JADX INFO: renamed from: o */
    private static final InterfaceC8225c[] f35505o = {m40389n("AES", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("ARC4", 20), m40389n("ARIA", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("Blowfish", 128), m40389n("Camellia", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("CAST5", 128), m40389n("CAST6", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("ChaCha", 128), m40389n("DES", 56), m40389n("DESede", 112), m40389n("GOST28147", 128), m40389n("Grainv1", 128), m40389n("Grain128", 128), m40389n("HC128", 128), m40389n("HC256", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("IDEA", 128), m40389n("Noekeon", 128), m40389n("RC2", 128), m40389n("RC5", 128), m40389n("RC6", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("Rijndael", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("Salsa20", 128), m40389n("SEED", 128), m40389n("Serpent", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("Shacal2", 128), m40389n("Skipjack", 80), m40389n("SM4", 128), m40389n("TEA", 128), m40389n("Twofish", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("Threefish", 128), m40389n("VMPC", 128), m40389n("VMPCKSA3", 128), m40389n("XTEA", 128), m40389n("XSalsa20", 128), m40389n("OpenSSLPBKDF", 128), m40389n("DSTU7624", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("GOST3412_2015", UserVerificationMethods.USER_VERIFY_HANDPRINT), m40389n("Zuc", 128)};

    /* JADX INFO: renamed from: p */
    private static final String[] f35506p = {"X509", "IES", "COMPOSITE", "EXTERNAL", "CompositeSignatures", "NoSig"};

    /* JADX INFO: renamed from: q */
    private static final String[] f35507q = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "SPHINCSPlus", "Dilithium", "Falcon", "NTRU", "CONTEXT", "SLHDSA", "MLDSA", "MLKEM"};

    /* JADX INFO: renamed from: r */
    private static final String[] f35508r = {"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};

    /* JADX INFO: renamed from: s */
    private static final String[] f35509s = {"BC", "BCFKS", "PKCS12"};

    /* JADX INFO: renamed from: t */
    private static final String[] f35510t = {"DRBG"};

    /* JADX INFO: renamed from: a */
    private Map f35511a;

    /* JADX INFO: renamed from: za.a$a */
    class a implements PrivilegedAction {
        a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            C9510a.this.m40390o();
            return null;
        }
    }

    /* JADX INFO: renamed from: za.a$b */
    class b implements PrivilegedAction {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f35513a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f35514b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f35515c;

        b(String str, String str2, String str3) {
            this.f35513a = str;
            this.f35514b = str2;
            this.f35515c = str3;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Provider.Service run() {
            Provider.Service service = C9510a.super.getService(this.f35513a, this.f35514b);
            if (service == null || service.getClassName() == null) {
                return null;
            }
            C9510a.this.f35511a.put(this.f35515c, service);
            C9510a.super.remove(service.getType() + "." + service.getAlgorithm());
            C9510a.super.putService(service);
            return service;
        }
    }

    /* JADX INFO: renamed from: za.a$c */
    private static class c implements InterfaceC8225c {

        /* JADX INFO: renamed from: a */
        private final String f35517a;

        /* JADX INFO: renamed from: b */
        private final int f35518b;

        c(String str, int i10) {
            this.f35517a = str;
            this.f35518b = i10;
        }

        @Override // la.InterfaceC8225c
        /* JADX INFO: renamed from: a */
        public String mo35273a() {
            return this.f35517a;
        }
    }

    public C9510a() {
        super("BC", 1.81d, f35499c);
        this.f35511a = new ConcurrentHashMap();
        AccessController.doPrivileged(new a());
    }

    /* JADX INFO: renamed from: j */
    private void m40385j(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            m40388m(str, strArr[i10]);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m40386k(String str, InterfaceC8225c[] interfaceC8225cArr) {
        for (int i10 = 0; i10 != interfaceC8225cArr.length; i10++) {
            InterfaceC8225c interfaceC8225c = interfaceC8225cArr[i10];
            AbstractC8229g.m35275a(interfaceC8225c);
            m40388m(str, interfaceC8225c.mo35273a());
        }
    }

    /* JADX INFO: renamed from: l */
    private void m40387l() {
        m40391h(InterfaceC6693a.f26352a0, new C8393c());
        m40391h(InterfaceC6693a.f26359b0, new C8393c());
        m40391h(InterfaceC6693a.f26366c0, new C8393c());
        m40391h(InterfaceC6693a.f26373d0, new C8393c());
        m40391h(InterfaceC6693a.f26380e0, new C8393c());
        m40391h(InterfaceC6693a.f26387f0, new C8393c());
        m40391h(InterfaceC6693a.f26394g0, new C8393c());
        m40391h(InterfaceC6693a.f26401h0, new C8393c());
        m40391h(InterfaceC6693a.f26408i0, new C8393c());
        m40391h(InterfaceC6693a.f26415j0, new C8393c());
        m40391h(InterfaceC6693a.f26422k0, new C8393c());
        m40391h(InterfaceC6693a.f26429l0, new C8393c());
        m40391h(InterfaceC6693a.f26436m0, new C8393c());
        m40391h(InterfaceC6693a.f26443n0, new C8393c());
        m40391h(InterfaceC6693a.f26449o0, new C8393c());
        m40391h(InterfaceC6693a.f26455p0, new C8393c());
        m40391h(InterfaceC6693a.f26461q0, new C8393c());
        m40391h(InterfaceC6693a.f26467r0, new C8393c());
        m40391h(InterfaceC6693a.f26473s0, new C8393c());
        m40391h(InterfaceC6693a.f26479t0, new C8393c());
        m40391h(InterfaceC6693a.f26485u0, new C8393c());
        m40391h(InterfaceC6693a.f26491v0, new C8393c());
        m40391h(InterfaceC6693a.f26497w0, new C8393c());
        m40391h(InterfaceC6693a.f26503x0, new C8393c());
        m40391h(InterfaceC6693a.f26509y0, new C8393c());
        m40391h(InterfaceC6693a.f26515z0, new C8393c());
        m40391h(InterfaceC6693a.f26196A0, new C8393c());
        m40391h(InterfaceC6693a.f26202B0, new C8393c());
        m40391h(InterfaceC6693a.f26208C0, new C8393c());
        m40391h(InterfaceC6693a.f26214D0, new C8393c());
        m40391h(InterfaceC6693a.f26220E0, new C8393c());
        m40391h(InterfaceC6693a.f26226F0, new C8393c());
        m40391h(InterfaceC6693a.f26232G0, new C8393c());
        m40391h(InterfaceC6693a.f26238H0, new C8393c());
        m40391h(InterfaceC6693a.f26244I0, new C8393c());
        m40391h(InterfaceC6693a.f26250J0, new C8393c());
        m40391h(InterfaceC6693a.f26256K0, new C8393c());
        m40391h(InterfaceC6693a.f26274N0, new C8393c());
        m40391h(InterfaceC6693a.f26286P0, new C8393c());
        m40391h(InterfaceC6693a.f26298R0, new C8393c());
        m40391h(new C6611t("1.3.9999.6.4.10"), new C8393c());
        m40391h(InterfaceC6693a.f26304S0, new C8393c());
        m40391h(InterfaceC6693a.f26316U0, new C8393c());
        m40391h(InterfaceC6693a.f26328W0, new C8393c());
        m40391h(InterfaceC0212g.f809r, new C8316c());
        m40391h(InterfaceC0212g.f813v, new C6883c());
        m40391h(InterfaceC0212g.f814w, new C8653f());
        m40391h(InterfaceC8896a.f33276a, new C8653f());
        m40391h(InterfaceC0212g.f762F, new C8654g());
        m40391h(InterfaceC8896a.f33277b, new C8654g());
        m40391h(InterfaceC6879a.f27333R0, new C6696c());
        m40391h(InterfaceC6693a.f26456p1, new C7931c());
        m40391h(InterfaceC6693a.f26239H1, new C6086c());
        m40391h(InterfaceC6693a.f26257K1, new C6086c());
        m40391h(InterfaceC6776a.f26902X0, new C9168c());
        m40391h(InterfaceC6776a.f26904Y0, new C9168c());
        m40391h(InterfaceC6776a.f26906Z0, new C9168c());
        m40391h(InterfaceC6693a.f26305S1, new C4163c());
        m40391h(InterfaceC6693a.f26311T1, new C4163c());
        m40391h(InterfaceC6693a.f26317U1, new C4163c());
        m40391h(InterfaceC6693a.f26323V1, new C4163c());
        m40391h(InterfaceC6693a.f26329W1, new C4163c());
        m40391h(InterfaceC6693a.f26335X1, new C4163c());
        m40391h(InterfaceC6693a.f26216D2, new C4042c());
        m40391h(InterfaceC6693a.f26228F2, new C4042c());
        m40391h(InterfaceC6693a.f26240H2, new C4042c());
        m40391h(InterfaceC6693a.f26252J2, new C4042c());
        m40391h(InterfaceC6693a.f26264L2, new C4042c());
        m40391h(InterfaceC6693a.f26356a4, new C3251c());
        m40391h(InterfaceC6693a.f26363b4, new C3251c());
        m40391h(InterfaceC6693a.f26370c4, new C3251c());
        m40391h(InterfaceC6693a.f26384e4, new C6206c());
        m40391h(InterfaceC6693a.f26391f4, new C6206c());
        m40391h(InterfaceC6693a.f26398g4, new C6206c());
        m40391h(InterfaceC6693a.f26241H3, new C6627c());
        m40391h(InterfaceC6693a.f26247I3, new C6627c());
        m40391h(InterfaceC6693a.f26253J3, new C6627c());
        m40391h(InterfaceC6693a.f26506x3, new C7808c());
        m40391h(InterfaceC6693a.f26512y3, new C7808c());
        m40391h(InterfaceC6693a.f26518z3, new C7808c());
        m40391h(InterfaceC6693a.f26199A3, new C7808c());
        m40391h(InterfaceC6693a.f26412i4, new C6779c());
        m40391h(InterfaceC6693a.f26419j4, new C6779c());
        m40391h(InterfaceC6693a.f26426k4, new C6779c());
        m40391h(InterfaceC6693a.f26433l4, new C6779c());
        m40391h(InterfaceC6693a.f26495v4, new C8242c());
        m40391h(InterfaceC6693a.f26501w4, new C8242c());
        m40391h(InterfaceC6693a.f26507x4, new C8242c());
        m40391h(InterfaceC6693a.f26513y4, new C8242c());
        m40391h(InterfaceC6693a.f26519z4, new C8242c());
        m40391h(InterfaceC6693a.f26200A4, new C8242c());
        m40391h(InterfaceC6693a.f26206B4, new C8242c());
        m40391h(InterfaceC6693a.f26212C4, new C8242c());
        m40391h(InterfaceC6693a.f26218D4, new C8242c());
        m40391h(InterfaceC6693a.f26224E4, new C8242c());
        m40391h(InterfaceC6693a.f26230F4, new C8242c());
        m40391h(InterfaceC6693a.f26236G4, new C8242c());
        m40391h(InterfaceC6693a.f26266L4, new C8242c());
        m40391h(InterfaceC6693a.f26272M4, new C8242c());
        m40391h(InterfaceC6693a.f26278N4, new C8242c());
        m40391h(InterfaceC6693a.f26284O4, new C8242c());
        m40391h(InterfaceC6693a.f26290P4, new C8242c());
        m40391h(InterfaceC6693a.f26296Q4, new C8242c());
        m40391h(InterfaceC6693a.f26302R4, new C8242c());
        m40391h(InterfaceC6693a.f26308S4, new C8242c());
        m40391h(InterfaceC6693a.f26314T4, new C8242c());
        m40391h(InterfaceC6693a.f26320U4, new C8242c());
        m40391h(InterfaceC6693a.f26326V4, new C8242c());
        m40391h(InterfaceC6693a.f26332W4, new C8242c());
        m40391h(InterfaceC6693a.f26338X4, new C8242c());
        m40391h(InterfaceC6693a.f26344Y4, new C8242c());
        m40391h(InterfaceC6693a.f26350Z4, new C8242c());
        m40391h(InterfaceC6693a.f26357a5, new C8242c());
        m40391h(InterfaceC6693a.f26364b5, new C8242c());
        m40391h(InterfaceC6693a.f26371c5, new C8242c());
        m40391h(InterfaceC6693a.f26378d5, new C8242c());
        m40391h(InterfaceC6693a.f26385e5, new C8242c());
        m40391h(InterfaceC6693a.f26392f5, new C8242c());
        m40391h(InterfaceC6693a.f26399g5, new C8242c());
        m40391h(InterfaceC6693a.f26406h5, new C8242c());
        m40391h(InterfaceC6693a.f26413i5, new C8242c());
        m40391h(InterfaceC6693a.f26420j5, new C8242c());
        m40391h(InterfaceC6693a.f26427k5, new C8242c());
        m40391h(InterfaceC6693a.f26434l5, new C8242c());
        m40391h(InterfaceC6693a.f26441m5, new C8242c());
    }

    /* JADX INFO: renamed from: m */
    private void m40388m(String str, String str2) {
        Class clsM39853a = AbstractC9314a.m39853a(C9510a.class, str + str2 + "$Mappings");
        if (clsM39853a == null) {
            return;
        }
        try {
            AbstractC3267b.m12643a(clsM39853a.newInstance());
            throw null;
        } catch (Exception e10) {
            throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e10);
        }
    }

    /* JADX INFO: renamed from: n */
    private static InterfaceC8225c m40389n(String str, int i10) {
        return new c(str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m40390o() {
        String str;
        String str2;
        m40385j("org.bouncycastle.jcajce.provider.digest.", f35508r);
        m40385j("org.bouncycastle.jcajce.provider.symmetric.", f35503i);
        m40385j("org.bouncycastle.jcajce.provider.symmetric.", f35504n);
        m40386k("org.bouncycastle.jcajce.provider.symmetric.", f35505o);
        m40385j("org.bouncycastle.jcajce.provider.asymmetric.", f35506p);
        m40385j("org.bouncycastle.jcajce.provider.asymmetric.", f35507q);
        m40385j("org.bouncycastle.jcajce.provider.keystore.", f35509s);
        m40385j("org.bouncycastle.jcajce.provider.drbg.", f35510t);
        m40387l();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = f35502f;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str2);
        put("CertPathValidator.PKIX", str);
        put("CertPathBuilder.PKIX", str2);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    @Override // java.security.Provider
    public final Provider.Service getService(String str, String str2) {
        Provider.Service service;
        String str3 = str + "." + AbstractC9178i.m39415g(str2);
        Provider.Service service2 = (Provider.Service) this.f35511a.get(str3);
        if (service2 != null) {
            return service2;
        }
        synchronized (this) {
            try {
                service = (Provider.Service) (!this.f35511a.containsKey(str3) ? AccessController.doPrivileged(new b(str, str2, str3)) : this.f35511a.get(str3));
            } catch (Throwable th) {
                throw th;
            }
        }
        return service;
    }

    /* JADX INFO: renamed from: h */
    public void m40391h(C6611t c6611t, InterfaceC9358a interfaceC9358a) {
        Map map = f35501e;
        synchronized (map) {
            map.put(c6611t, interfaceC9358a);
        }
    }
}
