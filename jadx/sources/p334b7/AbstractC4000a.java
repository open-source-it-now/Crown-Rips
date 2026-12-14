package p334b7;

import android.app.Activity;
import android.util.Log;
import com.facebook.react.views.view.WindowUtilKt;
import java.lang.reflect.Method;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: b7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4000a {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m18227b(Activity activity) {
        Object objM35233b;
        try {
            C8208m.a aVar = C8208m.f31136b;
            int i10 = WindowUtilKt.f19971a;
            Method declaredMethod = WindowUtilKt.class.getDeclaredMethod("updateEdgeToEdgeFeatureFlag", Activity.class);
            declaredMethod.setAccessible(true);
            objM35233b = C8208m.m35233b(declaredMethod.invoke(null, activity));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        Throwable thM35235d = C8208m.m35235d(objM35233b);
        if (thM35235d != null) {
            Log.e("EdgeToEdgePackage", "Failed to invoke 'updateEdgeToEdgeFeatureFlag' on com.facebook.react.views.view.WindowUtilKt", thM35235d);
        }
    }
}
