package p164N7;

import java.io.ByteArrayInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p387fa.AbstractC6621y;
import p387fa.C6600n0;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: N7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1735b {

    /* JADX INFO: renamed from: c */
    public static final a f5731c = new a(null);

    /* JADX INFO: renamed from: a */
    private final List f5732a;

    /* JADX INFO: renamed from: b */
    private final Lazy f5733b;

    /* JADX INFO: renamed from: N7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final X509Certificate m6801d(String str) throws CertificateException {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(new ByteArrayInputStream(bytes));
            Intrinsics.m34620e(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            X509Certificate x509Certificate = (X509Certificate) certificateGenerateCertificate;
            x509Certificate.checkValidity();
            return x509Certificate;
        }

        /* JADX INFO: renamed from: f */
        private final boolean m6802f(X509Certificate x509Certificate) {
            if (x509Certificate.getBasicConstraints() > -1 && x509Certificate.getKeyUsage() != null) {
                boolean[] keyUsage = x509Certificate.getKeyUsage();
                Intrinsics.checkNotNullExpressionValue(keyUsage, "getKeyUsage(...)");
                if (!(keyUsage.length == 0) && x509Certificate.getKeyUsage()[5]) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public final boolean m6803g(X509Certificate x509Certificate) {
            if (x509Certificate.getKeyUsage() != null) {
                boolean[] keyUsage = x509Certificate.getKeyUsage();
                Intrinsics.checkNotNullExpressionValue(keyUsage, "getKeyUsage(...)");
                if (!(keyUsage.length == 0) && x509Certificate.getKeyUsage()[0] && x509Certificate.getExtendedKeyUsage() != null && x509Certificate.getExtendedKeyUsage().contains("1.3.6.1.5.5.7.3.3")) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final void m6804h(List list) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
            int size = list.size() - 1;
            int i10 = 0;
            while (i10 < size) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i10);
                i10++;
                X509Certificate x509Certificate2 = (X509Certificate) list.get(i10);
                if (!x509Certificate.getIssuerX500Principal().equals(x509Certificate2.getSubjectX500Principal())) {
                    throw new CertificateException("Certificates do not chain");
                }
                x509Certificate.verify(x509Certificate2.getPublicKey());
            }
            if (!((X509Certificate) CollectionsKt.m34299u0(list)).getIssuerX500Principal().equals(((X509Certificate) CollectionsKt.m34299u0(list)).getSubjectX500Principal())) {
                throw new CertificateException("Root certificate not self-signed");
            }
            ((X509Certificate) CollectionsKt.m34299u0(list)).verify(((X509Certificate) CollectionsKt.m34299u0(list)).getPublicKey());
            if (list.size() > 1) {
                X509Certificate x509Certificate3 = (X509Certificate) CollectionsKt.m34299u0(list);
                if (!m6802f(x509Certificate3)) {
                    throw new CertificateException("Root certificate subject must be a Certificate Authority");
                }
                C1740g c1740gM6805e = m6805e(x509Certificate3);
                int basicConstraints = x509Certificate3.getBasicConstraints();
                int size2 = list.size() - 2;
                while (size2 > 0) {
                    X509Certificate x509Certificate4 = (X509Certificate) list.get(size2);
                    if (!m6802f(x509Certificate4)) {
                        throw new CertificateException("Non-leaf certificate subject must be a Certificate Authority");
                    }
                    C1740g c1740gM6805e2 = m6805e(x509Certificate4);
                    if (c1740gM6805e != null && !Intrinsics.m34617b(c1740gM6805e, c1740gM6805e2)) {
                        throw new CertificateException("Expo project information must be a subset or equal of that of parent certificates");
                    }
                    if (basicConstraints <= 0) {
                        throw new CertificateException("pathLenConstraint violated by intermediate certificate");
                    }
                    basicConstraints = Math.min(x509Certificate4.getBasicConstraints(), basicConstraints - 1);
                    size2--;
                    c1740gM6805e = c1740gM6805e2;
                }
                if (c1740gM6805e != null && !Intrinsics.m34617b(c1740gM6805e, m6805e((X509Certificate) CollectionsKt.m34288j0(list)))) {
                    throw new CertificateException("Expo project information must be a subset of or equal to that of parent certificates");
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final C1740g m6805e(X509Certificate x509Certificate) throws CertificateException {
            AbstractC6621y abstractC6621yM29010s;
            String strS;
            Intrinsics.checkNotNullParameter(x509Certificate, "<this>");
            byte[] extensionValue = x509Certificate.getExtensionValue("1.2.840.113556.1.8000.2554.43437.254.128.102.157.7894389.20439.2.1");
            if (extensionValue != null && (abstractC6621yM29010s = AbstractC6621y.m29010s(extensionValue)) != null) {
                if (abstractC6621yM29010s instanceof C6600n0) {
                    byte[] bArrM28992z = ((C6600n0) abstractC6621yM29010s).m28992z();
                    Intrinsics.checkNotNullExpressionValue(bArrM28992z, "getOctets(...)");
                    strS = StringsKt.m35018s(bArrM28992z);
                } else {
                    strS = null;
                }
                if (strS != null) {
                    List listI0 = StringsKt.m34851I0(strS, new char[]{','}, false, 0, 6, null);
                    ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listI0, 10));
                    Iterator it = listI0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(StringsKt.m34891d1((String) it.next()).toString());
                    }
                    if (arrayList.size() == 2) {
                        return new C1740g((String) arrayList.get(0), (String) arrayList.get(1));
                    }
                    throw new CertificateException("Invalid Expo project information extension value");
                }
            }
            return null;
        }

        private a() {
        }
    }

    public C1735b(List certificateStrings) {
        Intrinsics.checkNotNullParameter(certificateStrings, "certificateStrings");
        this.f5732a = certificateStrings;
        this.f5733b = AbstractC8202g.m35228a(new Function0() { // from class: N7.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1735b.m6796b(this.f5730a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final X509Certificate m6796b(C1735b c1735b) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        if (c1735b.f5732a.isEmpty()) {
            throw new CertificateException("No code signing certificates provided");
        }
        List list = c1735b.f5732a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(f5731c.m6801d((String) it.next()));
        }
        a aVar = f5731c;
        aVar.m6804h(arrayList);
        X509Certificate x509Certificate = (X509Certificate) arrayList.get(0);
        if (aVar.m6803g(x509Certificate)) {
            return x509Certificate;
        }
        throw new CertificateException("First certificate in chain is not a code signing certificate. Must have X509v3 Key Usage: Digital Signature and X509v3 Extended Key Usage: Code Signing");
    }

    /* JADX INFO: renamed from: c */
    public final X509Certificate m6797c() {
        return (X509Certificate) this.f5733b.getValue();
    }
}
