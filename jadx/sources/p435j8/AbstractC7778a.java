package p435j8;

import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import io.invertase.firebase.app.NativeRNFBTurboApp;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: j8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7778a {
    /* JADX INFO: renamed from: a */
    public static Map m33820a(FirebaseApp firebaseApp) {
        String name = firebaseApp.getName();
        FirebaseOptions options = firebaseApp.getOptions();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, name);
        map3.put("automaticDataCollectionEnabled", Boolean.valueOf(firebaseApp.isDataCollectionDefaultEnabled()));
        map2.put("apiKey", options.getApiKey());
        map2.put("appId", options.getApplicationId());
        map2.put("projectId", options.getProjectId());
        map2.put("databaseURL", options.getDatabaseUrl());
        map2.put("measurementId", options.getGaTrackingId());
        map2.put("messagingSenderId", options.getGcmSenderId());
        map2.put("storageBucket", options.getStorageBucket());
        String str = NativeRNFBTurboApp.authDomains.get(name);
        if (str != null) {
            map2.put("authDomain", str);
        }
        map.put("options", map2);
        map.put("appConfig", map3);
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static WritableMap m33821b(FirebaseApp firebaseApp) {
        return Arguments.makeNativeMap((Map<String, ? extends Object>) m33820a(firebaseApp));
    }

    /* JADX INFO: renamed from: c */
    public static FirebaseApp m33822c(ReadableMap readableMap, ReadableMap readableMap2, Context context) {
        FirebaseOptions.Builder builder = new FirebaseOptions.Builder();
        String string = readableMap2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        builder.setApiKey(readableMap.getString("apiKey"));
        builder.setApplicationId(readableMap.getString("appId"));
        builder.setProjectId(readableMap.getString("projectId"));
        builder.setDatabaseUrl(readableMap.getString("databaseURL"));
        if (readableMap.hasKey("measurementId")) {
            builder.setGaTrackingId(readableMap.getString("measurementId"));
        }
        builder.setStorageBucket(readableMap.getString("storageBucket"));
        builder.setGcmSenderId(readableMap.getString("messagingSenderId"));
        FirebaseApp firebaseAppInitializeApp = string.equals(FirebaseApp.DEFAULT_APP_NAME) ? FirebaseApp.initializeApp(context, builder.build()) : FirebaseApp.initializeApp(context, builder.build(), string);
        if (readableMap2.hasKey("automaticDataCollectionEnabled")) {
            firebaseAppInitializeApp.setDataCollectionDefaultEnabled(Boolean.valueOf(readableMap2.getBoolean("automaticDataCollectionEnabled")));
        }
        if (readableMap2.hasKey("automaticResourceManagement")) {
            firebaseAppInitializeApp.setAutomaticResourceManagementEnabled(readableMap2.getBoolean("automaticResourceManagement"));
        }
        return firebaseAppInitializeApp;
    }

    /* JADX INFO: renamed from: d */
    public static WritableMap m33823d(ReadableMap readableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.merge(readableMap);
        return writableMapCreateMap;
    }
}
