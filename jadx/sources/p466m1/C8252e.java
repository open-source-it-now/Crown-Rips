package p466m1;

import android.util.Log;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8252e {

    /* JADX INFO: renamed from: a */
    public static final C8252e f31253a = new C8252e();

    /* JADX INFO: renamed from: b */
    private static final String f31254b = C8252e.class.getCanonicalName();

    /* JADX INFO: renamed from: c */
    private static Class f31255c;

    private C8252e() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m35335a() {
        m35338d("UnityFacebookSDKPlugin", "CaptureViewHierarchy", "");
    }

    /* JADX INFO: renamed from: b */
    private final Class m35336b() throws ClassNotFoundException {
        Class<?> cls = Class.forName("com.unity3d.player.UnityPlayer");
        Intrinsics.checkNotNullExpressionValue(cls, "forName(UNITY_PLAYER_CLASS)");
        return cls;
    }

    /* JADX INFO: renamed from: c */
    public static final void m35337c(String str) {
        m35338d("UnityFacebookSDKPlugin", "OnReceiveMapping", str);
    }

    /* JADX INFO: renamed from: d */
    public static final void m35338d(String str, String str2, String str3) {
        try {
            if (f31255c == null) {
                f31255c = f31253a.m35336b();
            }
            Class cls = f31255c;
            Class cls2 = null;
            if (cls == null) {
                Intrinsics.m34635t("unityPlayer");
                cls = null;
            }
            Method method = cls.getMethod("UnitySendMessage", String.class, String.class, String.class);
            Class cls3 = f31255c;
            if (cls3 == null) {
                Intrinsics.m34635t("unityPlayer");
            } else {
                cls2 = cls3;
            }
            method.invoke(cls2, str, str2, str3);
        } catch (Exception e10) {
            Log.e(f31254b, "Failed to send message to Unity", e10);
        }
    }
}
