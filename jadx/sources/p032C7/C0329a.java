package p032C7;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.stats.CodePackage;
import expo.modules.securestore.SecureStoreOptions;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p020B7.C0180a;
import p020B7.C0181b;
import p020B7.C0183d;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: C7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0329a implements InterfaceC0331c {

    /* JADX INFO: renamed from: a */
    public static final a f1264a = new a(null);

    /* JADX INFO: renamed from: C7.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: C7.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f1265a;

        /* JADX INFO: renamed from: b */
        Object f1266b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f1267c;

        /* JADX INFO: renamed from: e */
        int f1269e;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f1267c = obj;
            this.f1269e |= Integer.MIN_VALUE;
            return C0329a.this.m1232d(null, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: C7.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f1270a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f1271b;

        /* JADX INFO: renamed from: d */
        int f1273d;

        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f1271b = obj;
            this.f1273d |= Integer.MIN_VALUE;
            return C0329a.this.m1234f(null, null, null, null, null, this);
        }
    }

    @Override // p032C7.InterfaceC0331c
    /* JADX INFO: renamed from: a */
    public String mo1229a(SecureStoreOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return "AES/GCM/NoPadding:" + options.getKeychainService();
    }

    @Override // p032C7.InterfaceC0331c
    /* JADX INFO: renamed from: c */
    public String mo1231c(SecureStoreOptions options, boolean z10) {
        Intrinsics.checkNotNullParameter(options, "options");
        String str = z10 ? "keystoreAuthenticated" : "keystoreUnauthenticated";
        return mo1229a(options) + ":" + str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public Object m1232d(String str, KeyStore.SecretKeyEntry secretKeyEntry, boolean z10, String str2, C0181b c0181b, InterfaceC8486c interfaceC8486c) throws NoSuchPaddingException, C0180a, NoSuchAlgorithmException, InvalidKeyException {
        b bVar;
        GCMParameterSpec gCMParameterSpec;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f1269e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f1269e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        Object objM705c = bVar.f1267c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f1269e;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM705c);
            Key secretKey = secretKeyEntry.getSecretKey();
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            gCMParameterSpec = (GCMParameterSpec) cipher.getParameters().getParameterSpec(GCMParameterSpec.class);
            Intrinsics.m34619d(cipher);
            bVar.f1265a = str;
            bVar.f1266b = gCMParameterSpec;
            bVar.f1269e = 1;
            objM705c = c0181b.m705c(cipher, z10, str2, bVar);
            if (objM705c == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            GCMParameterSpec gCMParameterSpec2 = (GCMParameterSpec) bVar.f1266b;
            String str3 = (String) bVar.f1265a;
            AbstractC8209n.m35242b(objM705c);
            gCMParameterSpec = gCMParameterSpec2;
            str = str3;
        }
        Intrinsics.m34619d(gCMParameterSpec);
        return m1233e(str, (Cipher) objM705c, gCMParameterSpec);
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m1233e(String plaintextValue, Cipher cipher, GCMParameterSpec gcmSpec) throws JSONException {
        Intrinsics.checkNotNullParameter(plaintextValue, "plaintextValue");
        Intrinsics.checkNotNullParameter(cipher, "cipher");
        Intrinsics.checkNotNullParameter(gcmSpec, "gcmSpec");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = plaintextValue.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 2);
        String strEncodeToString2 = Base64.encodeToString(gcmSpec.getIV(), 2);
        JSONObject jSONObjectPut = new JSONObject().put("ct", strEncodeToString).put("iv", strEncodeToString2).put("tlen", gcmSpec.getTLen());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public Object m1234f(String str, JSONObject jSONObject, KeyStore.SecretKeyEntry secretKeyEntry, SecureStoreOptions secureStoreOptions, C0181b c0181b, InterfaceC8486c interfaceC8486c) throws BadPaddingException, JSONException, NoSuchPaddingException, C0183d, IllegalBlockSizeException, C0180a, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        c cVar;
        byte[] bArr;
        if (interfaceC8486c instanceof c) {
            cVar = (c) interfaceC8486c;
            int i10 = cVar.f1273d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f1273d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC8486c);
            }
        } else {
            cVar = new c(interfaceC8486c);
        }
        Object obj = cVar.f1271b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = cVar.f1273d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            String string = jSONObject.getString("ct");
            String string2 = jSONObject.getString("iv");
            int i12 = jSONObject.getInt("tlen");
            byte[] bArrDecode = Base64.decode(string, 0);
            AlgorithmParameterSpec gCMParameterSpec = new GCMParameterSpec(i12, Base64.decode(string2, 0));
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            boolean zOptBoolean = jSONObject.optBoolean("requireAuthentication");
            if (i12 < 96) {
                throw new C0183d("Authentication tag length must be at least 96 bits long", str, secureStoreOptions.getKeychainService(), null, 8, null);
            }
            cipher.init(2, secretKeyEntry.getSecretKey(), gCMParameterSpec);
            Intrinsics.m34619d(cipher);
            String authenticationPrompt = secureStoreOptions.getAuthenticationPrompt();
            cVar.f1270a = bArrDecode;
            cVar.f1273d = 1;
            Object objM705c = c0181b.m705c(cipher, zOptBoolean, authenticationPrompt, cVar);
            if (objM705c == objE) {
                return objE;
            }
            bArr = bArrDecode;
            obj = objM705c;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArr = (byte[]) cVar.f1270a;
            AbstractC8209n.m35242b(obj);
        }
        byte[] bArrDoFinal = ((Cipher) obj).doFinal(bArr);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        return new String(bArrDoFinal, UTF_8);
    }

    @Override // p032C7.InterfaceC0331c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public KeyStore.SecretKeyEntry mo1230b(KeyStore keyStore, SecureStoreOptions options) throws NoSuchAlgorithmException, KeyStoreException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        Intrinsics.checkNotNullParameter(keyStore, "keyStore");
        Intrinsics.checkNotNullParameter(options, "options");
        String strMo1231c = mo1231c(options, options.getRequireAuthentication());
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strMo1231c, 3).setKeySize(UserVerificationMethods.USER_VERIFY_HANDPRINT).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(options.getRequireAuthentication()).build();
        Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", keyStore.getProvider());
        keyGenerator.init(keyGenParameterSpecBuild);
        keyGenerator.generateKey();
        KeyStore.Entry entry = keyStore.getEntry(strMo1231c, null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            return secretKeyEntry;
        }
        throw new UnrecoverableEntryException("Could not retrieve the newly generated secret key entry");
    }
}
