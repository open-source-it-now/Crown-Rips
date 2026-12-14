package p164N7;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: N7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC1736c {
    RSA_SHA256("rsa-v1_5-sha256");


    /* JADX INFO: renamed from: a */
    private final String f5738a;

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ EnumEntries f5737e = AbstractC8800a.m37687a(m6806a());

    /* JADX INFO: renamed from: b */
    public static final a f5734b = new a(null);

    /* JADX INFO: renamed from: N7.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final EnumC1736c m6808a(String str) throws Exception {
            EnumC1736c enumC1736c = EnumC1736c.RSA_SHA256;
            if (Intrinsics.m34617b(str, enumC1736c.m6807b()) || str == null) {
                return enumC1736c;
            }
            throw new Exception("Invalid code signing algorithm name: " + str);
        }

        private a() {
        }
    }

    EnumC1736c(String str) {
        this.f5738a = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m6807b() {
        return this.f5738a;
    }
}
