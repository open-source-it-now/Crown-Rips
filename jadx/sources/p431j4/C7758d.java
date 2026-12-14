package p431j4;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.util.RCTLog;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.firebase.messaging.Constants;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: j4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C7758d {

    /* JADX INFO: renamed from: a */
    public static final C7758d f30078a = new C7758d();

    private C7758d() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m33784a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        AbstractC1026a.m3959j("ReactNative", message);
    }

    /* JADX INFO: renamed from: b */
    private final String m33785b(int i10) {
        if (i10 == 2 || i10 == 3) {
            return "log";
        }
        if (i10 == 4 || i10 == 5) {
            return "warn";
        }
        return i10 != 6 ? DevicePublicKeyStringDef.NONE : Constants.IPC_BUNDLE_KEY_SEND_ERROR;
    }

    /* JADX INFO: renamed from: c */
    private final void m33786c(ReactContext reactContext, String str, int i10) {
        if (i10 < 5 || reactContext == null || !reactContext.hasActiveReactInstance() || str == null) {
            return;
        }
        ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook(m33785b(i10), str);
    }

    /* JADX INFO: renamed from: d */
    public static final void m33787d(ReactContext reactContext, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        f30078a.m33786c(reactContext, message, 5);
        AbstractC1026a.m3944F("ReactNative", message);
    }
}
