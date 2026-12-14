package p020B7;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Log;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.securestore.SecureStoreOptions;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.util.Map;
import javax.crypto.BadPaddingException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import org.json.JSONException;
import org.json.JSONObject;
import p032C7.C0329a;
import p032C7.C0330b;
import p032C7.InterfaceC0331c;
import p190P9.AbstractC2005j;
import p190P9.InterfaceC1956O;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6170b;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6184p;
import p370e7.C6186r;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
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
import p610x8.InterfaceC9350n;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: B7.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 H2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\b\u0010\tJ*\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\f\u0010\rJ2\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J?\u0010&\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010'JG\u0010(\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010)JE\u0010*\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010)JO\u0010,\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\n¢\u0006\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006J"}, m34231d2 = {"LB7/i;", "Lh7/c;", "<init>", "()V", "", "key", "Lexpo/modules/securestore/SecureStoreOptions;", "options", "x", "(Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;Lo8/c;)Ljava/lang/Object;", "Landroid/content/SharedPreferences;", "prefs", "E", "(Ljava/lang/String;Landroid/content/SharedPreferences;Lexpo/modules/securestore/SecureStoreOptions;Lo8/c;)Ljava/lang/Object;", "value", "", "keyIsInvalidated", "", "I", "(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;ZLo8/c;)Ljava/lang/Object;", "Lorg/json/JSONObject;", "encryptedItem", "requireAuthentication", "keychainService", "H", "(Lorg/json/JSONObject;Landroid/content/SharedPreferences;Ljava/lang/String;ZLjava/lang/String;)Z", "w", "(Ljava/lang/String;Lexpo/modules/securestore/SecureStoreOptions;)V", "keyStoreAlias", "G", "(Ljava/lang/String;Ljava/lang/String;)V", "F", "(Ljava/lang/String;)V", "Ljava/security/KeyStore$Entry;", "Ljava/lang/Class;", "keyStoreEntryClass", "LC7/c;", "encryptor", "A", "(Ljava/lang/Class;LC7/c;Lexpo/modules/securestore/SecureStoreOptions;)Ljava/security/KeyStore$Entry;", "y", "(Ljava/lang/Class;LC7/c;Lexpo/modules/securestore/SecureStoreOptions;Z)Ljava/security/KeyStore$Entry;", "B", "usesKeystoreSuffix", "z", "(Ljava/lang/Class;LC7/c;Lexpo/modules/securestore/SecureStoreOptions;ZZ)Ljava/security/KeyStore$Entry;", "v", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lh7/e;", "e", "()Lh7/e;", "D", "()Landroid/content/SharedPreferences;", "LC7/a;", "d", "LC7/a;", "mAESEncryptor", "Ljava/security/KeyStore;", "Ljava/security/KeyStore;", "keyStore", "LC7/b;", "f", "LC7/b;", "hybridAESEncryptor", "LB7/b;", "i", "LB7/b;", "authenticationHelper", "Landroid/content/Context;", "C", "()Landroid/content/Context;", "reactContext", "n", "a", "expo-secure-store_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class C0188i extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final C0329a mAESEncryptor = new C0329a();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private KeyStore keyStore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private C0330b hybridAESEncryptor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private C0181b authenticationHelper;

    /* JADX INFO: renamed from: B7.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f653a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f655c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f656d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ SecureStoreOptions f657e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, SecureStoreOptions secureStoreOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f655c = str;
            this.f656d = str2;
            this.f657e = secureStoreOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C0188i.this.new b(this.f655c, this.f656d, this.f657e, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f653a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                C0188i c0188i = C0188i.this;
                String str = this.f655c;
                String str2 = this.f656d;
                SecureStoreOptions secureStoreOptions = this.f657e;
                this.f653a = 1;
                if (c0188i.m717I(str, str2, secureStoreOptions, false, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: B7.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f658a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f660c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SecureStoreOptions f661d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, SecureStoreOptions secureStoreOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f660c = str;
            this.f661d = secureStoreOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C0188i.this.new c(this.f660c, this.f661d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f658a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            C0188i c0188i = C0188i.this;
            String str = this.f660c;
            SecureStoreOptions secureStoreOptions = this.f661d;
            this.f658a = 1;
            Object objM729x = c0188i.m729x(str, secureStoreOptions, this);
            return objM729x == objE ? objE : objM729x;
        }
    }

    /* JADX INFO: renamed from: B7.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final d f662a = new d();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e f663a = new e();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SecureStoreOptions.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function1 {
        public f() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws CodedException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[1];
            String str = (String) obj;
            try {
                C0188i.this.m728w(str, secureStoreOptions);
                return Unit.f30640a;
            } catch (CodedException e10) {
                throw e10;
            } catch (Exception e11) {
                throw new C0184e(e11.getMessage(), str, secureStoreOptions.getKeychainService(), e11);
            }
        }
    }

    /* JADX INFO: renamed from: B7.i$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final g f665a = new g();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h f666a = new h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final i f667a = new i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SecureStoreOptions.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f668a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f669b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C0188i f670c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC8486c interfaceC8486c, C0188i c0188i) {
            super(3, interfaceC8486c);
            this.f670c = c0188i;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            j jVar = new j(interfaceC8486c, this.f670c);
            jVar.f669b = objArr;
            return jVar.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws C0187h {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f668a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Object[] objArr = (Object[]) this.f669b;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[2];
                String str = (String) obj3;
                String str2 = (String) obj2;
                if (str == null) {
                    throw new C0187h();
                }
                C0188i c0188i = this.f670c;
                this.f668a = 1;
                if (c0188i.m717I(str, str2, secureStoreOptions, false, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: B7.i$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final k f671a = new k();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final l f672a = new l();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SecureStoreOptions.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f673a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f674b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C0188i f675c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC8486c interfaceC8486c, C0188i c0188i) {
            super(3, interfaceC8486c);
            this.f675c = c0188i;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            m mVar = new m(interfaceC8486c, this.f675c);
            mVar.f674b = objArr;
            return mVar.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f673a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Object[] objArr = (Object[]) this.f674b;
            Object obj2 = objArr[0];
            SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[1];
            C0188i c0188i = this.f675c;
            this.f673a = 1;
            Object objM729x = c0188i.m729x((String) obj2, secureStoreOptions, this);
            return objM729x == objE ? objE : objM729x;
        }
    }

    /* JADX INFO: renamed from: B7.i$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final n f676a = new n();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final o f677a = new o();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final p f678a = new p();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SecureStoreOptions.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class q implements Function1 {
        public q() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C0187h {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[2];
            String str = (String) obj2;
            String str2 = (String) obj;
            if (str == null) {
                throw new C0187h();
            }
            AbstractC2005j.m7751b(null, C0188i.this.new b(str, str2, secureStoreOptions, null), 1, null);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: B7.i$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class r implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final r f680a = new r();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class s implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final s f681a = new s();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(SecureStoreOptions.class);
        }
    }

    /* JADX INFO: renamed from: B7.i$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class t implements Function1 {
        public t() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            SecureStoreOptions secureStoreOptions = (SecureStoreOptions) objArr[1];
            return (String) AbstractC2005j.m7751b(null, C0188i.this.new c((String) obj, secureStoreOptions, null), 1, null);
        }
    }

    /* JADX INFO: renamed from: B7.i$u */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class u implements Function1 {
        public u() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            boolean z10;
            Intrinsics.checkNotNullParameter(it, "it");
            try {
                C0181b c0181b = C0188i.this.authenticationHelper;
                if (c0181b == null) {
                    Intrinsics.m34635t("authenticationHelper");
                    c0181b = null;
                }
                c0181b.m704b();
                z10 = true;
            } catch (C0180a unused) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: B7.i$v */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class v implements Function0 {
        public v() {
        }

        /* JADX INFO: renamed from: a */
        public final void m753a() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            C0188i.this.authenticationHelper = new C0181b(C0188i.this.m732C(), C0188i.this.mo29572a().m10372t());
            C0188i.this.hybridAESEncryptor = new C0330b(C0188i.this.m732C(), C0188i.this.mAESEncryptor);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            C0188i.this.keyStore = keyStore;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            m753a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: B7.i$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class w extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f685a;

        /* JADX INFO: renamed from: b */
        Object f686b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f687c;

        /* JADX INFO: renamed from: e */
        int f689e;

        w(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f687c = obj;
            this.f689e |= Integer.MIN_VALUE;
            return C0188i.this.m713E(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: B7.i$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class x extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f690a;

        /* JADX INFO: renamed from: b */
        Object f691b;

        /* JADX INFO: renamed from: c */
        Object f692c;

        /* JADX INFO: renamed from: d */
        Object f693d;

        /* JADX INFO: renamed from: e */
        Object f694e;

        /* JADX INFO: renamed from: f */
        boolean f695f;

        /* JADX INFO: renamed from: i */
        /* synthetic */ Object f696i;

        /* JADX INFO: renamed from: o */
        int f698o;

        x(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f696i = obj;
            this.f698o |= Integer.MIN_VALUE;
            return C0188i.this.m717I(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: A */
    private final KeyStore.Entry m711A(Class keyStoreEntryClass, InterfaceC0331c encryptor, SecureStoreOptions options) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        String strMo1229a = encryptor.mo1229a(options);
        KeyStore keyStore = this.keyStore;
        if (keyStore == null) {
            Intrinsics.m34635t("keyStore");
            keyStore = null;
        }
        if (!keyStore.containsAlias(encryptor.mo1229a(options))) {
            return null;
        }
        KeyStore keyStore2 = this.keyStore;
        if (keyStore2 == null) {
            Intrinsics.m34635t("keyStore");
            keyStore2 = null;
        }
        KeyStore.Entry entry = keyStore2.getEntry(strMo1229a, null);
        if (keyStoreEntryClass.isInstance(entry)) {
            return (KeyStore.Entry) keyStoreEntryClass.cast(entry);
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    private final KeyStore.Entry m712B(Class keyStoreEntryClass, InterfaceC0331c encryptor, SecureStoreOptions options, boolean requireAuthentication) throws C0186g, C0180a, NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entryM730y = m730y(keyStoreEntryClass, encryptor, options, requireAuthentication);
        if (entryM730y != null) {
            return entryM730y;
        }
        KeyStore keyStore = null;
        if (requireAuthentication) {
            C0181b c0181b = this.authenticationHelper;
            if (c0181b == null) {
                Intrinsics.m34635t("authenticationHelper");
                c0181b = null;
            }
            c0181b.m704b();
        }
        KeyStore keyStore2 = this.keyStore;
        if (keyStore2 == null) {
            Intrinsics.m34635t("keyStore");
        } else {
            keyStore = keyStore2;
        }
        return encryptor.mo1230b(keyStore, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: E */
    public final Object m713E(String str, SharedPreferences sharedPreferences, SecureStoreOptions secureStoreOptions, InterfaceC8486c interfaceC8486c) throws CodedException {
        w wVar;
        SecureStoreOptions secureStoreOptions2;
        String str2;
        SecureStoreOptions secureStoreOptions3;
        C0181b c0181b;
        C0181b c0181b2;
        C0188i c0188i = this;
        String str3 = str;
        if (interfaceC8486c instanceof w) {
            wVar = (w) interfaceC8486c;
            int i10 = wVar.f689e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wVar.f689e = i10 - Integer.MIN_VALUE;
            } else {
                wVar = c0188i.new w(interfaceC8486c);
            }
        } else {
            wVar = c0188i.new w(interfaceC8486c);
        }
        w wVar2 = wVar;
        Object obj = wVar2.f687c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = wVar2.f689e;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                String strM727v = c0188i.m727v(str3, secureStoreOptions.getKeychainService());
                String string = sharedPreferences.getString(str3, null);
                String string2 = sharedPreferences.getString(strM727v, null);
                if (string2 != null) {
                    string = string2;
                }
                if (string == null) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String strOptString = jSONObject.optString("scheme");
                    Intrinsics.m34619d(strOptString);
                    if (strOptString.length() <= 0) {
                        strOptString = null;
                    }
                    if (strOptString == null) {
                        throw new C0183d("Could not find the encryption scheme used for key: " + str3, str3, secureStoreOptions.getKeychainService(), null, 8, null);
                    }
                    secureStoreOptions2 = null;
                    boolean zOptBoolean = jSONObject.optBoolean("requireAuthentication", false);
                    boolean zOptBoolean2 = jSONObject.optBoolean("usesKeystoreSuffix", false);
                    try {
                        try {
                            try {
                                try {
                                    if (Intrinsics.m34617b(strOptString, "aes")) {
                                        secureStoreOptions3 = secureStoreOptions;
                                        c0188i = c0188i;
                                        try {
                                            KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) c0188i.m731z(KeyStore.SecretKeyEntry.class, c0188i.mAESEncryptor, secureStoreOptions3, zOptBoolean, zOptBoolean2);
                                            try {
                                                if (secretKeyEntry == null) {
                                                    Log.w("ExpoSecureStore", "An entry was found for key " + str3 + " under keychain " + secureStoreOptions3.getKeychainService() + ", but there is no corresponding KeyStore key. This situation occurs when the app is reinstalled. The value will be removed to avoid future errors. Returning null");
                                                    c0188i.m728w(str3, secureStoreOptions3);
                                                    return null;
                                                }
                                                C0329a c0329a = c0188i.mAESEncryptor;
                                                C0181b c0181b3 = c0188i.authenticationHelper;
                                                if (c0181b3 == null) {
                                                    Intrinsics.m34635t("authenticationHelper");
                                                    c0181b2 = null;
                                                } else {
                                                    c0181b2 = c0181b3;
                                                }
                                                wVar2.f685a = str3;
                                                wVar2.f686b = secureStoreOptions3;
                                                wVar2.f689e = 1;
                                                try {
                                                    Object objM1234f = c0329a.m1234f(str3, jSONObject, secretKeyEntry, secureStoreOptions3, c0181b2, wVar2);
                                                    if (objM1234f != objE) {
                                                        return objM1234f;
                                                    }
                                                } catch (BadPaddingException unused) {
                                                    str3 = str3;
                                                } catch (GeneralSecurityException e10) {
                                                    e = e10;
                                                    str3 = str3;
                                                    secureStoreOptions2 = secureStoreOptions;
                                                    str2 = str3;
                                                    throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    str3 = str3;
                                                    secureStoreOptions2 = secureStoreOptions;
                                                    str2 = str3;
                                                    throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                                }
                                            } catch (BadPaddingException unused2) {
                                            }
                                        } catch (BadPaddingException unused3) {
                                        }
                                        secureStoreOptions3 = secureStoreOptions;
                                        str2 = str3;
                                        Log.w("ExpoSecureStore", "Failed to decrypt the entry for " + str2 + " under keychain " + secureStoreOptions3.getKeychainService() + ". The entry in shared preferences is out of sync with the keystore. It will be removed, returning null.");
                                        c0188i.m728w(str2, secureStoreOptions3);
                                        return null;
                                    }
                                    if (Intrinsics.m34617b(strOptString, "hybrid")) {
                                        C0330b c0330b = c0188i.hybridAESEncryptor;
                                        if (c0330b == null) {
                                            Intrinsics.m34635t("hybridAESEncryptor");
                                            c0330b = null;
                                        }
                                        secureStoreOptions3 = secureStoreOptions;
                                        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) c0188i.m731z(KeyStore.PrivateKeyEntry.class, c0330b, secureStoreOptions3, zOptBoolean, zOptBoolean2);
                                        if (privateKeyEntry == null) {
                                            return null;
                                        }
                                        C0330b c0330b2 = c0188i.hybridAESEncryptor;
                                        if (c0330b2 == null) {
                                            try {
                                                Intrinsics.m34635t("hybridAESEncryptor");
                                                c0330b2 = null;
                                            } catch (BadPaddingException unused4) {
                                                c0188i = c0188i;
                                                str2 = str3;
                                                Log.w("ExpoSecureStore", "Failed to decrypt the entry for " + str2 + " under keychain " + secureStoreOptions3.getKeychainService() + ". The entry in shared preferences is out of sync with the keystore. It will be removed, returning null.");
                                                c0188i.m728w(str2, secureStoreOptions3);
                                                return null;
                                            }
                                        }
                                        C0181b c0181b4 = c0188i.authenticationHelper;
                                        if (c0181b4 == null) {
                                            Intrinsics.m34635t("authenticationHelper");
                                            c0181b = null;
                                        } else {
                                            c0181b = c0181b4;
                                        }
                                        wVar2.f685a = str3;
                                        wVar2.f686b = secureStoreOptions3;
                                        wVar2.f689e = 2;
                                        try {
                                            Object objM1237d = c0330b2.m1237d(str3, jSONObject, privateKeyEntry, secureStoreOptions3, c0181b, wVar2);
                                            if (objM1237d != objE) {
                                                return objM1237d;
                                            }
                                        } catch (BadPaddingException unused5) {
                                            str2 = str3;
                                        } catch (GeneralSecurityException e12) {
                                            e = e12;
                                            str2 = str3;
                                            secureStoreOptions2 = secureStoreOptions;
                                            throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                        } catch (Exception e13) {
                                            e = e13;
                                            str2 = str3;
                                            secureStoreOptions2 = secureStoreOptions;
                                            throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                        }
                                    } else {
                                        str2 = str3;
                                        try {
                                            throw new C0183d("The item for key " + str2 + " in SecureStore has an unknown encoding scheme " + strOptString + ")", str2, secureStoreOptions.getKeychainService(), null, 8, null);
                                        } catch (BadPaddingException unused6) {
                                        } catch (GeneralSecurityException e14) {
                                            e = e14;
                                            secureStoreOptions2 = secureStoreOptions;
                                            throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                        } catch (Exception e15) {
                                            e = e15;
                                            secureStoreOptions2 = secureStoreOptions;
                                            throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                        }
                                    }
                                    secureStoreOptions3 = secureStoreOptions;
                                    Log.w("ExpoSecureStore", "Failed to decrypt the entry for " + str2 + " under keychain " + secureStoreOptions3.getKeychainService() + ". The entry in shared preferences is out of sync with the keystore. It will be removed, returning null.");
                                    c0188i.m728w(str2, secureStoreOptions3);
                                    return null;
                                    return objE;
                                } catch (BadPaddingException unused7) {
                                    secureStoreOptions3 = secureStoreOptions;
                                }
                            } catch (GeneralSecurityException e16) {
                                e = e16;
                                str2 = str3;
                                throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                            } catch (Exception e17) {
                                e = e17;
                                str2 = str3;
                                throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                            }
                        } catch (GeneralSecurityException e18) {
                            e = e18;
                        } catch (Exception e19) {
                            e = e19;
                        }
                    } catch (BadPaddingException unused8) {
                        str2 = str3;
                    } catch (GeneralSecurityException e20) {
                        e = e20;
                        str2 = str3;
                    } catch (Exception e21) {
                        e = e21;
                        str2 = str3;
                    }
                } catch (JSONException e22) {
                    throw new C0183d("Could not parse the encrypted JSON item in SecureStore: " + e22.getMessage(), str3, secureStoreOptions.getKeychainService(), e22);
                }
            } else {
                if (i11 != 1 && i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SecureStoreOptions secureStoreOptions4 = (SecureStoreOptions) wVar2.f686b;
                String str4 = (String) wVar2.f685a;
                try {
                    AbstractC8209n.m35242b(obj);
                    return obj;
                } catch (BadPaddingException unused9) {
                    c0188i = c0188i;
                    str2 = str4;
                    secureStoreOptions3 = secureStoreOptions4;
                } catch (GeneralSecurityException e23) {
                    e = e23;
                    str2 = str4;
                    secureStoreOptions2 = secureStoreOptions4;
                    throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                } catch (Exception e24) {
                    e = e24;
                    str2 = str4;
                    secureStoreOptions2 = secureStoreOptions4;
                    throw new C0183d(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                }
            }
        } catch (KeyPermanentlyInvalidatedException unused10) {
            Log.w("ExpoSecureStore", "The requested key has been permanently invalidated. Returning null");
            return null;
        } catch (CodedException e25) {
            throw e25;
        }
    }

    /* JADX INFO: renamed from: F */
    private final void m714F(String keychainService) {
        SharedPreferences sharedPreferencesM733D = m733D();
        Map<String, ?> all = sharedPreferencesM733D.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            String str = value instanceof String ? (String) value : null;
            if (str != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String strOptString = jSONObject.optString("keystoreAlias");
                    if (strOptString != null && jSONObject.optBoolean("requireAuthentication", false) && Intrinsics.m34617b(keychainService, strOptString)) {
                        sharedPreferencesM733D.edit().remove(key).apply();
                        Log.w("ExpoSecureStore", "Removing entry: " + key + " due to the encryption key being deleted");
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private final void m715G(String keyStoreAlias, String keychainService) throws KeyStoreException {
        KeyStore keyStore = this.keyStore;
        if (keyStore == null) {
            Intrinsics.m34635t("keyStore");
            keyStore = null;
        }
        keyStore.deleteEntry(keyStoreAlias);
        m714F(keychainService);
    }

    /* JADX INFO: renamed from: H */
    private final boolean m716H(JSONObject encryptedItem, SharedPreferences prefs, String key, boolean requireAuthentication, String keychainService) throws JSONException, C0190k {
        encryptedItem.put("usesKeystoreSuffix", true);
        encryptedItem.put("keystoreAlias", keychainService);
        encryptedItem.put("requireAuthentication", requireAuthentication);
        String string = encryptedItem.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() != 0) {
            return prefs.edit().putString(key, string).commit();
        }
        throw new C0190k("Could not JSON-encode the encrypted item for SecureStore - the string " + string + " is null or empty", key, keychainService, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0181  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017b, code lost:
    
        if (m717I(r2, r3, r4, true, r8) == r11) goto L75;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x0181, please report this as an issue */
    /* JADX INFO: renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m717I(String str, String str2, SecureStoreOptions secureStoreOptions, boolean z10, InterfaceC8486c interfaceC8486c) throws CodedException {
        x xVar;
        String str3;
        x xVar2;
        String str4;
        String str5;
        SharedPreferences sharedPreferences;
        SecureStoreOptions secureStoreOptions2;
        String str6;
        Exception e10;
        GeneralSecurityException e11;
        String str7 = str2;
        SecureStoreOptions secureStoreOptions3 = secureStoreOptions;
        boolean z11 = z10;
        if (interfaceC8486c instanceof x) {
            xVar = (x) interfaceC8486c;
            int i10 = xVar.f698o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f698o = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(interfaceC8486c);
            }
        } else {
            xVar = new x(interfaceC8486c);
        }
        x xVar3 = xVar;
        Object obj = xVar3.f696i;
        Object objE = AbstractC8638b.m37196e();
        int i11 = xVar3.f698o;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                String strM727v = m727v(str, secureStoreOptions3.getKeychainService());
                SharedPreferences sharedPreferencesM733D = m733D();
                if (str7 == null) {
                    if (sharedPreferencesM733D.edit().putString(strM727v, null).commit()) {
                        return Unit.f30640a;
                    }
                    throw new C0190k("Could not write a null value to SecureStore", str, secureStoreOptions3.getKeychainService(), null, 8, null);
                }
                str3 = str;
                if (z11) {
                    try {
                        try {
                            m715G(this.mAESEncryptor.mo1231c(secureStoreOptions3, secureStoreOptions3.getRequireAuthentication()), secureStoreOptions3.getKeychainService());
                        } catch (KeyPermanentlyInvalidatedException e12) {
                            e = e12;
                            xVar2 = xVar3;
                            secureStoreOptions2 = secureStoreOptions3;
                            str6 = str3;
                            if (!z11) {
                                throw new C0185f("Encryption Failed. The key " + str6 + " has been permanently invalidated and cannot be reinitialized", str6, secureStoreOptions2.getKeychainService(), e);
                            }
                            Log.w("ExpoSecureStore", "Key has been invalidated, retrying with the key deleted");
                            xVar2.f690a = null;
                            xVar2.f691b = null;
                            xVar2.f692c = null;
                            xVar2.f693d = null;
                            xVar2.f694e = null;
                            xVar2.f698o = 2;
                        }
                    } catch (GeneralSecurityException e13) {
                        e11 = e13;
                        throw new C0185f(e11.getMessage(), str3, secureStoreOptions3.getKeychainService(), e11);
                    } catch (Exception e14) {
                        e10 = e14;
                        throw new C0190k(e10.getMessage(), str3, secureStoreOptions3.getKeychainService(), e10);
                    }
                }
                try {
                    KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) m712B(KeyStore.SecretKeyEntry.class, this.mAESEncryptor, secureStoreOptions3, secureStoreOptions3.getRequireAuthentication());
                    C0329a c0329a = this.mAESEncryptor;
                    boolean requireAuthentication = secureStoreOptions3.getRequireAuthentication();
                    String authenticationPrompt = secureStoreOptions3.getAuthenticationPrompt();
                    C0181b c0181b = this.authenticationHelper;
                    if (c0181b == null) {
                        Intrinsics.m34635t("authenticationHelper");
                        c0181b = null;
                    }
                    xVar3.f690a = str3;
                    xVar3.f691b = str7;
                    xVar3.f692c = secureStoreOptions3;
                    xVar3.f693d = strM727v;
                    xVar3.f694e = sharedPreferencesM733D;
                    xVar3.f695f = z11;
                    xVar3.f698o = 1;
                    xVar2 = xVar3;
                    try {
                        Object objM1232d = c0329a.m1232d(str7, secretKeyEntry, requireAuthentication, authenticationPrompt, c0181b, xVar2);
                        if (objM1232d != objE) {
                            str4 = str2;
                            str5 = strM727v;
                            obj = objM1232d;
                            sharedPreferences = sharedPreferencesM733D;
                        }
                    } catch (KeyPermanentlyInvalidatedException e15) {
                        e = e15;
                        str7 = str2;
                        secureStoreOptions2 = secureStoreOptions3;
                        str6 = str3;
                        if (!z11) {
                            throw new C0185f("Encryption Failed. The key " + str6 + " has been permanently invalidated and cannot be reinitialized", str6, secureStoreOptions2.getKeychainService(), e);
                        }
                        Log.w("ExpoSecureStore", "Key has been invalidated, retrying with the key deleted");
                        xVar2.f690a = null;
                        xVar2.f691b = null;
                        xVar2.f692c = null;
                        xVar2.f693d = null;
                        xVar2.f694e = null;
                        xVar2.f698o = 2;
                    }
                } catch (KeyPermanentlyInvalidatedException e16) {
                    e = e16;
                    xVar2 = xVar3;
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return Unit.f30640a;
            }
            boolean z12 = xVar3.f695f;
            sharedPreferences = (SharedPreferences) xVar3.f694e;
            str5 = (String) xVar3.f693d;
            SecureStoreOptions secureStoreOptions4 = (SecureStoreOptions) xVar3.f692c;
            str4 = (String) xVar3.f691b;
            String str8 = (String) xVar3.f690a;
            try {
                AbstractC8209n.m35242b(obj);
                z11 = z12;
                secureStoreOptions3 = secureStoreOptions4;
                str3 = str8;
                xVar2 = xVar3;
            } catch (KeyPermanentlyInvalidatedException e17) {
                e = e17;
                z11 = z12;
                secureStoreOptions2 = secureStoreOptions4;
                str7 = str4;
                str6 = str8;
                xVar2 = xVar3;
                if (!z11) {
                    throw new C0185f("Encryption Failed. The key " + str6 + " has been permanently invalidated and cannot be reinitialized", str6, secureStoreOptions2.getKeychainService(), e);
                }
                Log.w("ExpoSecureStore", "Key has been invalidated, retrying with the key deleted");
                xVar2.f690a = null;
                xVar2.f691b = null;
                xVar2.f692c = null;
                xVar2.f693d = null;
                xVar2.f694e = null;
                xVar2.f698o = 2;
            } catch (GeneralSecurityException e18) {
                e11 = e18;
                secureStoreOptions3 = secureStoreOptions4;
                str3 = str8;
                throw new C0185f(e11.getMessage(), str3, secureStoreOptions3.getKeychainService(), e11);
            } catch (Exception e19) {
                e10 = e19;
                secureStoreOptions3 = secureStoreOptions4;
                str3 = str8;
                throw new C0190k(e10.getMessage(), str3, secureStoreOptions3.getKeychainService(), e10);
            }
            try {
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("scheme", "aes");
                m716H(jSONObject, sharedPreferences, str5, secureStoreOptions3.getRequireAuthentication(), secureStoreOptions3.getKeychainService());
                if (sharedPreferences.contains(str3)) {
                    sharedPreferences.edit().remove(str3).apply();
                }
                return Unit.f30640a;
            } catch (KeyPermanentlyInvalidatedException e20) {
                e = e20;
                str7 = str4;
                secureStoreOptions2 = secureStoreOptions3;
                str6 = str3;
                if (!z11) {
                    throw new C0185f("Encryption Failed. The key " + str6 + " has been permanently invalidated and cannot be reinitialized", str6, secureStoreOptions2.getKeychainService(), e);
                }
                Log.w("ExpoSecureStore", "Key has been invalidated, retrying with the key deleted");
                xVar2.f690a = null;
                xVar2.f691b = null;
                xVar2.f692c = null;
                xVar2.f693d = null;
                xVar2.f694e = null;
                xVar2.f698o = 2;
            }
        } catch (CodedException e21) {
            throw e21;
        }
    }

    /* JADX INFO: renamed from: v */
    private final String m727v(String key, String keychainService) {
        return keychainService + "-" + key;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m728w(String key, SecureStoreOptions options) throws C0184e {
        SharedPreferences sharedPreferencesM733D = m733D();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(m732C());
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        if (!AbstractC0189j.m754a(sharedPreferencesM733D, defaultSharedPreferences, key, m727v(key, options.getKeychainService()))) {
            throw new C0184e("Could not delete the item from SecureStore", key, options.getKeychainService(), null, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final Object m729x(String str, SecureStoreOptions secureStoreOptions, InterfaceC8486c interfaceC8486c) {
        SharedPreferences sharedPreferencesM733D = m733D();
        if (sharedPreferencesM733D.contains(m727v(str, secureStoreOptions.getKeychainService()))) {
            return m713E(str, sharedPreferencesM733D, secureStoreOptions, interfaceC8486c);
        }
        if (sharedPreferencesM733D.contains(str)) {
            return m713E(str, sharedPreferencesM733D, secureStoreOptions, interfaceC8486c);
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    private final KeyStore.Entry m730y(Class keyStoreEntryClass, InterfaceC0331c encryptor, SecureStoreOptions options, boolean requireAuthentication) throws C0186g, NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        String strMo1231c = encryptor.mo1231c(options, requireAuthentication);
        KeyStore keyStore = this.keyStore;
        if (keyStore == null) {
            Intrinsics.m34635t("keyStore");
            keyStore = null;
        }
        if (!keyStore.containsAlias(strMo1231c)) {
            return null;
        }
        KeyStore keyStore2 = this.keyStore;
        if (keyStore2 == null) {
            Intrinsics.m34635t("keyStore");
            keyStore2 = null;
        }
        KeyStore.Entry entry = keyStore2.getEntry(strMo1231c, null);
        if (!keyStoreEntryClass.isInstance(entry)) {
            throw new C0186g("The entry for the keystore alias \"" + strMo1231c + "\" is not a " + keyStoreEntryClass.getSimpleName());
        }
        KeyStore.Entry entry2 = (KeyStore.Entry) keyStoreEntryClass.cast(entry);
        if (entry2 != null) {
            return entry2;
        }
        throw new C0186g("The entry for the keystore alias \"" + strMo1231c + "\" couldn't be cast to correct class");
    }

    /* JADX INFO: renamed from: z */
    private final KeyStore.Entry m731z(Class keyStoreEntryClass, InterfaceC0331c encryptor, SecureStoreOptions options, boolean requireAuthentication, boolean usesKeystoreSuffix) {
        return usesKeystoreSuffix ? m730y(keyStoreEntryClass, encryptor, options, requireAuthentication) : m711A(keyStoreEntryClass, encryptor, options);
    }

    /* JADX INFO: renamed from: C */
    public Context m732C() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: renamed from: D */
    public final SharedPreferences m733D() {
        SharedPreferences sharedPreferences = m732C().getSharedPreferences("SecureStore", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        Object objM35233b3;
        Object objM35233b4;
        Object objM35233b5;
        Object objM35233b6;
        Object objM35233b7;
        Object objM35233b8;
        Object objM35233b9;
        Object objM35233b10;
        Object objM35233b11;
        Object objM35233b12;
        AbstractC6175g c6182n;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoSecureStore");
            C6170b c6170bM29942b = c6741d.m29942b("setValueWithKeyAsync");
            String strM26476c = c6170bM29942b.m26476c();
            InterfaceC8764W interfaceC8764WM26475b = c6170bM29942b.m26475b();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), g.f665a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM26475b);
            }
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), h.f666a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM26475b);
            }
            C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SecureStoreOptions.class), Boolean.FALSE));
            if (c8770b3 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(SecureStoreOptions.class, false, SecureStoreOptions.C6325a.f24014b)), i.f667a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(SecureStoreOptions.class));
                }
                c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM26475b);
            }
            c6170bM29942b.m26477d(new C6184p(strM26476c, new C8770b[]{c8770b, c8770b2, c8770b3}, new j(null, this)));
            C6170b c6170bM29942b2 = c6741d.m29942b("getValueWithKeyAsync");
            String strM26476c2 = c6170bM29942b2.m26476c();
            InterfaceC8764W interfaceC8764WM26475b2 = c6170bM29942b2.m26475b();
            C8770b c8770b4 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b4 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), k.f671a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b4 = new C8770b(c8884dM38013c4, interfaceC8764WM26475b2);
            }
            C8770b c8770b5 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SecureStoreOptions.class), Boolean.FALSE));
            if (c8770b5 == null) {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(SecureStoreOptions.class, false, SecureStoreOptions.C6325a.f24014b)), l.f672a));
                } catch (Throwable th5) {
                    C8208m.a aVar10 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (C8208m.m35237f(objM35233b5)) {
                    objM35233b5 = null;
                }
                C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                if (c8884dM38013c5 == null) {
                    c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34609l(SecureStoreOptions.class));
                }
                c8770b5 = new C8770b(c8884dM38013c5, interfaceC8764WM26475b2);
            }
            c6170bM29942b2.m26477d(new C6184p(strM26476c2, new C8770b[]{c8770b4, c8770b5}, new m(null, this)));
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b6 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b6 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), n.f676a));
                } catch (Throwable th6) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b6 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m);
            }
            C8770b c8770b7 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b7 == null) {
                try {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), o.f677a));
                } catch (Throwable th7) {
                    C8208m.a aVar14 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                }
                if (C8208m.m35237f(objM35233b7)) {
                    objM35233b7 = null;
                }
                C8884d c8884dM38013c7 = (C8884d) objM35233b7;
                if (c8884dM38013c7 == null) {
                    c8884dM38013c7 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b7 = new C8770b(c8884dM38013c7, interfaceC8764WM29952m);
            }
            C8770b c8770b8 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SecureStoreOptions.class), Boolean.FALSE));
            if (c8770b8 == null) {
                try {
                    C8208m.a aVar15 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(SecureStoreOptions.class, false, SecureStoreOptions.C6325a.f24014b)), p.f678a));
                } catch (Throwable th8) {
                    C8208m.a aVar16 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(AbstractC8209n.m35241a(th8));
                }
                if (C8208m.m35237f(objM35233b8)) {
                    objM35233b8 = null;
                }
                C8884d c8884dM38013c8 = (C8884d) objM35233b8;
                if (c8884dM38013c8 == null) {
                    c8884dM38013c8 = AbstractC8887g.m38013c(C8010F.m34609l(SecureStoreOptions.class));
                }
                c8770b8 = new C8770b(c8884dM38013c8, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr = {c8770b6, c8770b7, c8770b8};
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Unit.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Unit.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d.m29955p().put("setValueWithKeySync", new C6186r("setValueWithKeySync", c8770bArr, c8760s, new q()));
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b9 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b9 == null) {
                try {
                    C8208m.a aVar17 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), r.f680a));
                } catch (Throwable th9) {
                    C8208m.a aVar18 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(AbstractC8209n.m35241a(th9));
                }
                if (C8208m.m35237f(objM35233b9)) {
                    objM35233b9 = null;
                }
                C8884d c8884dM38013c9 = (C8884d) objM35233b9;
                if (c8884dM38013c9 == null) {
                    c8884dM38013c9 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b9 = new C8770b(c8884dM38013c9, interfaceC8764WM29952m2);
            }
            C8770b c8770b10 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SecureStoreOptions.class), Boolean.FALSE));
            if (c8770b10 == null) {
                try {
                    C8208m.a aVar19 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(SecureStoreOptions.class, false, SecureStoreOptions.C6325a.f24014b)), s.f681a));
                } catch (Throwable th10) {
                    C8208m.a aVar20 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(AbstractC8209n.m35241a(th10));
                }
                if (C8208m.m35237f(objM35233b10)) {
                    objM35233b10 = null;
                }
                C8884d c8884dM38013c10 = (C8884d) objM35233b10;
                if (c8884dM38013c10 == null) {
                    c8884dM38013c10 = AbstractC8887g.m38013c(C8010F.m34609l(SecureStoreOptions.class));
                }
                c8770b10 = new C8770b(c8884dM38013c10, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr2 = {c8770b9, c8770b10};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s3 = (C8760S) c8762u2.m37531a().get(String.class);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(String.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(String.class, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u2.m37531a().put(String.class, c8760s4);
                c8760s3 = c8760s4;
            }
            c6741d.m29955p().put("getValueWithKeySync", new C6186r("getValueWithKeySync", c8770bArr2, c8760s3, new t()));
            InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
            C8770b c8770b11 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b11 == null) {
                try {
                    C8208m.a aVar21 = C8208m.f31136b;
                    objM35233b11 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), d.f662a));
                } catch (Throwable th11) {
                    C8208m.a aVar22 = C8208m.f31136b;
                    objM35233b11 = C8208m.m35233b(AbstractC8209n.m35241a(th11));
                }
                if (C8208m.m35237f(objM35233b11)) {
                    objM35233b11 = null;
                }
                C8884d c8884dM38013c11 = (C8884d) objM35233b11;
                if (c8884dM38013c11 == null) {
                    c8884dM38013c11 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b11 = new C8770b(c8884dM38013c11, interfaceC8764WM29952m3);
            }
            C8770b c8770b12 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(SecureStoreOptions.class), Boolean.FALSE));
            if (c8770b12 == null) {
                try {
                    C8208m.a aVar23 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(SecureStoreOptions.class, false, SecureStoreOptions.C6325a.f24014b)), e.f663a));
                } catch (Throwable th12) {
                    C8208m.a aVar24 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(AbstractC8209n.m35241a(th12));
                }
                if (C8208m.m35237f(objM35233b12)) {
                    objM35233b12 = null;
                }
                C8884d c8884dM38013c12 = (C8884d) objM35233b12;
                if (c8884dM38013c12 == null) {
                    c8884dM38013c12 = AbstractC8887g.m38013c(C8010F.m34609l(SecureStoreOptions.class));
                }
                c8770b12 = new C8770b(c8884dM38013c12, interfaceC8764WM29952m3);
            }
            C8770b[] c8770bArr3 = {c8770b11, c8770b12};
            f fVar = new f();
            if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                c6182n = new C6180l("deleteValueWithKeyAsync", c8770bArr3, fVar);
            } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                c6182n = new C6176h("deleteValueWithKeyAsync", c8770bArr3, fVar);
            } else if (Intrinsics.m34617b(Unit.class, Double.TYPE)) {
                c6182n = new C6177i("deleteValueWithKeyAsync", c8770bArr3, fVar);
            } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                c6182n = new C6178j("deleteValueWithKeyAsync", c8770bArr3, fVar);
            } else {
                c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("deleteValueWithKeyAsync", c8770bArr3, fVar) : new C6187s("deleteValueWithKeyAsync", c8770bArr3, fVar);
            }
            c6741d.m29950k().put("deleteValueWithKeyAsync", c6182n);
            C8770b[] c8770bArr4 = new C8770b[0];
            C8762U c8762u3 = C8762U.f32813a;
            C8760S c8760s5 = (C8760S) c8762u3.m37531a().get(Object.class);
            if (c8760s5 == null) {
                InterfaceC8749G interfaceC8749GM37529a3 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a3 == null) {
                    interfaceC8749GM37529a3 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s6 = new C8760S(interfaceC8749GM37529a3);
                c8762u3.m37531a().put(Object.class, c8760s6);
                c8760s5 = c8760s6;
            }
            c6741d.m29955p().put("canUseBiometricAuthentication", new C6186r("canUseBiometricAuthentication", c8770bArr4, c8760s5, new u()));
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_CREATE;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new v()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th13) {
            AbstractC9476a.m40300d();
            throw th13;
        }
    }
}
