package expo.modules.crypto.aes.records;

import android.util.Base64;
import expo.modules.kotlin.types.Either;
import expo.modules.kotlin.types.EitherOfThree;
import java.security.SecureRandom;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p409h8.C6750h;
import p409h8.C6752j;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p409h8.InterfaceC6758p;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p523q7.InterfaceC8757O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR4\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u0019\u0010\u001aR4\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u001cj\u0004\u0018\u0001`\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0004\u001a\u0004\b \u0010!¨\u0006$"}, m34231d2 = {"Lexpo/modules/crypto/aes/records/EncryptOptions;", "Lk7/e;", "Lh8/l;", "<init>", "()V", "Ljava/security/SecureRandom;", "random", "Ljavax/crypto/spec/GCMParameterSpec;", "gcmParameterSpec$expo_crypto_release", "(Ljava/security/SecureRandom;)Ljavax/crypto/spec/GCMParameterSpec;", "gcmParameterSpec", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "Lexpo/modules/kotlin/types/EitherOfThree;", "", "", "", "nonce", "Lexpo/modules/kotlin/types/EitherOfThree;", "getNonce", "()Lexpo/modules/kotlin/types/EitherOfThree;", "getNonce$annotations", "tagLength", "Ljava/lang/Integer;", "getTagLength", "()Ljava/lang/Integer;", "getTagLength$annotations", "Lexpo/modules/kotlin/types/Either;", "Lexpo/modules/crypto/aes/BinaryInput;", "additionalData", "Lexpo/modules/kotlin/types/Either;", "getAdditionalData", "()Lexpo/modules/kotlin/types/Either;", "getAdditionalData$annotations", "a", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class EncryptOptions implements InterfaceC7910e, InterfaceC6754l {
    public Either<byte[], String> additionalData;
    public EitherOfThree<String, byte[], Integer> nonce;
    public Integer tagLength;

    /* JADX INFO: renamed from: expo.modules.crypto.aes.records.EncryptOptions$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6219a implements InterfaceC6756n {

        /* JADX INFO: renamed from: a */
        public static final C6219a f23702a;

        /* JADX INFO: renamed from: b */
        public static final C6753k f23703b;

        static {
            C6219a c6219a = new C6219a();
            f23702a = c6219a;
            C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
            EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
            C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
            InterfaceC6758p.a aVar = C6763u.f26773l;
            f23703b = new C6753k(EncryptOptions.class, c6750hArr, new C6755m[]{new C6755m("nonce", enumC6764v, c6750hArr2, C6763u.m29613i(EitherOfThree.class, true, CollectionsKt.m34530p(aVar, C6763u.m29612h(byte[].class, false, null), C6763u.f26763b), null), 0, c6219a, false, true, false), new C6755m("tagLength", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.f26764c, 1, c6219a, false, true, false), new C6755m("additionalData", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29613i(Either.class, true, CollectionsKt.m34530p(C6763u.m29612h(byte[].class, false, null), aVar), null), 2, c6219a, false, true, false)}, new C6752j[]{new C6752j("gcmParameterSpec", EnumC6764v.INTERNAL)}, null);
        }

        private C6219a() {
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: a */
        public Object mo26627a(Object obj, int i10) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.EncryptOptions");
                return ((EncryptOptions) obj).getNonce();
            }
            if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.EncryptOptions");
                return ((EncryptOptions) obj).getTagLength();
            }
            if (i10 != 2) {
                throw new IndexOutOfBoundsException(String.valueOf(i10));
            }
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.EncryptOptions");
            return ((EncryptOptions) obj).getAdditionalData();
        }

        @Override // p409h8.InterfaceC6756n
        /* JADX INFO: renamed from: b */
        public void mo26628b(Object obj, int i10, Object obj2) {
            if (i10 == 0) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.EncryptOptions");
                ((EncryptOptions) obj).nonce = (EitherOfThree) obj2;
            } else if (i10 == 1) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.EncryptOptions");
                ((EncryptOptions) obj).tagLength = (Integer) obj2;
            } else {
                if (i10 != 2) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.crypto.aes.records.EncryptOptions");
                ((EncryptOptions) obj).additionalData = (Either) obj2;
            }
        }
    }

    public final GCMParameterSpec gcmParameterSpec$expo_crypto_release(SecureRandom random) {
        byte[] bArrDecode;
        Intrinsics.checkNotNullParameter(random, "random");
        EitherOfThree<String, byte[], Integer> eitherOfThree = this.nonce;
        if (eitherOfThree == null && this.tagLength == null) {
            return null;
        }
        if (eitherOfThree == null) {
            bArrDecode = new byte[12];
            random.nextBytes(bArrDecode);
        } else {
            Class cls = Integer.TYPE;
            if (eitherOfThree.m26959h(C8010F.m34599b(cls))) {
                bArrDecode = new byte[((Number) this.nonce.m26958g(C8010F.m34599b(cls))).intValue()];
                random.nextBytes(bArrDecode);
            } else {
                bArrDecode = this.nonce.m26956e(C8010F.m34599b(String.class)) ? Base64.decode((String) this.nonce.m26953b(C8010F.m34599b(String.class)), 2) : (byte[]) this.nonce.m26954c(C8010F.m34599b(byte[].class));
            }
        }
        Integer num = this.tagLength;
        return new GCMParameterSpec((num != null ? num.intValue() : 16) * 8, bArrDecode);
    }

    public final Either<byte[], String> getAdditionalData() {
        return this.additionalData;
    }

    @Override // p409h8.InterfaceC6754l
    public C6753k getIntrospectionData() {
        return C6219a.f23703b;
    }

    public final EitherOfThree<String, byte[], Integer> getNonce() {
        return this.nonce;
    }

    public final Integer getTagLength() {
        return this.tagLength;
    }

    @InterfaceC7906a
    public static /* synthetic */ void getAdditionalData$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getNonce$annotations() {
    }

    @InterfaceC7906a
    public static /* synthetic */ void getTagLength$annotations() {
    }
}
