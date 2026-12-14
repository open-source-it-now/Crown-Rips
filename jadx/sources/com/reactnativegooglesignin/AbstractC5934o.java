package com.reactnativegooglesignin;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;

/* JADX INFO: renamed from: com.reactnativegooglesignin.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5934o {
    /* JADX INFO: renamed from: a */
    static Scope[] m25365a(ReadableArray readableArray) {
        int size = readableArray.size();
        Scope[] scopeArr = new Scope[size];
        for (int i10 = 0; i10 < size; i10++) {
            scopeArr[i10] = new Scope(readableArray.getString(i10));
        }
        return scopeArr;
    }

    /* JADX INFO: renamed from: b */
    public static int m25366b(Task task) {
        Exception exception = task.getException();
        if (exception instanceof ApiException) {
            return ((ApiException) exception).getStatusCode();
        }
        return 8;
    }

    /* JADX INFO: renamed from: c */
    static GoogleSignInOptions m25367c(Scope[] scopeArr, String str, boolean z10, boolean z11, String str2, String str3) {
        GoogleSignInOptions.Builder builderRequestScopes = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestScopes(new Scope(Scopes.EMAIL), scopeArr);
        if (str != null && !str.isEmpty()) {
            builderRequestScopes.requestIdToken(str);
            if (z10) {
                builderRequestScopes.requestServerAuthCode(str, z11);
            }
        }
        if (str2 != null && !str2.isEmpty()) {
            builderRequestScopes.setAccountName(str2);
        }
        if (str3 != null && !str3.isEmpty()) {
            builderRequestScopes.setHostedDomain(str3);
        }
        return builderRequestScopes.build();
    }

    /* JADX INFO: renamed from: d */
    static WritableMap m25368d(GoogleSignInAccount googleSignInAccount) {
        Uri photoUrl = googleSignInAccount.getPhotoUrl();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", googleSignInAccount.getId());
        writableMapCreateMap.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, googleSignInAccount.getDisplayName());
        writableMapCreateMap.putString("givenName", googleSignInAccount.getGivenName());
        writableMapCreateMap.putString("familyName", googleSignInAccount.getFamilyName());
        writableMapCreateMap.putString(Scopes.EMAIL, googleSignInAccount.getEmail());
        writableMapCreateMap.putString("photo", photoUrl != null ? photoUrl.toString() : null);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("user", writableMapCreateMap);
        writableMapCreateMap2.putString("idToken", googleSignInAccount.getIdToken());
        writableMapCreateMap2.putString("serverAuthCode", googleSignInAccount.getServerAuthCode());
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<Scope> it = googleSignInAccount.getGrantedScopes().iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(it.next().toString());
        }
        writableMapCreateMap2.putArray("scopes", writableArrayCreateArray);
        return writableMapCreateMap2;
    }

    /* JADX INFO: renamed from: e */
    static String m25369e(ReadableArray readableArray) {
        StringBuilder sb2 = new StringBuilder("oauth2:");
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            sb2.append(readableArray.getString(i10));
            sb2.append(" ");
        }
        return sb2.toString().trim();
    }
}
