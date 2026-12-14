package expo.modules.crypto;

import android.util.Base64;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.messaging.Constants;
import expo.modules.crypto.C6215a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import p370e7.AbstractC6175g;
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
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p462l8.C8208m;
import p511p7.InterfaceC8631j;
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

/* JADX INFO: renamed from: expo.modules.crypto.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34231d2 = {"Lexpo/modules/crypto/a;", "Lh7/c;", "<init>", "()V", "Lexpo/modules/crypto/DigestAlgorithm;", "algorithm", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lexpo/modules/crypto/DigestOptions;", "options", "s", "(Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;", "Lp7/j;", "output", "", "r", "(Lexpo/modules/crypto/DigestAlgorithm;Lp7/j;Lp7/j;)V", "typedArray", "u", "(Lp7/j;)V", "Lh7/e;", "e", "()Lh7/e;", "Ljava/security/SecureRandom;", "d", "Lkotlin/Lazy;", "v", "()Ljava/security/SecureRandom;", "secureRandom", "expo-crypto_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C6215a extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy secureRandom = AbstractC8202g.m35228a(new Function0() { // from class: G6.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C6215a.m26639w();
        }
    });

    /* JADX INFO: renamed from: expo.modules.crypto.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23679a;

        static {
            int[] iArr = new int[DigestOptions.Encoding.values().length];
            try {
                iArr[DigestOptions.Encoding.BASE64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DigestOptions.Encoding.HEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23679a = iArr;
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f23680a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DigestAlgorithm.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f23681a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final d f23682a = new d();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DigestOptions.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function1 {
        public e() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            DigestOptions digestOptions = (DigestOptions) objArr[2];
            DigestAlgorithm digestAlgorithm = (DigestAlgorithm) obj;
            return C6215a.this.m26635s(digestAlgorithm, (String) obj2, digestOptions);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws NoSuchAlgorithmException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            InterfaceC8631j interfaceC8631j = (InterfaceC8631j) objArr[2];
            C6215a c6215a = C6215a.this;
            c6215a.m26634r((DigestAlgorithm) obj, (InterfaceC8631j) obj2, interfaceC8631j);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final g f23685a = new g();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DigestAlgorithm.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h f23686a = new h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final i f23687a = new i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DigestOptions.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j implements Function1 {
        public j() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            DigestOptions digestOptions = (DigestOptions) objArr[2];
            DigestAlgorithm digestAlgorithm = (DigestAlgorithm) obj;
            return C6215a.this.m26635s(digestAlgorithm, (String) obj2, digestOptions);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final k f23689a = new k();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC8631j.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function1 {
        public l() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C6215a.this.m26637u((InterfaceC8631j) objArr[0]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final m f23691a = new m();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DigestAlgorithm.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final n f23692a = new n();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC8631j.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final o f23693a = new o();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InterfaceC8631j.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.crypto.a$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return UUID.randomUUID().toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m26634r(DigestAlgorithm algorithm, InterfaceC8631j output, InterfaceC8631j data) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm.getValue());
        messageDigest.update(data.toDirectBuffer());
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        output.write(bArrDigest, 0, Math.min(bArrDigest.length, output.mo26898d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final String m26635s(DigestAlgorithm algorithm, String data, DigestOptions options) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm.getValue());
        byte[] bytes = data.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
        byte[] bArrDigest = messageDigest.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        int i10 = a.f23679a[options.getEncoding().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return AbstractC7967j.m34492h0(bArrDigest, "", null, null, 0, null, new Function1() { // from class: G6.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C6215a.m26636t(((Byte) obj).byteValue());
                    }
                }, 30, null);
            }
            throw new C8206k();
        }
        String strEncodeToString = Base64.encodeToString(bArrDigest, 2);
        Intrinsics.m34619d(strEncodeToString);
        return strEncodeToString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final CharSequence m26636t(byte b10) {
        String string = Integer.toString((b10 & 255) + UserVerificationMethods.USER_VERIFY_HANDPRINT, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstring = string.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final void m26637u(InterfaceC8631j typedArray) {
        byte[] bArr = new byte[typedArray.mo26898d()];
        m26638v().nextBytes(bArr);
        typedArray.write(bArr, 0, typedArray.mo26898d());
    }

    /* JADX INFO: renamed from: v */
    private final SecureRandom m26638v() {
        return (SecureRandom) this.secureRandom.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final SecureRandom m26639w() {
        return new SecureRandom();
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        C8770b c8770b;
        Object objM35233b2;
        C8770b c8770b2;
        Object objM35233b3;
        Object objM35233b4;
        C8770b c8770b3;
        Object objM35233b5;
        C8770b c8770b4;
        Object objM35233b6;
        AbstractC6175g c6182n;
        Object objM35233b7;
        Object objM35233b8;
        C8770b c8770b5;
        Object objM35233b9;
        C8770b c8770b6;
        Object objM35233b10;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoCrypto");
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b7 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DigestAlgorithm.class), Boolean.FALSE));
            if (c8770b7 != null) {
                c8770b = c8770b7;
            } else {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DigestAlgorithm.class, false, null)), g.f23685a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(DigestAlgorithm.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b c8770b8 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b8 != null) {
                c8770b2 = c8770b8;
            } else {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), h.f23686a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b c8770b9 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DigestOptions.class), Boolean.FALSE));
            if (c8770b9 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DigestOptions.class, false, DigestOptions.C6214a.f23677b)), i.f23687a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(DigestOptions.class));
                }
                c8770b9 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr = {c8770b, c8770b2, c8770b9};
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(String.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(String.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(String.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(String.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d.m29955p().put("digestString", new C6186r("digestString", c8770bArr, c8760s, new j()));
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b10 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DigestAlgorithm.class), Boolean.FALSE));
            if (c8770b10 != null) {
                c8770b3 = c8770b10;
            } else {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DigestAlgorithm.class, false, null)), b.f23680a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(DigestAlgorithm.class));
                }
                c8770b3 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m2);
            }
            C8770b c8770b11 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b11 != null) {
                c8770b4 = c8770b11;
            } else {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), c.f23681a));
                } catch (Throwable th5) {
                    C8208m.a aVar10 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (C8208m.m35237f(objM35233b5)) {
                    objM35233b5 = null;
                }
                C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                if (c8884dM38013c5 == null) {
                    c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b4 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m2);
            }
            C8770b c8770b12 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DigestOptions.class), Boolean.FALSE));
            if (c8770b12 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DigestOptions.class, false, DigestOptions.C6214a.f23677b)), d.f23682a));
                } catch (Throwable th6) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34609l(DigestOptions.class));
                }
                c8770b12 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr2 = {c8770b3, c8770b4, c8770b12};
            e eVar = new e();
            if (Intrinsics.m34617b(String.class, Integer.TYPE)) {
                c6182n = new C6180l("digestStringAsync", c8770bArr2, eVar);
            } else if (Intrinsics.m34617b(String.class, Boolean.TYPE)) {
                c6182n = new C6176h("digestStringAsync", c8770bArr2, eVar);
            } else if (Intrinsics.m34617b(String.class, Double.TYPE)) {
                c6182n = new C6177i("digestStringAsync", c8770bArr2, eVar);
            } else if (Intrinsics.m34617b(String.class, Float.TYPE)) {
                c6182n = new C6178j("digestStringAsync", c8770bArr2, eVar);
            } else {
                c6182n = Intrinsics.m34617b(String.class, String.class) ? new C6182n("digestStringAsync", c8770bArr2, eVar) : new C6187s("digestStringAsync", c8770bArr2, eVar);
            }
            c6741d.m29950k().put("digestStringAsync", c6182n);
            InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
            C8770b c8770b13 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC8631j.class), Boolean.FALSE));
            if (c8770b13 == null) {
                try {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC8631j.class, false, null)), k.f23689a));
                } catch (Throwable th7) {
                    C8208m.a aVar14 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                }
                if (C8208m.m35237f(objM35233b7)) {
                    objM35233b7 = null;
                }
                C8884d c8884dM38013c7 = (C8884d) objM35233b7;
                if (c8884dM38013c7 == null) {
                    c8884dM38013c7 = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC8631j.class));
                }
                c8770b13 = new C8770b(c8884dM38013c7, interfaceC8764WM29952m3);
            }
            C8770b[] c8770bArr3 = {c8770b13};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s3 = (C8760S) c8762u2.m37531a().get(Unit.class);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u2.m37531a().put(Unit.class, c8760s4);
                c8760s3 = c8760s4;
            }
            c6741d.m29955p().put("getRandomValues", new C6186r("getRandomValues", c8770bArr3, c8760s3, new l()));
            InterfaceC8764W interfaceC8764WM29952m4 = c6741d.m29952m();
            C8770b c8770b14 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DigestAlgorithm.class), Boolean.FALSE));
            if (c8770b14 != null) {
                c8770b5 = c8770b14;
            } else {
                try {
                    C8208m.a aVar15 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DigestAlgorithm.class, false, null)), m.f23691a));
                } catch (Throwable th8) {
                    C8208m.a aVar16 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(AbstractC8209n.m35241a(th8));
                }
                if (C8208m.m35237f(objM35233b8)) {
                    objM35233b8 = null;
                }
                C8884d c8884dM38013c8 = (C8884d) objM35233b8;
                if (c8884dM38013c8 == null) {
                    c8884dM38013c8 = AbstractC8887g.m38013c(C8010F.m34609l(DigestAlgorithm.class));
                }
                c8770b5 = new C8770b(c8884dM38013c8, interfaceC8764WM29952m4);
            }
            C8770b c8770b15 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC8631j.class), Boolean.FALSE));
            if (c8770b15 != null) {
                c8770b6 = c8770b15;
            } else {
                try {
                    C8208m.a aVar17 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC8631j.class, false, null)), n.f23692a));
                } catch (Throwable th9) {
                    C8208m.a aVar18 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(AbstractC8209n.m35241a(th9));
                }
                if (C8208m.m35237f(objM35233b9)) {
                    objM35233b9 = null;
                }
                C8884d c8884dM38013c9 = (C8884d) objM35233b9;
                if (c8884dM38013c9 == null) {
                    c8884dM38013c9 = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC8631j.class));
                }
                c8770b6 = new C8770b(c8884dM38013c9, interfaceC8764WM29952m4);
            }
            C8770b c8770b16 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InterfaceC8631j.class), Boolean.FALSE));
            if (c8770b16 == null) {
                try {
                    C8208m.a aVar19 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InterfaceC8631j.class, false, null)), o.f23693a));
                } catch (Throwable th10) {
                    C8208m.a aVar20 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(AbstractC8209n.m35241a(th10));
                }
                if (C8208m.m35237f(objM35233b10)) {
                    objM35233b10 = null;
                }
                C8884d c8884dM38013c10 = (C8884d) objM35233b10;
                if (c8884dM38013c10 == null) {
                    c8884dM38013c10 = AbstractC8887g.m38013c(C8010F.m34609l(InterfaceC8631j.class));
                }
                c8770b16 = new C8770b(c8884dM38013c10, interfaceC8764WM29952m4);
            }
            C8770b[] c8770bArr4 = {c8770b5, c8770b6, c8770b16};
            C8762U c8762u3 = C8762U.f32813a;
            C8760S c8760s5 = (C8760S) c8762u3.m37531a().get(Unit.class);
            if (c8760s5 == null) {
                InterfaceC8749G interfaceC8749GM37529a3 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a3 == null) {
                    interfaceC8749GM37529a3 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s6 = new C8760S(interfaceC8749GM37529a3);
                c8762u3.m37531a().put(Unit.class, c8760s6);
                c8760s5 = c8760s6;
            }
            c6741d.m29955p().put("digest", new C6186r("digest", c8770bArr4, c8760s5, new f()));
            C8770b[] c8770bArr5 = new C8770b[0];
            C8760S c8760s7 = (C8760S) c8762u3.m37531a().get(Object.class);
            if (c8760s7 == null) {
                InterfaceC8749G interfaceC8749GM37529a4 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a4 == null) {
                    interfaceC8749GM37529a4 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s8 = new C8760S(interfaceC8749GM37529a4);
                c8762u3.m37531a().put(Object.class, c8760s8);
                c8760s7 = c8760s8;
            }
            c6741d.m29955p().put("randomUUID", new C6186r("randomUUID", c8770bArr5, c8760s7, new p()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th11) {
            AbstractC9476a.m40300d();
            throw th11;
        }
    }
}
