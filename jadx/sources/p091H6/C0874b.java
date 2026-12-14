package p091H6;

import android.util.Base64;
import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.crypto.aes.enums.KeyEncoding;
import expo.modules.crypto.aes.enums.KeySize;
import expo.modules.crypto.aes.objects.EncryptionKey;
import expo.modules.crypto.aes.objects.SealedData;
import expo.modules.crypto.aes.records.CiphertextOptions;
import expo.modules.crypto.aes.records.DecryptOptions;
import expo.modules.crypto.aes.records.EncryptOptions;
import expo.modules.crypto.aes.records.SealedDataConfig;
import expo.modules.kotlin.types.Either;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import kotlin.text.AbstractC8112c;
import kotlin.text.C8113d;
import kotlin.text.StringsKt;
import p103I6.AbstractC0961b;
import p103I6.AbstractC0962c;
import p259V6.C2676d;
import p259V6.InterfaceC2691s;
import p307Z6.C3151c;
import p357d7.C6025f;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6186r;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p421i7.C6855m;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p462l8.C8208m;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8749G;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: H6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\u00020\r2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JU\u0010\u0019\u001a\u00020\r2\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00072\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u0005*\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m34231d2 = {"LH6/b;", "Lh7/c;", "<init>", "()V", "Lexpo/modules/kotlin/types/Either;", "", "", "Lexpo/modules/crypto/aes/BinaryInput;", "plaintext", "Lexpo/modules/crypto/aes/objects/EncryptionKey;", "key", "Lexpo/modules/crypto/aes/records/EncryptOptions;", "options", "Lexpo/modules/crypto/aes/objects/SealedData;", "r", "(Lexpo/modules/kotlin/types/Either;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/EncryptOptions;)Lexpo/modules/crypto/aes/objects/SealedData;", "sealedData", "Lexpo/modules/crypto/aes/records/DecryptOptions;", "", "q", "(Lexpo/modules/crypto/aes/objects/SealedData;Lexpo/modules/crypto/aes/objects/EncryptionKey;Lexpo/modules/crypto/aes/records/DecryptOptions;)Ljava/lang/Object;", "iv", "ciphertext", "", "tag", "u", "(Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;Lexpo/modules/kotlin/types/Either;)Lexpo/modules/crypto/aes/objects/SealedData;", "v", "(Lexpo/modules/kotlin/types/Either;)[B", "Lh7/e;", "e", "()Lh7/e;", "Ljava/security/SecureRandom;", "d", "Lkotlin/Lazy;", "s", "()Ljava/security/SecureRandom;", "rng", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C0874b extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy rng = AbstractC8202g.m35228a(new Function0() { // from class: H6.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C0874b.m3330t();
        }
    });

    /* JADX INFO: renamed from: H6.b$A */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class A implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(((SealedData) it[0]).m26667M1());
        }
    }

    /* JADX INFO: renamed from: H6.b$B */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class B implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final B f2804a = new B();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            return C8010F.m34611n(Either.class, companion.m34730d(C8010F.m34609l(byte[].class)), companion.m34730d(C8010F.m34609l(String.class)));
        }
    }

    /* JADX INFO: renamed from: H6.b$C */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C f2805a = new C();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            return C8010F.m34611n(Either.class, companion.m34730d(C8010F.m34609l(byte[].class)), companion.m34730d(C8010F.m34609l(String.class)));
        }
    }

    /* JADX INFO: renamed from: H6.b$D */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class D implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final D f2806a = new D();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            return C8010F.m34603f(Either.class, companion.m34730d(C8010F.m34609l(byte[].class)), companion.m34730d(C8010F.m34609l(Integer.TYPE)));
        }
    }

    /* JADX INFO: renamed from: H6.b$E */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class E implements Function1 {
        public E() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Either either = (Either) objArr[2];
            Either either2 = (Either) obj;
            return C0874b.this.m3331u(either2, (Either) obj2, either);
        }
    }

    /* JADX INFO: renamed from: H6.b$F */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class F implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final F f2808a = new F();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(byte[].class);
        }
    }

    /* JADX INFO: renamed from: H6.b$G */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class G implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final G f2809a = new G();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(SealedDataConfig.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$H */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class H implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            SealedDataConfig sealedDataConfig = (SealedDataConfig) objArr[1];
            byte[] bArr = (byte[]) obj;
            if (sealedDataConfig == null) {
                sealedDataConfig = new SealedDataConfig(0, 0, 3, null);
            }
            return new SealedData(sealedDataConfig, bArr);
        }
    }

    /* JADX INFO: renamed from: H6.b$I */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class I implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m3341a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            ((EncryptionKey) promise).m26656f1();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m3341a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: H6.b$J */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class J implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final J f2810a = new J();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(EncryptionKey.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$K */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class K implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((EncryptionKey) objArr[0]).m26656f1();
        }
    }

    /* JADX INFO: renamed from: H6.b$L */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class L implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final L f2811a = new L();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(EncryptionKey.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$M */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class M implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final M f2812a = new M();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(KeyEncoding.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$N */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class N implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            return AbstractC0961b.m3589d(((EncryptionKey) obj).m26656f1(), (KeyEncoding) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: H6.b$O */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class O implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) throws C6025f {
            Intrinsics.checkNotNullParameter(it, "it");
            throw new C6025f("EncryptionKey constructor cannot be used directly", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: H6.b$P */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class P implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((EncryptionKey) it[0]).getKeySize();
        }
    }

    /* JADX INFO: renamed from: H6.b$Q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Q implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m3349a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            new EncryptionKey((KeySize) promise);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m3349a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: H6.b$R */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class R implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final R f2813a = new R();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(KeySize.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$S */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class S implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            KeySize keySize = (KeySize) objArr[0];
            if (keySize == null) {
                keySize = KeySize.AES256;
            }
            return new EncryptionKey(keySize);
        }
    }

    /* JADX INFO: renamed from: H6.b$T */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class T implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final T f2814a = new T();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            return C8010F.m34611n(Either.class, companion.m34730d(C8010F.m34609l(byte[].class)), companion.m34730d(C8010F.m34609l(String.class)));
        }
    }

    /* JADX INFO: renamed from: H6.b$U */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class U implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final U f2815a = new U();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(KeyEncoding.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$V */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class V implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C0879g {
            byte[] bArrDecode;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            KeyEncoding keyEncoding = (KeyEncoding) objArr[1];
            Either either = (Either) obj;
            if (either.m26956e(C8010F.m34599b(byte[].class))) {
                bArrDecode = (byte[]) either.m26953b(C8010F.m34599b(byte[].class));
            } else {
                String str = (String) either.m26954c(C8010F.m34599b(String.class));
                int i10 = keyEncoding == null ? -1 : C9651a.f2816a[keyEncoding.ordinal()];
                if (i10 == -1) {
                    throw new C0879g();
                }
                if (i10 == 1) {
                    bArrDecode = Base64.decode(str, 2);
                } else {
                    if (i10 != 2) {
                        throw new C8206k();
                    }
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    bArrDecode = AbstractC8112c.m34933i(StringsKt.m34867R0(lowerCase, "0x", null, 2, null), C8113d.f30892d.m34966a());
                }
            }
            Intrinsics.m34619d(bArrDecode);
            return new EncryptionKey(bArrDecode);
        }
    }

    /* JADX INFO: renamed from: H6.b$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C9651a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2816a;

        static {
            int[] iArr = new int[KeyEncoding.values().length];
            try {
                iArr[KeyEncoding.BASE64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KeyEncoding.HEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2816a = iArr;
        }
    }

    /* JADX INFO: renamed from: H6.b$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9652b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9652b f2817a = new C9652b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            return C8010F.m34611n(Either.class, companion.m34730d(C8010F.m34609l(byte[].class)), companion.m34730d(C8010F.m34609l(String.class)));
        }
    }

    /* JADX INFO: renamed from: H6.b$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9653c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9653c f2818a = new C9653c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(EncryptionKey.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9654d implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9654d f2819a = new C9654d();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(EncryptOptions.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9655e implements Function1 {
        public C9655e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            EncryptOptions encryptOptions = (EncryptOptions) objArr[2];
            Either either = (Either) obj;
            return C0874b.this.m3328r(either, (EncryptionKey) obj2, encryptOptions);
        }
    }

    /* JADX INFO: renamed from: H6.b$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9656f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9656f f2821a = new C9656f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SealedData.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9657g implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9657g f2822a = new C9657g();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(EncryptionKey.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9658h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9658h f2823a = new C9658h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(DecryptOptions.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9659i implements Function1 {
        public C9659i() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            DecryptOptions decryptOptions = (DecryptOptions) objArr[2];
            SealedData sealedData = (SealedData) obj;
            return C0874b.this.m3327q(sealedData, (EncryptionKey) obj2, decryptOptions);
        }
    }

    /* JADX INFO: renamed from: H6.b$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9660j implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9660j f2825a = new C9660j();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(EncryptionKey.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9661k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9661k f2826a = new C9661k();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SealedData.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9662l implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9662l f2827a = new C9662l();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SealedData.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9663m implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9663m f2828a = new C9663m();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(CiphertextOptions.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9664n implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            CiphertextOptions ciphertextOptions = (CiphertextOptions) objArr[1];
            SealedData sealedData = (SealedData) obj;
            if (ciphertextOptions == null) {
                ciphertextOptions = new CiphertextOptions(false, null, 3, null);
            }
            boolean includeTag = ciphertextOptions.getIncludeTag();
            return AbstractC0961b.m3590e(sealedData.m26669f1(includeTag), ciphertextOptions.getOutputFormat());
        }
    }

    /* JADX INFO: renamed from: H6.b$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9665o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9665o f2829a = new C9665o();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SealedData.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9666p implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9666p f2830a = new C9666p();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(DataFormat.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9667q implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            return AbstractC0961b.m3590e(((SealedData) obj).m26664I1(), (DataFormat) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: H6.b$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9668r implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9668r f2831a = new C9668r();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SealedData.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9669s implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9669s f2832a = new C9669s();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(DataFormat.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9670t implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            return AbstractC0961b.m3590e(((SealedData) obj).m26666L1(), (DataFormat) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: H6.b$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9671u implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9671u f2833a = new C9671u();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SealedData.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9672v implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9672v f2834a = new C9672v();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(DataFormat.class);
        }
    }

    /* JADX INFO: renamed from: H6.b$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class w implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            return AbstractC0961b.m3590e(((SealedData) obj).m26671m1(), (DataFormat) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: H6.b$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class x implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) throws C6025f {
            Intrinsics.checkNotNullParameter(it, "it");
            throw new C6025f("SealedData constructor cannot be used directly", null, 2, null);
        }
    }

    /* JADX INFO: renamed from: H6.b$y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class y implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(((SealedData) it[0]).m26672v1());
        }
    }

    /* JADX INFO: renamed from: H6.b$z */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class z implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Integer.valueOf(((SealedData) it[0]).m26665J1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final Object m3327q(SealedData sealedData, EncryptionKey key, DecryptOptions options) throws C0875c {
        Either<byte[], String> additionalData;
        SecretKey cryptoKey = key.getCryptoKey();
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, cryptoKey, new GCMParameterSpec(sealedData.m26667M1() * 8, sealedData.m26664I1()));
            if (options != null && (additionalData = options.getAdditionalData()) != null) {
                cipher.updateAAD(m3332v(additionalData));
            }
            Intrinsics.m34619d(cipher);
            byte[] bArrArray = AbstractC0962c.m3593a(cipher, sealedData).array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            return AbstractC0961b.m3590e(bArrArray, options != null ? options.getOutput() : null);
        } catch (Throwable th) {
            throw new C0875c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final SealedData m3328r(Either plaintext, EncryptionKey key, EncryptOptions options) throws C0876d {
        Either<byte[], String> additionalData;
        SecretKey cryptoKey = key.getCryptoKey();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(m3332v(plaintext));
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, cryptoKey, options != null ? options.gcmParameterSpec$expo_crypto_release(m3329s()) : null);
            if (options != null && (additionalData = options.getAdditionalData()) != null) {
                cipher.updateAAD(m3332v(additionalData));
            }
            Intrinsics.m34619d(cipher);
            Intrinsics.m34619d(byteBufferWrap);
            return AbstractC0962c.m3594b(cipher, byteBufferWrap);
        } catch (Throwable th) {
            throw new C0876d(th);
        }
    }

    /* JADX INFO: renamed from: s */
    private final SecureRandom m3329s() {
        return (SecureRandom) this.rng.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final SecureRandom m3330t() {
        return new SecureRandom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final SealedData m3331u(Either iv, Either ciphertext, Either tag) {
        byte[] bArrM3332v = m3332v(iv);
        byte[] bArrM3332v2 = m3332v(ciphertext);
        if (tag != null) {
            Class cls = Integer.TYPE;
            if (tag.m26957f(C8010F.m34599b(cls))) {
                return new SealedData(bArrM3332v, bArrM3332v2, ((Number) tag.m26954c(C8010F.m34599b(cls))).intValue());
            }
        }
        if (tag == null || !tag.m26956e(C8010F.m34599b(byte[].class))) {
            return new SealedData(bArrM3332v, bArrM3332v2, 16);
        }
        byte[] bArr = (byte[]) tag.m26953b(C8010F.m34599b(byte[].class));
        return new SealedData(bArrM3332v, AbstractC7967j.m34424t(bArrM3332v2, bArr), bArr.length);
    }

    /* JADX INFO: renamed from: v */
    private final byte[] m3332v(Either either) {
        if (either.m26956e(C8010F.m34599b(byte[].class))) {
            return (byte[]) either.m26953b(C8010F.m34599b(byte[].class));
        }
        byte[] bArrDecode = Base64.decode((String) either.m26954c(C8010F.m34599b(String.class)), 2);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        return bArrDecode;
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Class cls;
        Object objM35233b;
        C8770b c8770b;
        Object objM35233b2;
        C8770b c8770b2;
        Object objM35233b3;
        C6187s c6182n;
        Object objM35233b4;
        C8770b c8770b3;
        Object objM35233b5;
        C8770b c8770b4;
        Object objM35233b6;
        C6187s c6182n2;
        Object objM35233b7;
        C8770b c8770b5;
        C3151c c3151c;
        Object objM35233b8;
        C6187s c6182n3;
        Object c6174f;
        String str;
        Class cls2;
        Class cls3;
        Object objM35233b9;
        C8770b c8770b6;
        Class cls4;
        Class cls5;
        Object objM35233b10;
        C6187s c6182n4;
        Object objM35233b11;
        C6187s c6182n5;
        Object c6174f2;
        Object objM35233b12;
        C8770b c8770b7;
        Object objM35233b13;
        C6187s c6182n6;
        Class cls6;
        Object objM35233b14;
        C8770b c8770b8;
        Class cls7;
        Object objM35233b15;
        C8770b c8770b9;
        Object objM35233b16;
        C8770b c8770b10;
        Object objM35233b17;
        Object objM35233b18;
        C8770b c8770b11;
        Class cls8;
        Object objM35233b19;
        Object objM35233b20;
        C8770b c8770b12;
        Class cls9;
        Object objM35233b21;
        C6187s c6182n7;
        Object objM35233b22;
        C8770b c8770b13;
        Object objM35233b23;
        C6187s c6182n8;
        Object objM35233b24;
        C8770b c8770b14;
        Object objM35233b25;
        C6187s c6182n9;
        Object objM35233b26;
        C8770b c8770b15;
        Class cls10;
        Object objM35233b27;
        C6187s c6182n10;
        Class cls11 = Integer.TYPE;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoCryptoAES");
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b16 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Either.class), Boolean.FALSE));
            if (c8770b16 != null) {
                c8770b = c8770b16;
                cls = KeySize.class;
            } else {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    cls = KeySize.class;
                    try {
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29613i(Either.class, false, Arrays.asList(C6763u.m29612h(byte[].class, false, null), C6763u.f26773l), null)), C9652b.f2817a));
                    } catch (Throwable th) {
                        th = th;
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cls = KeySize.class;
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34611n(Either.class, companion.m34730d(C8010F.m34609l(byte[].class)), companion.m34730d(C8010F.m34609l(String.class))));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b c8770b17 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(EncryptionKey.class), Boolean.FALSE));
            if (c8770b17 != null) {
                c8770b2 = c8770b17;
            } else {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(EncryptionKey.class, false, null)), C9653c.f2818a));
                } catch (Throwable th3) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(EncryptionKey.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b c8770b18 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(EncryptOptions.class), Boolean.TRUE));
            if (c8770b18 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(EncryptOptions.class, true, EncryptOptions.C6219a.f23703b)), C9654d.f2819a));
                } catch (Throwable th4) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34602e(EncryptOptions.class));
                }
                c8770b18 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr = {c8770b, c8770b2, c8770b18};
            C9655e c9655e = new C9655e();
            boolean zM34617b = Intrinsics.m34617b(SealedData.class, cls11);
            Class cls12 = Float.TYPE;
            Class cls13 = Double.TYPE;
            Class cls14 = Boolean.TYPE;
            if (zM34617b) {
                c6182n = new C6180l("encryptAsync", c8770bArr, c9655e);
            } else if (Intrinsics.m34617b(SealedData.class, cls14)) {
                c6182n = new C6176h("encryptAsync", c8770bArr, c9655e);
            } else if (Intrinsics.m34617b(SealedData.class, cls13)) {
                c6182n = new C6177i("encryptAsync", c8770bArr, c9655e);
            } else if (Intrinsics.m34617b(SealedData.class, cls12)) {
                c6182n = new C6178j("encryptAsync", c8770bArr, c9655e);
            } else {
                c6182n = Intrinsics.m34617b(SealedData.class, String.class) ? new C6182n("encryptAsync", c8770bArr, c9655e) : new C6187s("encryptAsync", c8770bArr, c9655e);
            }
            c6741d.m29950k().put("encryptAsync", c6182n);
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b19 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SealedData.class), Boolean.FALSE));
            if (c8770b19 != null) {
                c8770b3 = c8770b19;
            } else {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(SealedData.class, false, null)), C9656f.f2821a));
                } catch (Throwable th5) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(SealedData.class));
                }
                c8770b3 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m2);
            }
            C8770b c8770b20 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(EncryptionKey.class), Boolean.FALSE));
            if (c8770b20 != null) {
                c8770b4 = c8770b20;
            } else {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(EncryptionKey.class, false, null)), C9657g.f2822a));
                } catch (Throwable th6) {
                    C8208m.a aVar10 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b5)) {
                    objM35233b5 = null;
                }
                C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                if (c8884dM38013c5 == null) {
                    c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34609l(EncryptionKey.class));
                }
                c8770b4 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m2);
            }
            C8770b c8770b21 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DecryptOptions.class), Boolean.TRUE));
            if (c8770b21 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DecryptOptions.class, true, DecryptOptions.C6218a.f23701b)), C9658h.f2823a));
                } catch (Throwable th7) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34602e(DecryptOptions.class));
                }
                c8770b21 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr2 = {c8770b3, c8770b4, c8770b21};
            C9659i c9659i = new C9659i();
            if (Intrinsics.m34617b(Object.class, cls11)) {
                c6182n2 = new C6180l("decryptAsync", c8770bArr2, c9659i);
            } else if (Intrinsics.m34617b(Object.class, cls14)) {
                c6182n2 = new C6176h("decryptAsync", c8770bArr2, c9659i);
            } else if (Intrinsics.m34617b(Object.class, cls13)) {
                c6182n2 = new C6177i("decryptAsync", c8770bArr2, c9659i);
            } else if (Intrinsics.m34617b(Object.class, cls12)) {
                c6182n2 = new C6178j("decryptAsync", c8770bArr2, c9659i);
            } else {
                c6182n2 = Intrinsics.m34617b(Object.class, String.class) ? new C6182n("decryptAsync", c8770bArr2, c9659i) : new C6187s("decryptAsync", c8770bArr2, c9659i);
            }
            c6741d.m29950k().put("decryptAsync", c6182n2);
            InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(EncryptionKey.class);
            AbstractC6740c abstractC6740cM29567w = c6741d.m29567w();
            if (abstractC6740cM29567w == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a = abstractC6740cM29567w.mo29572a();
            C8770b c8770b22 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(EncryptionKey.class), Boolean.FALSE));
            if (c8770b22 != null) {
                c8770b5 = c8770b22;
            } else {
                try {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(EncryptionKey.class, false, null)), C9660j.f2825a));
                } catch (Throwable th8) {
                    C8208m.a aVar14 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(AbstractC8209n.m35241a(th8));
                }
                if (C8208m.m35237f(objM35233b7)) {
                    objM35233b7 = null;
                }
                C8884d c8884dM38013c7 = (C8884d) objM35233b7;
                if (c8884dM38013c7 == null) {
                    c8884dM38013c7 = AbstractC8887g.m38013c(C8010F.m34609l(EncryptionKey.class));
                }
                c8770b5 = new C8770b(c8884dM38013c7, null);
            }
            C3151c c3151c2 = new C3151c(c2676dMo29572a, "EncryptionKey", interfaceC8064dM34599b, c8770b5, c6741d.m29952m());
            C8770b[] c8770bArr3 = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Object.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Object.class, c8760s2);
                c8760s = c8760s2;
            }
            c3151c2.m12258z(new C6186r("constructor", c8770bArr3, c8760s, new O()));
            Class cls15 = cls;
            if (Intrinsics.m34617b(cls15, InterfaceC2691s.class)) {
                c3151c = c3151c2;
                c6174f = new C6174f("generate", new C8770b[0], new Q());
            } else {
                c3151c = c3151c2;
                InterfaceC8764W interfaceC8764WM29952m3 = c3151c.m29952m();
                C8770b c8770b23 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls15), Boolean.TRUE));
                if (c8770b23 == null) {
                    try {
                        C8208m.a aVar15 = C8208m.f31136b;
                        objM35233b8 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls15, true, null)), R.f2813a));
                    } catch (Throwable th9) {
                        C8208m.a aVar16 = C8208m.f31136b;
                        objM35233b8 = C8208m.m35233b(AbstractC8209n.m35241a(th9));
                    }
                    if (C8208m.m35237f(objM35233b8)) {
                        objM35233b8 = null;
                    }
                    C8884d c8884dM38013c8 = (C8884d) objM35233b8;
                    if (c8884dM38013c8 == null) {
                        c8884dM38013c8 = AbstractC8887g.m38013c(C8010F.m34602e(cls15));
                    }
                    c8770b23 = new C8770b(c8884dM38013c8, interfaceC8764WM29952m3);
                }
                C8770b[] c8770bArr4 = {c8770b23};
                S s10 = new S();
                if (Intrinsics.m34617b(EncryptionKey.class, cls11)) {
                    c6182n3 = new C6180l("generate", c8770bArr4, s10);
                } else if (Intrinsics.m34617b(EncryptionKey.class, cls14)) {
                    c6182n3 = new C6176h("generate", c8770bArr4, s10);
                } else if (Intrinsics.m34617b(EncryptionKey.class, cls13)) {
                    c6182n3 = new C6177i("generate", c8770bArr4, s10);
                } else if (Intrinsics.m34617b(EncryptionKey.class, cls12)) {
                    c6182n3 = new C6178j("generate", c8770bArr4, s10);
                } else {
                    c6182n3 = Intrinsics.m34617b(EncryptionKey.class, String.class) ? new C6182n("generate", c8770bArr4, s10) : new C6187s("generate", c8770bArr4, s10);
                }
                c6174f = c6182n3;
            }
            c3151c.m12256x().put("generate", c6174f);
            InterfaceC8764W interfaceC8764WM29952m4 = c3151c.m29952m();
            C8770b c8770b24 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Either.class), Boolean.FALSE));
            if (c8770b24 != null) {
                str = "constructor";
                cls2 = Either.class;
                cls3 = byte[].class;
                c8770b6 = c8770b24;
            } else {
                try {
                    C8208m.a aVar17 = C8208m.f31136b;
                    cls3 = byte[].class;
                    try {
                        str = "constructor";
                        cls2 = Either.class;
                        try {
                            objM35233b9 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29613i(cls2, false, Arrays.asList(C6763u.m29612h(cls3, false, null), C6763u.f26773l), null)), T.f2814a));
                        } catch (Throwable th10) {
                            th = th10;
                            C8208m.a aVar18 = C8208m.f31136b;
                            objM35233b9 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        str = "constructor";
                        cls2 = Either.class;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    str = "constructor";
                    cls2 = Either.class;
                    cls3 = byte[].class;
                }
                if (C8208m.m35237f(objM35233b9)) {
                    objM35233b9 = null;
                }
                C8884d c8884dM38013c9 = (C8884d) objM35233b9;
                if (c8884dM38013c9 == null) {
                    KTypeProjection.Companion companion2 = KTypeProjection.INSTANCE;
                    c8884dM38013c9 = AbstractC8887g.m38013c(C8010F.m34611n(cls2, companion2.m34730d(C8010F.m34609l(cls3)), companion2.m34730d(C8010F.m34609l(String.class))));
                }
                c8770b6 = new C8770b(c8884dM38013c9, interfaceC8764WM29952m4);
            }
            Class cls16 = cls2;
            C8770b c8770b25 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(KeyEncoding.class), Boolean.TRUE));
            if (c8770b25 != null) {
                cls4 = KeyEncoding.class;
                cls5 = Object.class;
            } else {
                try {
                    C8208m.a aVar19 = C8208m.f31136b;
                    cls4 = KeyEncoding.class;
                    cls5 = Object.class;
                    try {
                        objM35233b10 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls4, true, null)), U.f2815a));
                    } catch (Throwable th13) {
                        th = th13;
                        C8208m.a aVar20 = C8208m.f31136b;
                        objM35233b10 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th14) {
                    th = th14;
                    cls4 = KeyEncoding.class;
                    cls5 = Object.class;
                }
                if (C8208m.m35237f(objM35233b10)) {
                    objM35233b10 = null;
                }
                C8884d c8884dM38013c10 = (C8884d) objM35233b10;
                if (c8884dM38013c10 == null) {
                    c8884dM38013c10 = AbstractC8887g.m38013c(C8010F.m34602e(cls4));
                }
                c8770b25 = new C8770b(c8884dM38013c10, interfaceC8764WM29952m4);
            }
            C8770b[] c8770bArr5 = {c8770b6, c8770b25};
            V v10 = new V();
            if (Intrinsics.m34617b(EncryptionKey.class, cls11)) {
                c6182n4 = new C6180l("import", c8770bArr5, v10);
            } else if (Intrinsics.m34617b(EncryptionKey.class, cls14)) {
                c6182n4 = new C6176h("import", c8770bArr5, v10);
            } else if (Intrinsics.m34617b(EncryptionKey.class, cls13)) {
                c6182n4 = new C6177i("import", c8770bArr5, v10);
            } else if (Intrinsics.m34617b(EncryptionKey.class, cls12)) {
                c6182n4 = new C6178j("import", c8770bArr5, v10);
            } else {
                c6182n4 = Intrinsics.m34617b(EncryptionKey.class, String.class) ? new C6182n("import", c8770bArr5, v10) : new C6187s("import", c8770bArr5, v10);
            }
            c3151c.m12256x().put("import", c6182n4);
            if (Intrinsics.m34617b(EncryptionKey.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("bytes", new C8770b[0], new I());
            } else {
                InterfaceC8764W interfaceC8764WM29952m5 = c3151c.m29952m();
                C8770b c8770b26 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(EncryptionKey.class), Boolean.FALSE));
                if (c8770b26 == null) {
                    try {
                        C8208m.a aVar21 = C8208m.f31136b;
                        objM35233b11 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(EncryptionKey.class, false, null)), J.f2810a));
                    } catch (Throwable th15) {
                        C8208m.a aVar22 = C8208m.f31136b;
                        objM35233b11 = C8208m.m35233b(AbstractC8209n.m35241a(th15));
                    }
                    if (C8208m.m35237f(objM35233b11)) {
                        objM35233b11 = null;
                    }
                    C8884d c8884dM38013c11 = (C8884d) objM35233b11;
                    if (c8884dM38013c11 == null) {
                        c8884dM38013c11 = AbstractC8887g.m38013c(C8010F.m34609l(EncryptionKey.class));
                    }
                    c8770b26 = new C8770b(c8884dM38013c11, interfaceC8764WM29952m5);
                }
                C8770b[] c8770bArr6 = {c8770b26};
                K k10 = new K();
                if (Intrinsics.m34617b(cls3, cls11)) {
                    c6182n5 = new C6180l("bytes", c8770bArr6, k10);
                } else if (Intrinsics.m34617b(cls3, cls14)) {
                    c6182n5 = new C6176h("bytes", c8770bArr6, k10);
                } else if (Intrinsics.m34617b(cls3, cls13)) {
                    c6182n5 = new C6177i("bytes", c8770bArr6, k10);
                } else if (Intrinsics.m34617b(cls3, cls12)) {
                    c6182n5 = new C6178j("bytes", c8770bArr6, k10);
                } else {
                    c6182n5 = Intrinsics.m34617b(cls3, String.class) ? new C6182n("bytes", c8770bArr6, k10) : new C6187s("bytes", c8770bArr6, k10);
                }
                c6174f2 = c6182n5;
            }
            c3151c.m29950k().put("bytes", c6174f2);
            InterfaceC8764W interfaceC8764WM29952m6 = c3151c.m29952m();
            C8770b c8770b27 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(EncryptionKey.class), Boolean.FALSE));
            if (c8770b27 != null) {
                c8770b7 = c8770b27;
            } else {
                try {
                    C8208m.a aVar23 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(EncryptionKey.class, false, null)), L.f2811a));
                } catch (Throwable th16) {
                    C8208m.a aVar24 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(AbstractC8209n.m35241a(th16));
                }
                if (C8208m.m35237f(objM35233b12)) {
                    objM35233b12 = null;
                }
                C8884d c8884dM38013c12 = (C8884d) objM35233b12;
                if (c8884dM38013c12 == null) {
                    c8884dM38013c12 = AbstractC8887g.m38013c(C8010F.m34609l(EncryptionKey.class));
                }
                c8770b7 = new C8770b(c8884dM38013c12, interfaceC8764WM29952m6);
            }
            C8770b c8770b28 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls4), Boolean.FALSE));
            if (c8770b28 == null) {
                try {
                    C8208m.a aVar25 = C8208m.f31136b;
                    objM35233b13 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls4, false, null)), M.f2812a));
                } catch (Throwable th17) {
                    C8208m.a aVar26 = C8208m.f31136b;
                    objM35233b13 = C8208m.m35233b(AbstractC8209n.m35241a(th17));
                }
                if (C8208m.m35237f(objM35233b13)) {
                    objM35233b13 = null;
                }
                C8884d c8884dM38013c13 = (C8884d) objM35233b13;
                if (c8884dM38013c13 == null) {
                    c8884dM38013c13 = AbstractC8887g.m38013c(C8010F.m34609l(cls4));
                }
                c8770b28 = new C8770b(c8884dM38013c13, interfaceC8764WM29952m6);
            }
            C8770b[] c8770bArr7 = {c8770b7, c8770b28};
            N n10 = new N();
            if (Intrinsics.m34617b(String.class, cls11)) {
                c6182n6 = new C6180l("encoded", c8770bArr7, n10);
            } else if (Intrinsics.m34617b(String.class, cls14)) {
                c6182n6 = new C6176h("encoded", c8770bArr7, n10);
            } else if (Intrinsics.m34617b(String.class, cls13)) {
                c6182n6 = new C6177i("encoded", c8770bArr7, n10);
            } else if (Intrinsics.m34617b(String.class, cls12)) {
                c6182n6 = new C6178j("encoded", c8770bArr7, n10);
            } else {
                c6182n6 = Intrinsics.m34617b(String.class, String.class) ? new C6182n("encoded", c8770bArr7, n10) : new C6187s("encoded", c8770bArr7, n10);
            }
            c3151c.m29950k().put("encoded", c6182n6);
            C6855m c6855m = new C6855m(c3151c.m12255w().m37552g(), "size");
            C8770b[] c8770bArr8 = {new C8770b(c6855m.m29977d(), null, 2, false ? 1 : 0)};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s3 = (C8760S) c8762u2.m37531a().get(cls15);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(cls15);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(cls15, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u2.m37531a().put(cls15, c8760s4);
                c8760s3 = c8760s4;
            }
            C6186r c6186r = new C6186r("get", c8770bArr8, c8760s3, new P());
            c6186r.m26473l(c6855m.m29977d());
            c6186r.m26472k(true);
            c6855m.m29975b(c6186r);
            c3151c.m29954o().put("size", c6855m);
            c6741d.m29565u().add(c3151c.m12254t());
            InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(SealedData.class);
            AbstractC6740c abstractC6740cM29567w2 = c6741d.m29567w();
            if (abstractC6740cM29567w2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a2 = abstractC6740cM29567w2.mo29572a();
            C8770b c8770b29 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SealedData.class), Boolean.FALSE));
            if (c8770b29 != null) {
                c8770b8 = c8770b29;
                cls6 = SealedData.class;
            } else {
                try {
                    C8208m.a aVar27 = C8208m.f31136b;
                    cls6 = SealedData.class;
                    try {
                        objM35233b14 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls6, false, null)), C9661k.f2826a));
                    } catch (Throwable th18) {
                        th = th18;
                        C8208m.a aVar28 = C8208m.f31136b;
                        objM35233b14 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th19) {
                    th = th19;
                    cls6 = SealedData.class;
                }
                if (C8208m.m35237f(objM35233b14)) {
                    objM35233b14 = null;
                }
                C8884d c8884dM38013c14 = (C8884d) objM35233b14;
                if (c8884dM38013c14 == null) {
                    c8884dM38013c14 = AbstractC8887g.m38013c(C8010F.m34609l(cls6));
                }
                c8770b8 = new C8770b(c8884dM38013c14, null);
            }
            C3151c c3151c3 = new C3151c(c2676dMo29572a2, "SealedData", interfaceC8064dM34599b2, c8770b8, c6741d.m29952m());
            C8770b[] c8770bArr9 = new C8770b[0];
            C8762U c8762u3 = C8762U.f32813a;
            Class cls17 = cls5;
            C8760S c8760s5 = (C8760S) c8762u3.m37531a().get(cls17);
            if (c8760s5 == null) {
                InterfaceC8749G interfaceC8749GM37529a3 = AbstractC8761T.m37529a(cls17);
                if (interfaceC8749GM37529a3 == null) {
                    interfaceC8749GM37529a3 = AbstractC8761T.m37530b(cls17, null);
                }
                C8760S c8760s6 = new C8760S(interfaceC8749GM37529a3);
                c8762u3.m37531a().put(cls17, c8760s6);
                c8760s5 = c8760s6;
            }
            c3151c3.m12258z(new C6186r(str, c8770bArr9, c8760s5, new x()));
            InterfaceC8764W interfaceC8764WM29952m7 = c3151c3.m29952m();
            C8770b c8770b30 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls16), Boolean.FALSE));
            if (c8770b30 != null) {
                c8770b9 = c8770b30;
                cls7 = cls16;
            } else {
                try {
                    C8208m.a aVar29 = C8208m.f31136b;
                    cls7 = cls16;
                    try {
                        objM35233b15 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29613i(cls7, false, Arrays.asList(C6763u.m29612h(cls3, false, null), C6763u.f26773l), null)), B.f2804a));
                    } catch (Throwable th20) {
                        th = th20;
                        C8208m.a aVar30 = C8208m.f31136b;
                        objM35233b15 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th21) {
                    th = th21;
                    cls7 = cls16;
                }
                if (C8208m.m35237f(objM35233b15)) {
                    objM35233b15 = null;
                }
                C8884d c8884dM38013c15 = (C8884d) objM35233b15;
                if (c8884dM38013c15 == null) {
                    KTypeProjection.Companion companion3 = KTypeProjection.INSTANCE;
                    c8884dM38013c15 = AbstractC8887g.m38013c(C8010F.m34611n(cls7, companion3.m34730d(C8010F.m34609l(cls3)), companion3.m34730d(C8010F.m34609l(String.class))));
                }
                c8770b9 = new C8770b(c8884dM38013c15, interfaceC8764WM29952m7);
            }
            C8770b c8770b31 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls7), Boolean.FALSE));
            if (c8770b31 != null) {
                c8770b10 = c8770b31;
            } else {
                try {
                    C8208m.a aVar31 = C8208m.f31136b;
                    objM35233b16 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29613i(cls7, false, Arrays.asList(C6763u.m29612h(cls3, false, null), C6763u.f26773l), null)), C.f2805a));
                } catch (Throwable th22) {
                    C8208m.a aVar32 = C8208m.f31136b;
                    objM35233b16 = C8208m.m35233b(AbstractC8209n.m35241a(th22));
                }
                if (C8208m.m35237f(objM35233b16)) {
                    objM35233b16 = null;
                }
                C8884d c8884dM38013c16 = (C8884d) objM35233b16;
                if (c8884dM38013c16 == null) {
                    KTypeProjection.Companion companion4 = KTypeProjection.INSTANCE;
                    c8884dM38013c16 = AbstractC8887g.m38013c(C8010F.m34611n(cls7, companion4.m34730d(C8010F.m34609l(cls3)), companion4.m34730d(C8010F.m34609l(String.class))));
                }
                c8770b10 = new C8770b(c8884dM38013c16, interfaceC8764WM29952m7);
            }
            C8770b c8770b32 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls7), Boolean.TRUE));
            if (c8770b32 == null) {
                try {
                    C8208m.a aVar33 = C8208m.f31136b;
                    objM35233b17 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29613i(cls7, true, Arrays.asList(C6763u.m29612h(cls3, false, null), C6763u.f26763b), null)), D.f2806a));
                } catch (Throwable th23) {
                    C8208m.a aVar34 = C8208m.f31136b;
                    objM35233b17 = C8208m.m35233b(AbstractC8209n.m35241a(th23));
                }
                if (C8208m.m35237f(objM35233b17)) {
                    objM35233b17 = null;
                }
                C8884d c8884dM38013c17 = (C8884d) objM35233b17;
                if (c8884dM38013c17 == null) {
                    KTypeProjection.Companion companion5 = KTypeProjection.INSTANCE;
                    c8884dM38013c17 = AbstractC8887g.m38013c(C8010F.m34603f(cls7, companion5.m34730d(C8010F.m34609l(cls3)), companion5.m34730d(C8010F.m34609l(cls11))));
                }
                c8770b32 = new C8770b(c8884dM38013c17, interfaceC8764WM29952m7);
            }
            C8770b[] c8770bArr10 = {c8770b9, c8770b10, c8770b32};
            C8762U c8762u4 = C8762U.f32813a;
            C8760S c8760s7 = (C8760S) c8762u4.m37531a().get(cls6);
            if (c8760s7 == null) {
                InterfaceC8749G interfaceC8749GM37529a4 = AbstractC8761T.m37529a(cls6);
                if (interfaceC8749GM37529a4 == null) {
                    interfaceC8749GM37529a4 = AbstractC8761T.m37530b(cls6, null);
                }
                C8760S c8760s8 = new C8760S(interfaceC8749GM37529a4);
                c8762u4.m37531a().put(cls6, c8760s8);
                c8760s7 = c8760s8;
            }
            c3151c3.m12257y().put("fromParts", new C6186r("fromParts", c8770bArr10, c8760s7, new E()));
            InterfaceC8764W interfaceC8764WM29952m8 = c3151c3.m29952m();
            C8770b c8770b33 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls3), Boolean.FALSE));
            if (c8770b33 != null) {
                c8770b11 = c8770b33;
            } else {
                try {
                    C8208m.a aVar35 = C8208m.f31136b;
                    objM35233b18 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls3, false, null)), F.f2808a));
                } catch (Throwable th24) {
                    C8208m.a aVar36 = C8208m.f31136b;
                    objM35233b18 = C8208m.m35233b(AbstractC8209n.m35241a(th24));
                }
                if (C8208m.m35237f(objM35233b18)) {
                    objM35233b18 = null;
                }
                C8884d c8884dM38013c18 = (C8884d) objM35233b18;
                if (c8884dM38013c18 == null) {
                    c8884dM38013c18 = AbstractC8887g.m38013c(C8010F.m34609l(cls3));
                }
                c8770b11 = new C8770b(c8884dM38013c18, interfaceC8764WM29952m8);
            }
            C8770b c8770b34 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SealedDataConfig.class), Boolean.TRUE));
            if (c8770b34 == null) {
                try {
                    C8208m.a aVar37 = C8208m.f31136b;
                    cls8 = SealedDataConfig.class;
                    try {
                        objM35233b19 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls8, true, SealedDataConfig.C6220a.f23705b)), G.f2809a));
                    } catch (Throwable th25) {
                        th = th25;
                        C8208m.a aVar38 = C8208m.f31136b;
                        objM35233b19 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th26) {
                    th = th26;
                    cls8 = SealedDataConfig.class;
                }
                if (C8208m.m35237f(objM35233b19)) {
                    objM35233b19 = null;
                }
                C8884d c8884dM38013c19 = (C8884d) objM35233b19;
                if (c8884dM38013c19 == null) {
                    c8884dM38013c19 = AbstractC8887g.m38013c(C8010F.m34602e(cls8));
                }
                c8770b34 = new C8770b(c8884dM38013c19, interfaceC8764WM29952m8);
            }
            C8770b[] c8770bArr11 = {c8770b11, c8770b34};
            C8762U c8762u5 = C8762U.f32813a;
            C8760S c8760s9 = (C8760S) c8762u5.m37531a().get(cls6);
            if (c8760s9 == null) {
                InterfaceC8749G interfaceC8749GM37529a5 = AbstractC8761T.m37529a(cls6);
                if (interfaceC8749GM37529a5 == null) {
                    interfaceC8749GM37529a5 = AbstractC8761T.m37530b(cls6, null);
                }
                C8760S c8760s10 = new C8760S(interfaceC8749GM37529a5);
                c8762u5.m37531a().put(cls6, c8760s10);
                c8760s9 = c8760s10;
            }
            c3151c3.m12257y().put("fromCombined", new C6186r("fromCombined", c8770bArr11, c8760s9, new H()));
            InterfaceC8764W interfaceC8764WM29952m9 = c3151c3.m29952m();
            C8770b c8770b35 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls6), Boolean.FALSE));
            if (c8770b35 != null) {
                c8770b12 = c8770b35;
            } else {
                try {
                    C8208m.a aVar39 = C8208m.f31136b;
                    objM35233b20 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls6, false, null)), C9665o.f2829a));
                } catch (Throwable th27) {
                    C8208m.a aVar40 = C8208m.f31136b;
                    objM35233b20 = C8208m.m35233b(AbstractC8209n.m35241a(th27));
                }
                if (C8208m.m35237f(objM35233b20)) {
                    objM35233b20 = null;
                }
                C8884d c8884dM38013c20 = (C8884d) objM35233b20;
                if (c8884dM38013c20 == null) {
                    c8884dM38013c20 = AbstractC8887g.m38013c(C8010F.m34609l(cls6));
                }
                c8770b12 = new C8770b(c8884dM38013c20, interfaceC8764WM29952m9);
            }
            C8770b c8770b36 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DataFormat.class), Boolean.TRUE));
            if (c8770b36 != null) {
                cls9 = DataFormat.class;
            } else {
                try {
                    C8208m.a aVar41 = C8208m.f31136b;
                    cls9 = DataFormat.class;
                    try {
                        objM35233b21 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls9, true, null)), C9666p.f2830a));
                    } catch (Throwable th28) {
                        th = th28;
                        C8208m.a aVar42 = C8208m.f31136b;
                        objM35233b21 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th29) {
                    th = th29;
                    cls9 = DataFormat.class;
                }
                if (C8208m.m35237f(objM35233b21)) {
                    objM35233b21 = null;
                }
                C8884d c8884dM38013c21 = (C8884d) objM35233b21;
                if (c8884dM38013c21 == null) {
                    c8884dM38013c21 = AbstractC8887g.m38013c(C8010F.m34602e(cls9));
                }
                c8770b36 = new C8770b(c8884dM38013c21, interfaceC8764WM29952m9);
            }
            C8770b[] c8770bArr12 = {c8770b12, c8770b36};
            C9667q c9667q = new C9667q();
            if (Intrinsics.m34617b(cls17, cls11)) {
                c6182n7 = new C6180l("iv", c8770bArr12, c9667q);
            } else if (Intrinsics.m34617b(cls17, cls14)) {
                c6182n7 = new C6176h("iv", c8770bArr12, c9667q);
            } else if (Intrinsics.m34617b(cls17, cls13)) {
                c6182n7 = new C6177i("iv", c8770bArr12, c9667q);
            } else if (Intrinsics.m34617b(cls17, cls12)) {
                c6182n7 = new C6178j("iv", c8770bArr12, c9667q);
            } else {
                c6182n7 = Intrinsics.m34617b(cls17, String.class) ? new C6182n("iv", c8770bArr12, c9667q) : new C6187s("iv", c8770bArr12, c9667q);
            }
            c3151c3.m29950k().put("iv", c6182n7);
            InterfaceC8764W interfaceC8764WM29952m10 = c3151c3.m29952m();
            C8770b c8770b37 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls6), Boolean.FALSE));
            if (c8770b37 != null) {
                c8770b13 = c8770b37;
            } else {
                try {
                    C8208m.a aVar43 = C8208m.f31136b;
                    objM35233b22 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls6, false, null)), C9668r.f2831a));
                } catch (Throwable th30) {
                    C8208m.a aVar44 = C8208m.f31136b;
                    objM35233b22 = C8208m.m35233b(AbstractC8209n.m35241a(th30));
                }
                if (C8208m.m35237f(objM35233b22)) {
                    objM35233b22 = null;
                }
                C8884d c8884dM38013c22 = (C8884d) objM35233b22;
                if (c8884dM38013c22 == null) {
                    c8884dM38013c22 = AbstractC8887g.m38013c(C8010F.m34609l(cls6));
                }
                c8770b13 = new C8770b(c8884dM38013c22, interfaceC8764WM29952m10);
            }
            C8770b c8770b38 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls9), Boolean.TRUE));
            if (c8770b38 == null) {
                try {
                    C8208m.a aVar45 = C8208m.f31136b;
                    objM35233b23 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls9, true, null)), C9669s.f2832a));
                } catch (Throwable th31) {
                    C8208m.a aVar46 = C8208m.f31136b;
                    objM35233b23 = C8208m.m35233b(AbstractC8209n.m35241a(th31));
                }
                if (C8208m.m35237f(objM35233b23)) {
                    objM35233b23 = null;
                }
                C8884d c8884dM38013c23 = (C8884d) objM35233b23;
                if (c8884dM38013c23 == null) {
                    c8884dM38013c23 = AbstractC8887g.m38013c(C8010F.m34602e(cls9));
                }
                c8770b38 = new C8770b(c8884dM38013c23, interfaceC8764WM29952m10);
            }
            C8770b[] c8770bArr13 = {c8770b13, c8770b38};
            C9670t c9670t = new C9670t();
            if (Intrinsics.m34617b(cls17, cls11)) {
                c6182n8 = new C6180l("tag", c8770bArr13, c9670t);
            } else if (Intrinsics.m34617b(cls17, cls14)) {
                c6182n8 = new C6176h("tag", c8770bArr13, c9670t);
            } else if (Intrinsics.m34617b(cls17, cls13)) {
                c6182n8 = new C6177i("tag", c8770bArr13, c9670t);
            } else if (Intrinsics.m34617b(cls17, cls12)) {
                c6182n8 = new C6178j("tag", c8770bArr13, c9670t);
            } else {
                c6182n8 = Intrinsics.m34617b(cls17, String.class) ? new C6182n("tag", c8770bArr13, c9670t) : new C6187s("tag", c8770bArr13, c9670t);
            }
            c3151c3.m29950k().put("tag", c6182n8);
            InterfaceC8764W interfaceC8764WM29952m11 = c3151c3.m29952m();
            C8770b c8770b39 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls6), Boolean.FALSE));
            if (c8770b39 != null) {
                c8770b14 = c8770b39;
            } else {
                try {
                    C8208m.a aVar47 = C8208m.f31136b;
                    objM35233b24 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls6, false, null)), C9671u.f2833a));
                } catch (Throwable th32) {
                    C8208m.a aVar48 = C8208m.f31136b;
                    objM35233b24 = C8208m.m35233b(AbstractC8209n.m35241a(th32));
                }
                if (C8208m.m35237f(objM35233b24)) {
                    objM35233b24 = null;
                }
                C8884d c8884dM38013c24 = (C8884d) objM35233b24;
                if (c8884dM38013c24 == null) {
                    c8884dM38013c24 = AbstractC8887g.m38013c(C8010F.m34609l(cls6));
                }
                c8770b14 = new C8770b(c8884dM38013c24, interfaceC8764WM29952m11);
            }
            C8770b c8770b40 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls9), Boolean.TRUE));
            if (c8770b40 == null) {
                try {
                    C8208m.a aVar49 = C8208m.f31136b;
                    objM35233b25 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls9, true, null)), C9672v.f2834a));
                } catch (Throwable th33) {
                    C8208m.a aVar50 = C8208m.f31136b;
                    objM35233b25 = C8208m.m35233b(AbstractC8209n.m35241a(th33));
                }
                if (C8208m.m35237f(objM35233b25)) {
                    objM35233b25 = null;
                }
                C8884d c8884dM38013c25 = (C8884d) objM35233b25;
                if (c8884dM38013c25 == null) {
                    c8884dM38013c25 = AbstractC8887g.m38013c(C8010F.m34602e(cls9));
                }
                c8770b40 = new C8770b(c8884dM38013c25, interfaceC8764WM29952m11);
            }
            C8770b[] c8770bArr14 = {c8770b14, c8770b40};
            w wVar = new w();
            if (Intrinsics.m34617b(cls17, cls11)) {
                c6182n9 = new C6180l("combined", c8770bArr14, wVar);
            } else if (Intrinsics.m34617b(cls17, cls14)) {
                c6182n9 = new C6176h("combined", c8770bArr14, wVar);
            } else if (Intrinsics.m34617b(cls17, cls13)) {
                c6182n9 = new C6177i("combined", c8770bArr14, wVar);
            } else if (Intrinsics.m34617b(cls17, cls12)) {
                c6182n9 = new C6178j("combined", c8770bArr14, wVar);
            } else {
                c6182n9 = Intrinsics.m34617b(cls17, String.class) ? new C6182n("combined", c8770bArr14, wVar) : new C6187s("combined", c8770bArr14, wVar);
            }
            c3151c3.m29950k().put("combined", c6182n9);
            InterfaceC8764W interfaceC8764WM29952m12 = c3151c3.m29952m();
            C8770b c8770b41 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls6), Boolean.FALSE));
            if (c8770b41 != null) {
                c8770b15 = c8770b41;
            } else {
                try {
                    C8208m.a aVar51 = C8208m.f31136b;
                    objM35233b26 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls6, false, null)), C9662l.f2827a));
                } catch (Throwable th34) {
                    C8208m.a aVar52 = C8208m.f31136b;
                    objM35233b26 = C8208m.m35233b(AbstractC8209n.m35241a(th34));
                }
                if (C8208m.m35237f(objM35233b26)) {
                    objM35233b26 = null;
                }
                C8884d c8884dM38013c26 = (C8884d) objM35233b26;
                if (c8884dM38013c26 == null) {
                    c8884dM38013c26 = AbstractC8887g.m38013c(C8010F.m34609l(cls6));
                }
                c8770b15 = new C8770b(c8884dM38013c26, interfaceC8764WM29952m12);
            }
            C8770b c8770b42 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(CiphertextOptions.class), Boolean.TRUE));
            if (c8770b42 == null) {
                try {
                    C8208m.a aVar53 = C8208m.f31136b;
                    cls10 = CiphertextOptions.class;
                    try {
                        objM35233b27 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, true, CiphertextOptions.C6217a.f23699b)), C9663m.f2828a));
                    } catch (Throwable th35) {
                        th = th35;
                        C8208m.a aVar54 = C8208m.f31136b;
                        objM35233b27 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th36) {
                    th = th36;
                    cls10 = CiphertextOptions.class;
                }
                if (C8208m.m35237f(objM35233b27)) {
                    objM35233b27 = null;
                }
                C8884d c8884dM38013c27 = (C8884d) objM35233b27;
                if (c8884dM38013c27 == null) {
                    c8884dM38013c27 = AbstractC8887g.m38013c(C8010F.m34602e(cls10));
                }
                c8770b42 = new C8770b(c8884dM38013c27, interfaceC8764WM29952m12);
            }
            C8770b[] c8770bArr15 = {c8770b15, c8770b42};
            C9664n c9664n = new C9664n();
            if (Intrinsics.m34617b(cls17, cls11)) {
                c6182n10 = new C6180l("ciphertext", c8770bArr15, c9664n);
            } else if (Intrinsics.m34617b(cls17, cls14)) {
                c6182n10 = new C6176h("ciphertext", c8770bArr15, c9664n);
            } else if (Intrinsics.m34617b(cls17, cls13)) {
                c6182n10 = new C6177i("ciphertext", c8770bArr15, c9664n);
            } else if (Intrinsics.m34617b(cls17, cls12)) {
                c6182n10 = new C6178j("ciphertext", c8770bArr15, c9664n);
            } else {
                c6182n10 = Intrinsics.m34617b(cls17, String.class) ? new C6182n("ciphertext", c8770bArr15, c9664n) : new C6187s("ciphertext", c8770bArr15, c9664n);
            }
            c3151c3.m29950k().put("ciphertext", c6182n10);
            C6855m c6855m2 = new C6855m(c3151c3.m12255w().m37552g(), "combinedSize");
            C8770b[] c8770bArr16 = {new C8770b(c6855m2.m29977d(), null, 2, false ? 1 : 0)};
            C8762U c8762u6 = C8762U.f32813a;
            C8760S c8760s11 = (C8760S) c8762u6.m37531a().get(Integer.class);
            if (c8760s11 == null) {
                InterfaceC8749G interfaceC8749GM37529a6 = AbstractC8761T.m37529a(Integer.class);
                if (interfaceC8749GM37529a6 == null) {
                    interfaceC8749GM37529a6 = AbstractC8761T.m37530b(Integer.class, null);
                }
                C8760S c8760s12 = new C8760S(interfaceC8749GM37529a6);
                c8762u6.m37531a().put(Integer.class, c8760s12);
                c8760s11 = c8760s12;
            }
            C6186r c6186r2 = new C6186r("get", c8770bArr16, c8760s11, new y());
            c6186r2.m26473l(c6855m2.m29977d());
            c6186r2.m26472k(true);
            c6855m2.m29975b(c6186r2);
            c3151c3.m29954o().put("combinedSize", c6855m2);
            C6855m c6855m3 = new C6855m(c3151c3.m12255w().m37552g(), "ivSize");
            C8770b[] c8770bArr17 = {new C8770b(c6855m3.m29977d(), null, 2, false ? 1 : 0)};
            C8760S c8760s13 = (C8760S) c8762u6.m37531a().get(Integer.class);
            if (c8760s13 == null) {
                InterfaceC8749G interfaceC8749GM37529a7 = AbstractC8761T.m37529a(Integer.class);
                if (interfaceC8749GM37529a7 == null) {
                    interfaceC8749GM37529a7 = AbstractC8761T.m37530b(Integer.class, null);
                }
                C8760S c8760s14 = new C8760S(interfaceC8749GM37529a7);
                c8762u6.m37531a().put(Integer.class, c8760s14);
                c8760s13 = c8760s14;
            }
            C6186r c6186r3 = new C6186r("get", c8770bArr17, c8760s13, new z());
            c6186r3.m26473l(c6855m3.m29977d());
            c6186r3.m26472k(true);
            c6855m3.m29975b(c6186r3);
            c3151c3.m29954o().put("ivSize", c6855m3);
            C6855m c6855m4 = new C6855m(c3151c3.m12255w().m37552g(), "tagSize");
            C8770b[] c8770bArr18 = {new C8770b(c6855m4.m29977d(), null, 2, false ? 1 : 0)};
            C8760S c8760s15 = (C8760S) c8762u6.m37531a().get(Integer.class);
            if (c8760s15 == null) {
                InterfaceC8749G interfaceC8749GM37529a8 = AbstractC8761T.m37529a(Integer.class);
                if (interfaceC8749GM37529a8 == null) {
                    interfaceC8749GM37529a8 = AbstractC8761T.m37530b(Integer.class, null);
                }
                C8760S c8760s16 = new C8760S(interfaceC8749GM37529a8);
                c8762u6.m37531a().put(Integer.class, c8760s16);
                c8760s15 = c8760s16;
            }
            C6186r c6186r4 = new C6186r("get", c8770bArr18, c8760s15, new A());
            c6186r4.m26473l(c6855m4.m29977d());
            c6186r4.m26472k(true);
            c6855m4.m29975b(c6186r4);
            c3151c3.m29954o().put("tagSize", c6855m4);
            c6741d.m29565u().add(c3151c3.m12254t());
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th37) {
            AbstractC9476a.m40300d();
            throw th37;
        }
    }
}
