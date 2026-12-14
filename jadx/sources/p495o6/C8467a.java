package p495o6;

import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.StrongBoxUnavailableException;
import android.util.Base64;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: o6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8467a {

    /* JADX INFO: renamed from: a */
    public static final a f32160a = new a(null);

    /* JADX INFO: renamed from: o6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m36626a() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            ArrayList arrayList = new ArrayList();
            Enumeration<String> enumerationAliases = keyStore.aliases();
            while (enumerationAliases.hasMoreElements()) {
                String strNextElement = enumerationAliases.nextElement();
                Intrinsics.m34619d(strNextElement);
                if (StringsKt.m35015K(strNextElement, "sunflower_app_check_attestation_key_", false, 2, null)) {
                    arrayList.add(strNextElement);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                keyStore.deleteEntry((String) it.next());
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final KeyGenParameterSpec m36622b(String str, byte[] bArr, boolean z10) {
        KeyGenParameterSpec.Builder attestationChallenge = new KeyGenParameterSpec.Builder(str, 12).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").setAttestationChallenge(bArr);
        Intrinsics.checkNotNullExpressionValue(attestationChallenge, "setAttestationChallenge(...)");
        if (z10) {
            attestationChallenge.setIsStrongBoxBacked(true);
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = attestationChallenge.build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        return keyGenParameterSpecBuild;
    }

    /* JADX INFO: renamed from: c */
    private final void m36623c(KeyStore keyStore, String str) {
        if (keyStore == null) {
            return;
        }
        try {
            if (keyStore.containsAlias(str)) {
                keyStore.deleteEntry(str);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m36624d(KeyPairGenerator keyPairGenerator, String str, byte[] bArr) throws InvalidAlgorithmParameterException {
        keyPairGenerator.initialize(m36622b(str, bArr, false));
        keyPairGenerator.generateKeyPair();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0105 A[Catch: all -> 0x0056, TryCatch #5 {all -> 0x0056, blocks: (B:4:0x0035, B:5:0x0043, B:19:0x007a, B:21:0x0080, B:23:0x008a, B:24:0x00a4, B:27:0x00c7, B:28:0x00ce, B:36:0x00dd, B:38:0x0105, B:40:0x010f, B:42:0x0117, B:44:0x0121, B:46:0x0129, B:48:0x0133, B:50:0x014f, B:52:0x015e, B:15:0x0065, B:18:0x0071), top: B:57:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x010e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0117 A[Catch: all -> 0x0056, TryCatch #5 {all -> 0x0056, blocks: (B:4:0x0035, B:5:0x0043, B:19:0x007a, B:21:0x0080, B:23:0x008a, B:24:0x00a4, B:27:0x00c7, B:28:0x00ce, B:36:0x00dd, B:38:0x0105, B:40:0x010f, B:42:0x0117, B:44:0x0121, B:46:0x0129, B:48:0x0133, B:50:0x014f, B:52:0x015e, B:15:0x0065, B:18:0x0071), top: B:57:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0120  */
    /* JADX WARN: Code duplicated, block: B:46:0x0129 A[Catch: all -> 0x0056, TryCatch #5 {all -> 0x0056, blocks: (B:4:0x0035, B:5:0x0043, B:19:0x007a, B:21:0x0080, B:23:0x008a, B:24:0x00a4, B:27:0x00c7, B:28:0x00ce, B:36:0x00dd, B:38:0x0105, B:40:0x010f, B:42:0x0117, B:44:0x0121, B:46:0x0129, B:48:0x0133, B:50:0x014f, B:52:0x015e, B:15:0x0065, B:18:0x0071), top: B:57:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0132  */
    /* JADX WARN: Code duplicated, block: B:50:0x014f A[Catch: all -> 0x0056, TryCatch #5 {all -> 0x0056, blocks: (B:4:0x0035, B:5:0x0043, B:19:0x007a, B:21:0x0080, B:23:0x008a, B:24:0x00a4, B:27:0x00c7, B:28:0x00ce, B:36:0x00dd, B:38:0x0105, B:40:0x010f, B:42:0x0117, B:44:0x0121, B:46:0x0129, B:48:0x0133, B:50:0x014f, B:52:0x015e, B:15:0x0065, B:18:0x0071), top: B:57:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX INFO: renamed from: a */
    public Map m36625a(String nonceBase64) throws Throwable {
        KeyStore keyStore;
        boolean z10;
        KeyStore keyStore2;
        Long lValueOf;
        ?? r10;
        String str;
        C8475i c8475iM36637f;
        Integer numValueOf;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Long lValueOf2;
        String str2;
        String str3 = "fallback";
        Intrinsics.checkNotNullParameter(nonceBase64, "nonceBase64");
        String str4 = "sunflower_app_check_attestation_key_" + UUID.randomUUID();
        String str5 = "not-attempted";
        try {
            byte[] bArrDecode = Base64.decode(nonceBase64, 2);
            keyStore2 = KeyStore.getInstance("AndroidKeyStore");
            keyStore2.load(null);
            try {
                try {
                    try {
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        lValueOf = Long.valueOf(jElapsedRealtime);
                        try {
                            str5 = "used";
                            Intrinsics.m34619d(bArrDecode);
                            keyPairGenerator.initialize(m36622b(str4, bArrDecode, true));
                            keyPairGenerator.generateKeyPair();
                            str2 = "used";
                        } catch (StrongBoxUnavailableException e10) {
                            Intrinsics.m34619d(keyPairGenerator);
                            Intrinsics.m34619d(bArrDecode);
                            m36624d(keyPairGenerator, str4, bArrDecode);
                            str2 = str3;
                        } catch (InvalidAlgorithmParameterException e11) {
                            Intrinsics.m34619d(keyPairGenerator);
                            Intrinsics.m34619d(bArrDecode);
                            m36624d(keyPairGenerator, str4, bArrDecode);
                            str2 = str3;
                        } catch (Exception e12) {
                            e = e12;
                            str = str5;
                            r10 = 0;
                            c8475iM36637f = AbstractC8473g.m36637f(e);
                            Pair pairM35247a = AbstractC8213r.m35247a("exception", AbstractC8473g.m36636e(e));
                            Pair pairM35247a2 = AbstractC8213r.m35247a("cause", AbstractC8473g.m36636e((Throwable) CollectionsKt.firstOrNull(AbstractC8473g.m36635d(e))));
                            if (c8475iM36637f != null) {
                                numValueOf = Integer.valueOf(c8475iM36637f.m36642a());
                            } else {
                                numValueOf = null;
                            }
                            Pair pairM35247a3 = AbstractC8213r.m35247a("keystoreErrorCode", numValueOf);
                            if (c8475iM36637f != null) {
                                boolValueOf = Boolean.valueOf(c8475iM36637f.m36644c());
                            } else {
                                boolValueOf = null;
                            }
                            Pair pairM35247a4 = AbstractC8213r.m35247a("transient", boolValueOf);
                            if (c8475iM36637f != null) {
                                boolValueOf2 = Boolean.valueOf(c8475iM36637f.m36643b());
                            } else {
                                boolValueOf2 = null;
                            }
                            Pair pairM35247a5 = AbstractC8213r.m35247a("failure", AbstractC7944L.m34336l(pairM35247a, pairM35247a2, pairM35247a3, pairM35247a4, AbstractC8213r.m35247a("systemError", boolValueOf2), AbstractC8213r.m35247a("strongBoxFailure", AbstractC8473g.m36636e(r10))));
                            if (lValueOf != null) {
                                lValueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - lValueOf.longValue());
                            } else {
                                lValueOf2 = null;
                            }
                            Map mapL = AbstractC7944L.m34336l(pairM35247a5, AbstractC8213r.m35247a("keygenMs", lValueOf2), AbstractC8213r.m35247a("strongBox", str));
                            m36623c(keyStore2, str4);
                            return mapL;
                        }
                        Certificate[] certificateChain = keyStore2.getCertificateChain(str4);
                        if (certificateChain == null) {
                            throw new IllegalStateException("AndroidKeyStore returned no cert chain");
                        }
                        ArrayList arrayList = new ArrayList(certificateChain.length);
                        for (Certificate certificate : certificateChain) {
                            Intrinsics.m34620e(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                            arrayList.add(Base64.encodeToString(((X509Certificate) certificate).getEncoded(), 2));
                        }
                        Map mapL2 = AbstractC7944L.m34336l(AbstractC8213r.m35247a("certChain", arrayList), AbstractC8213r.m35247a("keygenMs", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)), AbstractC8213r.m35247a("strongBox", str2));
                        m36623c(keyStore2, str4);
                        return mapL2;
                    } catch (Exception e13) {
                        e = e13;
                        str = str3;
                        r10 = str5;
                    }
                } catch (Exception e14) {
                    e = e14;
                    z10 = false;
                    lValueOf = null;
                    str = str5;
                    r10 = z10;
                    c8475iM36637f = AbstractC8473g.m36637f(e);
                    Pair pairM35247a6 = AbstractC8213r.m35247a("exception", AbstractC8473g.m36636e(e));
                    Pair pairM35247a7 = AbstractC8213r.m35247a("cause", AbstractC8473g.m36636e((Throwable) CollectionsKt.firstOrNull(AbstractC8473g.m36635d(e))));
                    if (c8475iM36637f != null) {
                        numValueOf = Integer.valueOf(c8475iM36637f.m36642a());
                    } else {
                        numValueOf = null;
                    }
                    Pair pairM35247a8 = AbstractC8213r.m35247a("keystoreErrorCode", numValueOf);
                    if (c8475iM36637f != null) {
                        boolValueOf = Boolean.valueOf(c8475iM36637f.m36644c());
                    } else {
                        boolValueOf = null;
                    }
                    Pair pairM35247a9 = AbstractC8213r.m35247a("transient", boolValueOf);
                    if (c8475iM36637f != null) {
                        boolValueOf2 = Boolean.valueOf(c8475iM36637f.m36643b());
                    } else {
                        boolValueOf2 = null;
                    }
                    Pair pairM35247a10 = AbstractC8213r.m35247a("failure", AbstractC7944L.m34336l(pairM35247a6, pairM35247a7, pairM35247a8, pairM35247a9, AbstractC8213r.m35247a("systemError", boolValueOf2), AbstractC8213r.m35247a("strongBoxFailure", AbstractC8473g.m36636e(r10))));
                    if (lValueOf != null) {
                        lValueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - lValueOf.longValue());
                    } else {
                        lValueOf2 = null;
                    }
                    Map mapL3 = AbstractC7944L.m34336l(pairM35247a10, AbstractC8213r.m35247a("keygenMs", lValueOf2), AbstractC8213r.m35247a("strongBox", str));
                    m36623c(keyStore2, str4);
                    return mapL3;
                }
            } catch (Throwable th) {
                th = th;
                keyStore = keyStore2;
                m36623c(keyStore, str4);
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            z10 = false;
            keyStore2 = null;
        } catch (Throwable th2) {
            th = th2;
            keyStore = null;
        }
    }
}
