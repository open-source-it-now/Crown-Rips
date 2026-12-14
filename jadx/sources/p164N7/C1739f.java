package p164N7;

import android.util.Base64;
import android.util.Log;
import java.security.Signature;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p104I7.C0963a;
import p104I7.C0966d;
import p104I7.C0977o;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: N7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1739f {

    /* JADX INFO: renamed from: g */
    public static final a f5741g = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f5742a;

    /* JADX INFO: renamed from: b */
    private final Map f5743b;

    /* JADX INFO: renamed from: c */
    private final boolean f5744c;

    /* JADX INFO: renamed from: d */
    private final boolean f5745d;

    /* JADX INFO: renamed from: e */
    private final Lazy f5746e;

    /* JADX INFO: renamed from: f */
    private final Lazy f5747f;

    /* JADX INFO: renamed from: N7.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m6818a(String certificateChainInManifestResponse) {
            Intrinsics.checkNotNullParameter(certificateChainInManifestResponse, "certificateChainInManifestResponse");
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (true) {
                String str = certificateChainInManifestResponse;
                int iD0 = StringsKt.m34890d0(str, "-----BEGIN CERTIFICATE-----", i10, false, 4, null);
                int iD1 = StringsKt.m34890d0(str, "-----END CERTIFICATE-----", i10, false, 4, null);
                if (iD0 == -1 || iD1 == -1) {
                    break;
                }
                i10 = iD1 + 25;
                String strSubstring = str.substring(iD0, i10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
                certificateChainInManifestResponse = str;
            }
            return arrayList;
        }

        private a() {
        }
    }

    public C1739f(String embeddedCertificateString, Map map, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(embeddedCertificateString, "embeddedCertificateString");
        this.f5742a = embeddedCertificateString;
        this.f5743b = map;
        this.f5744c = z10;
        this.f5745d = z11;
        this.f5746e = AbstractC8202g.m35228a(new Function0() { // from class: N7.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1739f.m6811c(this.f5739a);
            }
        });
        this.f5747f = AbstractC8202g.m35228a(new Function0() { // from class: N7.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1739f.m6814g(this.f5740a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final EnumC1736c m6811c(C1739f c1739f) {
        EnumC1736c.a aVar = EnumC1736c.f5734b;
        Map map = c1739f.f5743b;
        return aVar.m6808a(map != null ? (String) map.get("alg") : null);
    }

    /* JADX INFO: renamed from: e */
    private final EnumC1736c m6812e() {
        return (EnumC1736c) this.f5746e.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final String m6813f() {
        return (String) this.f5747f.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final String m6814g(C1739f c1739f) {
        String str;
        Map map = c1739f.f5743b;
        return (map == null || (str = (String) map.get("keyid")) == null) ? "root" : str;
    }

    /* JADX INFO: renamed from: i */
    private final C1742i m6815i(C1741h c1741h, byte[] bArr, String str) throws Exception {
        C1735b c1735b;
        if (this.f5744c) {
            a aVar = f5741g;
            if (str == null) {
                str = "";
            }
            c1735b = new C1735b(CollectionsKt.m34246D0(aVar.m6818a(str), this.f5742a));
        } else {
            if (!Intrinsics.m34617b(c1741h.m6822b(), m6813f())) {
                throw new Exception("Key with keyid=" + c1741h.m6822b() + " from signature not found in client configuration");
            }
            if (c1741h.m6821a() != m6812e()) {
                Log.i("CodeSigning", "Key with alg=" + c1741h.m6821a() + " from signature does not match client configuration algorithm, continuing");
            }
            c1735b = new C1735b(CollectionsKt.m34519e(this.f5742a));
        }
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(c1735b.m6797c().getPublicKey());
        signature.update(bArr);
        return new C1742i(signature.verify(Base64.decode(c1741h.m6823c(), 0)) ? EnumC1743j.VALID : EnumC1743j.INVALID, C1735b.f5731c.m6805e(c1735b.m6797c()));
    }

    /* JADX INFO: renamed from: d */
    public final String m6816d() {
        String strM3610e = C0966d.m3608f(AbstractC7944L.m34336l(AbstractC8213r.m35247a("sig", C0963a.m3595e(true)), AbstractC8213r.m35247a("keyid", C0977o.m3669f(m6813f())), AbstractC8213r.m35247a("alg", C0977o.m3669f(m6812e().m6807b())))).m3610e();
        Intrinsics.checkNotNullExpressionValue(strM3610e, "serialize(...)");
        return strM3610e;
    }

    /* JADX INFO: renamed from: h */
    public final C1742i m6817h(String str, byte[] bodyBytes, String str2) throws Exception {
        Intrinsics.checkNotNullParameter(bodyBytes, "bodyBytes");
        if (str != null) {
            return m6815i(C1741h.f5750d.m6824a(str), bodyBytes, str2);
        }
        if (this.f5745d) {
            return new C1742i(EnumC1743j.SKIPPED, null);
        }
        throw new Exception("No expo-signature header specified");
    }
}
