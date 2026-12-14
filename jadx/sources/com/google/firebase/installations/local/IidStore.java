package com.google.firebase.installations.local;

import android.util.Base64;
import android.util.Log;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.FirebaseApp;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.messaging.FirebaseMessaging;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import p288Y.AbstractC2895f;
import p288Y.AbstractC2898i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class IidStore {
    private static final String IID_SHARED_PREFS_NAME = "com.google.android.gms.appid";
    private static final String JSON_ENCODED_PREFIX = "{";
    private static final String JSON_TOKEN_KEY = "token";
    private static final String STORE_KEY_SEPARATOR = "|";
    private static final String STORE_KEY_TOKEN_PREFIX = "|T|";
    private final String defaultSenderId;
    private final JavaDataStorage iidDataStore;
    private static final AbstractC2895f.a STORE_KEY_PUB = AbstractC2898i.m11341g("|S||P|");
    private static final AbstractC2895f.a STORE_KEY_ID = AbstractC2898i.m11341g("|S|id");
    private static final String[] ALLOWABLE_SCOPES = {"*", FirebaseMessaging.INSTANCE_ID_SCOPE, CodePackage.GCM, ""};

    public IidStore(FirebaseApp firebaseApp) {
        this.iidDataStore = new JavaDataStorage(firebaseApp.getApplicationContext(), IID_SHARED_PREFS_NAME);
        this.defaultSenderId = getDefaultSenderId(firebaseApp);
    }

    private AbstractC2895f.a createTokenKey(String str, String str2) {
        return AbstractC2898i.m11341g(STORE_KEY_TOKEN_PREFIX + str + STORE_KEY_SEPARATOR + str2);
    }

    private static String getDefaultSenderId(FirebaseApp firebaseApp) {
        String gcmSenderId = firebaseApp.getOptions().getGcmSenderId();
        if (gcmSenderId != null) {
            return gcmSenderId;
        }
        String applicationId = firebaseApp.getOptions().getApplicationId();
        if (!applicationId.startsWith("1:") && !applicationId.startsWith("2:")) {
            return applicationId;
        }
        String[] strArrSplit = applicationId.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private static String getIdFromPublicKey(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & JfifUtil.MARKER_FIRST_BYTE);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private String parseIidTokenFromJson(String str) {
        try {
            return new JSONObject(str).getString(JSON_TOKEN_KEY);
        } catch (JSONException unused) {
            return null;
        }
    }

    private PublicKey parseKey(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
            Log.w("ContentValues", "Invalid key stored " + e10);
            return null;
        }
    }

    private String readInstanceIdFromLocalStorage() {
        return (String) this.iidDataStore.getSync(STORE_KEY_ID, null);
    }

    private String readPublicKeyFromLocalStorageAndCalculateInstanceId() {
        PublicKey key;
        String str = (String) this.iidDataStore.getSync(STORE_KEY_PUB, null);
        if (str == null || (key = parseKey(str)) == null) {
            return null;
        }
        return getIdFromPublicKey(key);
    }

    public String readIid() {
        String instanceIdFromLocalStorage = readInstanceIdFromLocalStorage();
        return instanceIdFromLocalStorage != null ? instanceIdFromLocalStorage : readPublicKeyFromLocalStorageAndCalculateInstanceId();
    }

    public String readToken() {
        for (String str : ALLOWABLE_SCOPES) {
            String str2 = (String) this.iidDataStore.getSync(createTokenKey(this.defaultSenderId, str), null);
            if (str2 != null && !str2.isEmpty()) {
                return str2.startsWith(JSON_ENCODED_PREFIX) ? parseIidTokenFromJson(str2) : str2;
            }
        }
        return null;
    }

    public IidStore(JavaDataStorage javaDataStorage, String str) {
        this.iidDataStore = javaDataStorage;
        this.defaultSenderId = str;
    }
}
