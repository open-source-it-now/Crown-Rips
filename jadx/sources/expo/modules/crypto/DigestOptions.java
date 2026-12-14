package expo.modules.crypto;

import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6751i;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;
import p524q8.AbstractC8800a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\t\u0010\n\u0012\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, m34231d2 = {"Lexpo/modules/crypto/DigestOptions;", "Lk7/e;", "Lh8/l;", "<init>", "()V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "Lexpo/modules/crypto/DigestOptions$Encoding;", "encoding", "Lexpo/modules/crypto/DigestOptions$Encoding;", "getEncoding", "()Lexpo/modules/crypto/DigestOptions$Encoding;", "setEncoding", "(Lexpo/modules/crypto/DigestOptions$Encoding;)V", "getEncoding$annotations", "Encoding", "a", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class DigestOptions implements InterfaceC7910e, InterfaceC6754l {
    public Encoding encoding = Encoding.HEX;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34231d2 = {"Lexpo/modules/crypto/DigestOptions$Encoding;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "HEX", "BASE64", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
    public enum Encoding implements Enumerable {
        HEX("hex"),
        BASE64("base64");

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC8800a.m37687a(values());
        private final String value;

        Encoding(String str) {
            this.value = str;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.DigestOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6214a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6214a f23676a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23677b;

        static {
            C6214a c6214a = new C6214a();
            f23676a = c6214a;
            f23677b = new C6753k(DigestOptions.class, new C6750h[]{new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())}, new C6755m[]{new C6755m("encoding", EnumC6764v.PUBLIC, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(Encoding.class, false, null), 0, c6214a, true, true, false)}, C6751i.f26739c, null);
        }

        private C6214a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 != 0) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.DigestOptions");
            return ((DigestOptions) obj).getEncoding();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 != 0) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.DigestOptions");
            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type expo.modules.crypto.DigestOptions.Encoding");
            ((DigestOptions) obj).setEncoding((Encoding) obj2);
        }
    }

    public final Encoding getEncoding() {
        return this.encoding;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6214a.f23677b;
    }

    public final void setEncoding(Encoding encoding) {
        Intrinsics.checkNotNullParameter(encoding, "<set-?>");
        this.encoding = encoding;
    }

    @InterfaceC7906a
    public static /* synthetic */ void getEncoding$annotations() {
    }
}
