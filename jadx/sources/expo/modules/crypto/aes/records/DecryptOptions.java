package expo.modules.crypto.aes.records;

import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.kotlin.types.Either;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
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

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000b\u0010\fR4\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000ej\u0004\u0018\u0001`\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m34231d2 = {"Lexpo/modules/crypto/aes/records/DecryptOptions;", "Lk7/e;", "Lh8/l;", "<init>", "()V", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "Lexpo/modules/crypto/aes/enums/DataFormat;", "output", "Lexpo/modules/crypto/aes/enums/DataFormat;", "getOutput", "()Lexpo/modules/crypto/aes/enums/DataFormat;", "getOutput$annotations", "Lexpo/modules/kotlin/types/Either;", "", "", "Lexpo/modules/crypto/aes/BinaryInput;", "additionalData", "Lexpo/modules/kotlin/types/Either;", "getAdditionalData", "()Lexpo/modules/kotlin/types/Either;", "getAdditionalData$annotations", "a", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class DecryptOptions implements InterfaceC7910e, InterfaceC6754l {
    public Either<byte[], String> additionalData;
    public DataFormat output = DataFormat.BYTES;

    /* JADX INFO: renamed from: expo.modules.crypto.aes.records.DecryptOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6218a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6218a f23700a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23701b;

        static {
            C6218a c6218a = new C6218a();
            f23700a = c6218a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            f23701b = new C6753k(DecryptOptions.class, c6750hArr, new C6755m[]{new C6755m("output", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(DataFormat.class, false, null), 0, c6218a, false, true, false), new C6755m("additionalData", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29613i(Either.class, true, CollectionsKt.m34530p(C6763u.m29612h(byte[].class, false, null), C6763u.f26773l), null), 1, c6218a, false, true, false)}, C6751i.f26739c, null);
        }

        private C6218a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.DecryptOptions");
                return ((DecryptOptions) obj).getOutput();
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.DecryptOptions");
            return ((DecryptOptions) obj).getAdditionalData();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.DecryptOptions");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type expo.modules.crypto.aes.enums.DataFormat");
                ((DecryptOptions) obj).output = (DataFormat) obj2;
                return;
            }
            if (i10 != 1) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.DecryptOptions");
            ((DecryptOptions) obj).additionalData = (Either) obj2;
        }
    }

    public final Either<byte[], String> getAdditionalData() {
        return this.additionalData;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6218a.f23701b;
    }

    public final DataFormat getOutput() {
        return this.output;
    }

    @InterfaceC7906a
    public static /* synthetic */ void getAdditionalData$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getOutput$annotations() {
    }
}
