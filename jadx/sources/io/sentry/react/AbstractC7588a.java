package io.sentry.react;

import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import io.sentry.C7410e;
import io.sentry.EnumC7422f3;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.react.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7588a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX INFO: renamed from: a */
    public static C7410e m33003a(ReadableMap readableMap) {
        C7410e c7410e = new C7410e();
        if (readableMap.hasKey("message")) {
            c7410e.m32118z(readableMap.getString("message"));
        }
        if (readableMap.hasKey("type")) {
            c7410e.m32103C(readableMap.getString("type"));
        }
        if (readableMap.hasKey("category")) {
            c7410e.m32115w(readableMap.getString("category"));
        }
        if (readableMap.hasKey("origin")) {
            c7410e.m32102B(readableMap.getString("origin"));
        } else {
            c7410e.m32102B("react-native");
        }
        if (readableMap.hasKey(FirebaseAnalytics.Param.LEVEL)) {
            String string = readableMap.getString(FirebaseAnalytics.Param.LEVEL);
            switch (string.hashCode()) {
                case 3237038:
                    string.equals("info");
                    c7410e.m32117y(EnumC7422f3.INFO);
                    break;
                case 95458899:
                    if (string.equals("debug")) {
                        c7410e.m32117y(EnumC7422f3.DEBUG);
                    } else {
                        c7410e.m32117y(EnumC7422f3.INFO);
                    }
                    break;
                case 96784904:
                    if (string.equals(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                        c7410e.m32117y(EnumC7422f3.ERROR);
                    } else {
                        c7410e.m32117y(EnumC7422f3.INFO);
                    }
                    break;
                case 97203460:
                    if (string.equals("fatal")) {
                        c7410e.m32117y(EnumC7422f3.FATAL);
                    } else {
                        c7410e.m32117y(EnumC7422f3.INFO);
                    }
                    break;
                case 1124446108:
                    if (string.equals("warning")) {
                        c7410e.m32117y(EnumC7422f3.WARNING);
                    } else {
                        c7410e.m32117y(EnumC7422f3.INFO);
                    }
                    break;
                default:
                    c7410e.m32117y(EnumC7422f3.INFO);
                    break;
            }
        }
        if (readableMap.hasKey(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
            for (Map.Entry<String, Object> entry : readableMap.getMap(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).toHashMap().entrySet()) {
                if (entry.getValue() != null) {
                    c7410e.m32116x(entry.getKey(), entry.getValue());
                }
            }
        }
        return c7410e;
    }

    /* JADX INFO: renamed from: b */
    public static String m33004b(ReadableMap readableMap) {
        String string = readableMap.hasKey("category") ? readableMap.getString("category") : null;
        if (string != null && "navigation".equals(string)) {
            ReadableMap map = readableMap.hasKey(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) ? readableMap.getMap(Constants.ScionAnalytics.MessageType.DATA_MESSAGE) : null;
            if (map == null) {
                return null;
            }
            try {
                if (map.hasKey("to")) {
                    return map.getString("to");
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
