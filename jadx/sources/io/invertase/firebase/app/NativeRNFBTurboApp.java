package io.invertase.firebase.app;

import android.util.Log;
import com.facebook.fbreact.specs.NativeRNFBTurboAppSpec;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.FirebaseApp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p435j8.AbstractC7778a;
import p435j8.C7780c;
import p435j8.C7784g;
import p435j8.C7786i;
import p435j8.C7787j;
import p435j8.C7788k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class NativeRNFBTurboApp extends NativeRNFBTurboAppSpec implements LifecycleEventListener {
    private static final String TAG = "App";
    public static final Map<String, String> authDomains = new ConcurrentHashMap();

    NativeRNFBTurboApp(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public static void configureAuthDomain(String str, String str2) {
        if (str2 == null) {
            authDomains.remove(str);
            return;
        }
        Log.d(TAG, str + " custom authDomain " + str2);
        authDomains.put(str, str2);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void deleteApp(String str, Promise promise) {
        FirebaseApp firebaseApp = FirebaseApp.getInstance(str);
        if (firebaseApp != null) {
            firebaseApp.delete();
            authDomains.remove(str);
        }
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsAddListener(String str) {
        C7784g.m33837m().m33846e(str);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsGetListeners(Promise promise) {
        promise.resolve(C7784g.m33837m().m33849l());
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsNotifyReady(boolean z10) {
        C7784g.m33837m().m33850o(Boolean.valueOf(z10));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsPing(String str, ReadableMap readableMap, Promise promise) {
        C7784g.m33837m().m33852t(new C7780c(str, AbstractC7778a.m33823d(readableMap)));
        promise.resolve(AbstractC7778a.m33823d(readableMap));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void eventsRemoveListener(String str, boolean z10) {
        C7784g.m33837m().m33851p(str, Boolean.valueOf(z10));
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    protected Map<String, Object> getTypedExportedConstants() {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        Iterator<FirebaseApp> it = FirebaseApp.getApps(getReactApplicationContext()).iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7778a.m33820a(it.next()));
        }
        map.put("NATIVE_FIREBASE_APPS", arrayList);
        map.put("FIREBASE_RAW_JSON", C7786i.m33853g().m33859f());
        return map;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.addLifecycleEventListener(this);
        C7784g.m33837m().m33847f(reactApplicationContext);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void initializeApp(ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        FirebaseApp firebaseAppM33822c = AbstractC7778a.m33822c(readableMap, readableMap2, getReactApplicationContext());
        configureAuthDomain(readableMap2.getString(AppMeasurementSdk.ConditionalUserProperty.NAME), readableMap.getString("authDomain"));
        promise.resolve(AbstractC7778a.m33821b(firebaseAppM33822c));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.removeLifecycleEventListener(this);
        C7784g.m33837m().m33848h(reactApplicationContext);
        super.invalidate();
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void jsonGetAll(Promise promise) {
        promise.resolve(C7786i.m33853g().m33855b());
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void metaGetAll(Promise promise) {
        promise.resolve(C7787j.m33861e().m33863b());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        C7784g.m33837m().m33847f(getReactApplicationContext());
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesClearAll(Promise promise) {
        C7788k.m33866f().m33867a();
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesGetAll(Promise promise) {
        promise.resolve(C7788k.m33866f().m33869c());
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesSetBool(String str, boolean z10, Promise promise) {
        C7788k.m33866f().m33871g(str, z10);
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void preferencesSetString(String str, String str2, Promise promise) {
        C7788k.m33866f().m33872h(str, str2);
        promise.resolve(null);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void setAutomaticDataCollectionEnabled(String str, boolean z10) {
        FirebaseApp.getInstance(str).setDataCollectionDefaultEnabled(z10);
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void removeListeners(double d10) {
    }

    @Override // com.facebook.fbreact.specs.NativeRNFBTurboAppSpec
    public void setLogLevel(String str) {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }
}
