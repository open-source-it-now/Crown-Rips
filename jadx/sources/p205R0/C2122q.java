package p205R0;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.os.Build;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: R0.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2122q extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static final Object f7264a = new Object();

    /* JADX INFO: renamed from: b */
    private static String f7265b;

    /* JADX INFO: renamed from: c */
    private static C2122q f7266c;

    /* JADX INFO: renamed from: d */
    private static Promise f7267d;

    /* JADX INFO: renamed from: a */
    public static void m8146a(String str) {
        Promise promise = f7267d;
        if (promise != null) {
            promise.reject(str);
        }
        f7267d = null;
    }

    /* JADX INFO: renamed from: b */
    public static void m8147b(Object obj) {
        Promise promise = f7267d;
        if (promise != null) {
            promise.resolve(obj);
        }
        f7267d = null;
    }

    /* JADX INFO: renamed from: c */
    public static IntentSender m8148c(ReactContext reactContext) {
        int i10;
        synchronized (f7264a) {
            try {
                if (f7265b == null) {
                    f7265b = reactContext.getPackageName() + "/" + C2122q.class.getName() + "_ACTION";
                }
                Context applicationContext = reactContext.getApplicationContext();
                C2122q c2122q = f7266c;
                if (c2122q != null) {
                    applicationContext.unregisterReceiver(c2122q);
                }
                f7266c = new C2122q();
                i10 = Build.VERSION.SDK_INT;
                if (i10 < 34 || applicationContext.getApplicationInfo().targetSdkVersion < 34) {
                    applicationContext.registerReceiver(f7266c, new IntentFilter(f7265b));
                } else {
                    applicationContext.registerReceiver(f7266c, new IntentFilter(f7265b), 2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Intent intent = new Intent(f7265b);
        intent.setPackage(reactContext.getPackageName());
        intent.setClass(reactContext.getApplicationContext(), C2122q.class);
        intent.putExtra("receiver_token", f7266c.hashCode());
        return PendingIntent.getBroadcast(reactContext, 0, intent, i10 >= 31 ? 1375731712 : 1342177280).getIntentSender();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8149d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m8150e(Promise promise) {
        f7267d = promise;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        synchronized (f7264a) {
            try {
                if (f7266c != this) {
                    return;
                }
                context.getApplicationContext().unregisterReceiver(f7266c);
                f7266c = null;
                if (intent.hasExtra("receiver_token") && intent.getIntExtra("receiver_token", 0) == hashCode()) {
                    ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putBoolean(FirebaseAnalytics.Param.SUCCESS, true);
                    if (componentName != null) {
                        writableMapCreateMap.putString("message", componentName.flattenToString());
                    } else {
                        writableMapCreateMap.putString("message", "OK");
                    }
                    m8147b(writableMapCreateMap);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
