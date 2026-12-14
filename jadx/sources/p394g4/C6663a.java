package p394g4;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.yoga.InterfaceC5096m;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p431j4.C7758d;
import p568u3.InterfaceC9116a;
import p605x3.C9327a;

/* JADX INFO: renamed from: g4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6663a {

    /* JADX INFO: renamed from: a */
    public static final C6663a f25999a = new C6663a();

    private C6663a() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m29191a(ReactApplicationContext reactContext, Class shadowNodeClass, String viewManagerName) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(shadowNodeClass, "shadowNodeClass");
        Intrinsics.checkNotNullParameter(viewManagerName, "viewManagerName");
        Class<?>[] interfaces = shadowNodeClass.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
        boolean zC = AbstractC7967j.m34436C(interfaces, InterfaceC5096m.class);
        boolean zIsAnnotationPresent = shadowNodeClass.isAnnotationPresent(InterfaceC9116a.class);
        if (!zC || zIsAnnotationPresent) {
            return;
        }
        String strJ = StringsKt.m35001j("\n          [Legacy Architecture] The ViewManager `" + viewManagerName + "` is unlikely to work with the New Architecture.\n          That's because the shadow node `" + shadowNodeClass.getSimpleName() + "` implements the `YogaMeasureFunction.measure()` method.\n          This is not supported in the New Architecture as shadow nodes with custom measurements should be implemented in C++.\n          ");
        if (C9327a.f34962b) {
            C7758d.m33787d(reactContext, strJ);
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.SOFT_ASSERTIONS, new ReactNoCrashSoftException(strJ));
        }
    }
}
