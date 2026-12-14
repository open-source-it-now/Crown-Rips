package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import p605x3.C9327a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class NativeRNFBTurboUtilsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeRNFBTurboUtils";

    public NativeRNFBTurboUtilsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public abstract void androidGetPlayServicesStatus(Promise promise);

    @ReactMethod
    public abstract void androidMakePlayServicesAvailable(Promise promise);

    @ReactMethod
    public abstract void androidPromptForPlayServices(Promise promise);

    @ReactMethod
    public abstract void androidResolutionForPlayServices(Promise promise);

    @Override // com.facebook.react.bridge.BaseJavaModule
    public final Map<String, Object> getConstants() {
        Map<String, Object> typedExportedConstants = getTypedExportedConstants();
        if (C9327a.f34962b || C9327a.f34963c) {
            HashSet hashSet = new HashSet(Arrays.asList("CACHES_DIRECTORY", "DOCUMENT_DIRECTORY", "LIBRARY_DIRECTORY", "MAIN_BUNDLE", "MOVIES_DIRECTORY", "PICTURES_DIRECTORY", "TEMP_DIRECTORY", "isRunningInTestLab"));
            HashSet hashSet2 = new HashSet(Arrays.asList("EXTERNAL_DIRECTORY", "EXTERNAL_STORAGE_DIRECTORY", "FILE_TYPE_DIRECTORY", "FILE_TYPE_REGULAR", "appVersion"));
            HashSet hashSet3 = new HashSet(typedExportedConstants.keySet());
            hashSet3.removeAll(hashSet);
            hashSet3.removeAll(hashSet2);
            if (!hashSet3.isEmpty()) {
                throw new IllegalStateException(String.format("Native Module Flow doesn't declare constants: %s", hashSet3));
            }
            hashSet.removeAll(typedExportedConstants.keySet());
            if (!hashSet.isEmpty()) {
                throw new IllegalStateException(String.format("Native Module doesn't fill in constants: %s", hashSet));
            }
        }
        return typedExportedConstants;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    protected abstract Map<String, Object> getTypedExportedConstants();
}
