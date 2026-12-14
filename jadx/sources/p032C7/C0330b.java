package p032C7;

import android.content.Context;
import android.util.Base64;
import expo.modules.securestore.SecureStoreOptions;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p020B7.C0181b;
import p020B7.C0186g;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: C7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0330b implements InterfaceC0331c {

    /* JADX INFO: renamed from: d */
    public static final a f1274d = new a(null);

    /* JADX INFO: renamed from: a */
    private Context f1275a;

    /* JADX INFO: renamed from: b */
    private final C0329a f1276b;

    /* JADX INFO: renamed from: c */
    private final SecureRandom f1277c;

    /* JADX INFO: renamed from: C7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0330b(Context mContext, C0329a mAESEncryptor) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mAESEncryptor, "mAESEncryptor");
        this.f1275a = mContext;
        this.f1276b = mAESEncryptor;
        this.f1277c = new SecureRandom();
    }

    /* JADX INFO: renamed from: e */
    private final Cipher m1236e() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
        return cipher;
    }

    @Override // p032C7.InterfaceC0331c
    /* JADX INFO: renamed from: a */
    public String mo1229a(SecureStoreOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return "RSA/None/PKCS1Padding:" + options.getKeychainService();
    }

    @Override // p032C7.InterfaceC0331c
    /* JADX INFO: renamed from: c */
    public String mo1231c(SecureStoreOptions options, boolean z10) {
        Intrinsics.checkNotNullParameter(options, "options");
        String str = z10 ? "keystoreAuthenticated" : "keystoreUnauthenticated";
        return mo1229a(options) + ":" + str;
    }

    /* JADX INFO: renamed from: d */
    public Object m1237d(String str, JSONObject jSONObject, KeyStore.PrivateKeyEntry privateKeyEntry, SecureStoreOptions secureStoreOptions, C0181b c0181b, InterfaceC8486c interfaceC8486c) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bArrDecode = Base64.decode(jSONObject.getString("esk"), 0);
        Cipher cipherM1236e = m1236e();
        cipherM1236e.init(2, privateKeyEntry.getPrivateKey());
        return this.f1276b.m1234f(str, jSONObject, new KeyStore.SecretKeyEntry(new SecretKeySpec(cipherM1236e.doFinal(bArrDecode), "AES")), secureStoreOptions, c0181b, interfaceC8486c);
    }

    @Override // p032C7.InterfaceC0331c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public KeyStore.PrivateKeyEntry mo1230b(KeyStore keyStore, SecureStoreOptions options) throws C0186g {
        Intrinsics.checkNotNullParameter(keyStore, "keyStore");
        Intrinsics.checkNotNullParameter(options, "options");
        throw new C0186g("Tried to initialize HybridAESEncryptor key store entry on Android SDK >= 23. This shouldn't happen. If you see this message report an issue at https://github.com/expo/expo.");
    }
}
