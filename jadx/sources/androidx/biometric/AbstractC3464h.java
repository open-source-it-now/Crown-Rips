package androidx.biometric;

import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import p048E.C0499a;

/* JADX INFO: renamed from: androidx.biometric.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3464h {

    /* JADX INFO: renamed from: androidx.biometric.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static KeyGenParameterSpec m14012a(KeyGenParameterSpec.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: b */
        static KeyGenParameterSpec.Builder m14013b(String str, int i10) {
            return new KeyGenParameterSpec.Builder(str, i10);
        }

        /* JADX INFO: renamed from: c */
        static void m14014c(KeyGenerator keyGenerator, KeyGenParameterSpec keyGenParameterSpec) throws InvalidAlgorithmParameterException {
            keyGenerator.init(keyGenParameterSpec);
        }

        /* JADX INFO: renamed from: d */
        static void m14015d(KeyGenParameterSpec.Builder builder) {
            builder.setBlockModes("CBC");
        }

        /* JADX INFO: renamed from: e */
        static void m14016e(KeyGenParameterSpec.Builder builder) {
            builder.setEncryptionPaddings("PKCS7Padding");
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        /* JADX INFO: renamed from: a */
        static android.hardware.biometrics.BiometricPrompt.CryptoObject m14017a(Signature signature) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(signature);
        }

        /* JADX INFO: renamed from: b */
        static android.hardware.biometrics.BiometricPrompt.CryptoObject m14018b(Cipher cipher) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(cipher);
        }

        /* JADX INFO: renamed from: c */
        static android.hardware.biometrics.BiometricPrompt.CryptoObject m14019c(Mac mac) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(mac);
        }

        /* JADX INFO: renamed from: d */
        static Cipher m14020d(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getCipher();
        }

        /* JADX INFO: renamed from: e */
        static Mac m14021e(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getMac();
        }

        /* JADX INFO: renamed from: f */
        static Signature m14022f(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getSignature();
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {
        /* JADX INFO: renamed from: a */
        static android.hardware.biometrics.BiometricPrompt.CryptoObject m14023a(IdentityCredential identityCredential) {
            return new android.hardware.biometrics.BiometricPrompt.CryptoObject(identityCredential);
        }

        /* JADX INFO: renamed from: b */
        static IdentityCredential m14024b(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getIdentityCredential();
        }
    }

    /* JADX INFO: renamed from: a */
    static BiometricPrompt.C3455c m14007a() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder builderM14013b = a.m14013b("androidxBiometric", 3);
            a.m14015d(builderM14013b);
            a.m14016e(builderM14013b);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            a.m14014c(keyGenerator, a.m14012a(builderM14013b));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new BiometricPrompt.C3455c(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e10) {
            Log.w("CryptoObjectUtils", "Failed to create fake crypto object.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    static BiometricPrompt.C3455c m14008b(android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObject) {
        IdentityCredential identityCredentialM14024b;
        if (cryptoObject == null) {
            return null;
        }
        Cipher cipherM14020d = b.m14020d(cryptoObject);
        if (cipherM14020d != null) {
            return new BiometricPrompt.C3455c(cipherM14020d);
        }
        Signature signatureM14022f = b.m14022f(cryptoObject);
        if (signatureM14022f != null) {
            return new BiometricPrompt.C3455c(signatureM14022f);
        }
        Mac macM14021e = b.m14021e(cryptoObject);
        if (macM14021e != null) {
            return new BiometricPrompt.C3455c(macM14021e);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredentialM14024b = c.m14024b(cryptoObject)) == null) {
            return null;
        }
        return new BiometricPrompt.C3455c(identityCredentialM14024b);
    }

    /* JADX INFO: renamed from: c */
    static BiometricPrompt.C3455c m14009c(C0499a.e eVar) {
        if (eVar == null) {
            return null;
        }
        Cipher cipherM2026a = eVar.m2026a();
        if (cipherM2026a != null) {
            return new BiometricPrompt.C3455c(cipherM2026a);
        }
        Signature signatureM2028c = eVar.m2028c();
        if (signatureM2028c != null) {
            return new BiometricPrompt.C3455c(signatureM2028c);
        }
        Mac macM2027b = eVar.m2027b();
        if (macM2027b != null) {
            return new BiometricPrompt.C3455c(macM2027b);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    static android.hardware.biometrics.BiometricPrompt.CryptoObject m14010d(BiometricPrompt.C3455c c3455c) {
        IdentityCredential identityCredentialM13852b;
        if (c3455c == null) {
            return null;
        }
        Cipher cipherM13851a = c3455c.m13851a();
        if (cipherM13851a != null) {
            return b.m14018b(cipherM13851a);
        }
        Signature signatureM13854d = c3455c.m13854d();
        if (signatureM13854d != null) {
            return b.m14017a(signatureM13854d);
        }
        Mac macM13853c = c3455c.m13853c();
        if (macM13853c != null) {
            return b.m14019c(macM13853c);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredentialM13852b = c3455c.m13852b()) == null) {
            return null;
        }
        return c.m14023a(identityCredentialM13852b);
    }

    /* JADX INFO: renamed from: e */
    static C0499a.e m14011e(BiometricPrompt.C3455c c3455c) {
        if (c3455c == null) {
            return null;
        }
        Cipher cipherM13851a = c3455c.m13851a();
        if (cipherM13851a != null) {
            return new C0499a.e(cipherM13851a);
        }
        Signature signatureM13854d = c3455c.m13854d();
        if (signatureM13854d != null) {
            return new C0499a.e(signatureM13854d);
        }
        Mac macM13853c = c3455c.m13853c();
        if (macM13853c != null) {
            return new C0499a.e(macM13853c);
        }
        if (Build.VERSION.SDK_INT >= 30 && c3455c.m13852b() != null) {
            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
        }
        return null;
    }
}
