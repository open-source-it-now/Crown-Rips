package p164N7;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p104I7.C0976n;
import p104I7.C0977o;
import p104I7.InterfaceC0970h;

/* JADX INFO: renamed from: N7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1741h {

    /* JADX INFO: renamed from: d */
    public static final a f5750d = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f5751a;

    /* JADX INFO: renamed from: b */
    private final String f5752b;

    /* JADX INFO: renamed from: c */
    private final EnumC1736c f5753c;

    /* JADX INFO: renamed from: N7.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1741h m6824a(String signatureHeader) throws Exception {
            Intrinsics.checkNotNullParameter(signatureHeader, "signatureHeader");
            Map map = new C0976n(signatureHeader).m3667B().get();
            InterfaceC0970h interfaceC0970h = (InterfaceC0970h) map.get("sig");
            InterfaceC0970h interfaceC0970h2 = (InterfaceC0970h) map.get("keyid");
            InterfaceC0970h interfaceC0970h3 = (InterfaceC0970h) map.get("alg");
            if (!(interfaceC0970h instanceof C0977o)) {
                throw new Exception("Structured field sig not found in expo-signature header");
            }
            String str = ((C0977o) interfaceC0970h).get();
            String str2 = interfaceC0970h2 instanceof C0977o ? ((C0977o) interfaceC0970h2).get() : "root";
            String str3 = interfaceC0970h3 instanceof C0977o ? ((C0977o) interfaceC0970h3).get() : null;
            Intrinsics.m34619d(str);
            Intrinsics.m34619d(str2);
            return new C1741h(str, str2, EnumC1736c.f5734b.m6808a(str3));
        }

        private a() {
        }
    }

    public C1741h(String signature, String keyId, EnumC1736c algorithm) {
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        this.f5751a = signature;
        this.f5752b = keyId;
        this.f5753c = algorithm;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC1736c m6821a() {
        return this.f5753c;
    }

    /* JADX INFO: renamed from: b */
    public final String m6822b() {
        return this.f5752b;
    }

    /* JADX INFO: renamed from: c */
    public final String m6823c() {
        return this.f5751a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1741h)) {
            return false;
        }
        C1741h c1741h = (C1741h) obj;
        return Intrinsics.m34617b(this.f5751a, c1741h.f5751a) && Intrinsics.m34617b(this.f5752b, c1741h.f5752b) && this.f5753c == c1741h.f5753c;
    }

    public int hashCode() {
        return (((this.f5751a.hashCode() * 31) + this.f5752b.hashCode()) * 31) + this.f5753c.hashCode();
    }

    public String toString() {
        return "SignatureHeaderInfo(signature=" + this.f5751a + ", keyId=" + this.f5752b + ", algorithm=" + this.f5753c + ")";
    }
}
