package expo.modules.kotlin.jni.decorators;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import expo.modules.kotlin.jni.Destructible;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIAsyncFunctionBody;
import expo.modules.kotlin.jni.JNIDeallocator;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.views.C6321t;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p259V6.C2677e;
import p307Z6.C3152d;
import p370e7.AbstractC6169a;
import p370e7.AbstractC6175g;
import p370e7.C6186r;
import p421i7.C6844b;
import p421i7.C6850h;
import p421i7.C6853k;
import p472m7.AbstractC8276b;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086 ¢\u0006\u0004\b\f\u0010\rJF\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b\u001a\u0010\u001bJ>\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u001cH\u0086 ¢\u0006\u0004\b\u001d\u0010\u001eJX\u0010%\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\"\u001a\u00020\u00102\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010$\u001a\u0004\u0018\u00010\u0018H\u0086 ¢\u0006\u0004\b%\u0010&J\"\u0010(\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010'H\u0086 ¢\u0006\u0004\b(\u0010)J \u0010+\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0000H\u0086 ¢\u0006\u0004\b+\u0010,J\\\u00102\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\f\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010/2\u0006\u00101\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000bH\u0004¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\bJ\u0011\u0010:\u001a\u00020\u000b*\u000209¢\u0006\u0004\b:\u0010;J!\u0010?\u001a\u00020\u000b*\u0002092\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u000b*\u0002092\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bA\u0010BJ'\u0010G\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010>\u001a\u00020=2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ!\u0010I\u001a\u00020\u000b*\u00020D2\u0006\u0010>\u001a\u00020=2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u00020\u000b*\u00020D2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\bK\u0010LJ5\u0010P\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020N0M2\u0006\u0010O\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bP\u0010QJ1\u0010T\u001a\u00020\u000b*\u00020N2\u0006\u0010R\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bT\u0010UR\u0014\u0010V\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006X"}, m34231d2 = {"Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "Lexpo/modules/kotlin/jni/Destructible;", "Lexpo/modules/kotlin/jni/JNIDeallocator;", "jniDeallocator", "<init>", "(Lexpo/modules/kotlin/jni/JNIDeallocator;)V", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/react/bridge/NativeMap;", "constants", "", "registerConstants", "(Lcom/facebook/react/bridge/NativeMap;)V", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "takesOwner", "enumerable", "", "Lexpo/modules/kotlin/jni/ExpectedType;", "desiredTypes", "", "cppReturnType", "Lexpo/modules/kotlin/jni/JNIFunctionBody;", "body", "registerSyncFunction", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;ILexpo/modules/kotlin/jni/JNIFunctionBody;)V", "Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;", "registerAsyncFunction", "(Ljava/lang/String;ZZ[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;)V", "getterTakesOwner", "getterExpectedType", "getter", "setterTakesOwner", "setterExpectedType", "setter", "registerProperty", "(Ljava/lang/String;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;", "registerConstant", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;)V", "jsDecoratorsBridgingObject", "registerObject", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V", "prototypeDecorator", "constructorDecorator", "Ljava/lang/Class;", "ownerClass", "isSharedRef", "registerClass", "(Ljava/lang/String;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;ZLjava/lang/Class;Z[Lexpo/modules/kotlin/jni/ExpectedType;Lexpo/modules/kotlin/jni/JNIFunctionBody;)V", "k", "(Ljava/lang/String;)V", "finalize", "()V", "c", "Li7/h;", "e", "(Li7/h;)V", "objectName", "LV6/d;", "appContext", "f", "(Li7/h;Ljava/lang/String;LV6/d;)V", "g", "(Li7/h;LV6/d;)V", "", "LZ6/d;", "Lm7/b;", "runtime", "d", "(Ljava/util/List;LV6/d;Lm7/b;)V", "b", "(LZ6/d;LV6/d;Lm7/b;)V", "h", "(LZ6/d;Ljava/lang/String;LV6/d;)V", "", "Lexpo/modules/kotlin/views/t;", "modulesName", "j", "(Ljava/util/Map;Ljava/lang/String;LV6/d;Lm7/b;)V", "moduleName", "viewKey", "i", "(Lexpo/modules/kotlin/views/t;Ljava/lang/String;Ljava/lang/String;LV6/d;Lm7/b;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class JSDecoratorsBridgingObject implements Destructible {
    private final HybridData mHybridData;

    public JSDecoratorsBridgingObject(JNIDeallocator jniDeallocator) {
        Intrinsics.checkNotNullParameter(jniDeallocator, "jniDeallocator");
        this.mHybridData = initHybrid();
        jniDeallocator.addReference(this);
    }

    private final native HybridData initHybrid();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Object m26911l(String str, Object[] it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final void m26912b(C3152d c3152d, C2676d appContext, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(c3152d, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        AbstractC9476a.m40298b("[ExpoModulesCore] " + ("Attaching class " + c3152d.m12263b()));
        try {
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(runtime.mo35369c());
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject2 = new JSDecoratorsBridgingObject(runtime.mo35369c());
            jSDecoratorsBridgingObject.m26914e(c3152d.m12264c());
            jSDecoratorsBridgingObject.m26915f(c3152d.m12264c(), c3152d.m12263b(), appContext);
            jSDecoratorsBridgingObject.m26916g(c3152d.m12264c(), appContext);
            jSDecoratorsBridgingObject2.m26917h(c3152d, c3152d.m12263b(), appContext);
            C6186r c6186rM12262a = c3152d.m12262a();
            C8884d c8884dM26469h = c6186rM12262a.m26469h();
            registerClass(c3152d.m12263b(), jSDecoratorsBridgingObject, jSDecoratorsBridgingObject2, c6186rM12262a.m26470i(), c8884dM26469h != null ? c8884dM26469h.m38010c().mo38003b() : null, c3152d.m12266e(), (ExpectedType[]) c6186rM12262a.m26466e().toArray(new ExpectedType[0]), c6186rM12262a.m26494p(c3152d.m12263b(), appContext));
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* JADX INFO: renamed from: c, reason: from getter */
    public HybridData getMHybridData() {
        return this.mHybridData;
    }

    /* JADX INFO: renamed from: d */
    public final void m26913d(List list, C2676d appContext, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        if (list.isEmpty()) {
            return;
        }
        AbstractC9476a.m40298b("[ExpoModulesCore] Attaching classes");
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m26912b((C3152d) it.next(), appContext, runtime);
            }
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26914e(C6850h c6850h) {
        Intrinsics.checkNotNullParameter(c6850h, "<this>");
        Map map = (Map) c6850h.m29965f().invoke();
        if (c6850h.m29962c().isEmpty() && map.isEmpty()) {
            return;
        }
        AbstractC9476a.m40298b("[ExpoModulesCore] Exporting constants");
        try {
            if (!map.isEmpty()) {
                registerConstants(Arguments.makeNativeMap((Map<String, ? extends Object>) map));
            }
            Iterator it = c6850h.m29962c().entrySet().iterator();
            while (it.hasNext()) {
                ((C6844b) ((Map.Entry) it.next()).getValue()).m29930b(this);
            }
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m26915f(C6850h c6850h, String objectName, C2676d appContext) {
        Intrinsics.checkNotNullParameter(c6850h, "<this>");
        Intrinsics.checkNotNullParameter(objectName, "objectName");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C2677e c2677eM29964e = c6850h.m29964e();
        if (c2677eM29964e.hasNext()) {
            AbstractC9476a.m40298b("[ExpoModulesCore] Attaching functions");
            while (c2677eM29964e.hasNext()) {
                try {
                    ((AbstractC6169a) c2677eM29964e.next()).mo26463a(appContext, this, objectName);
                } catch (Throwable th) {
                    AbstractC9476a.m40300d();
                    throw th;
                }
            }
            Unit unit = Unit.f30640a;
            AbstractC9476a.m40300d();
        }
    }

    protected final void finalize() {
        this.mHybridData.resetNative();
    }

    /* JADX INFO: renamed from: g */
    public final void m26916g(C6850h c6850h, C2676d appContext) {
        Intrinsics.checkNotNullParameter(c6850h, "<this>");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (c6850h.m29966g().isEmpty()) {
            return;
        }
        AbstractC9476a.m40298b("[ExpoModulesCore] Attaching properties");
        try {
            Iterator it = c6850h.m29966g().entrySet().iterator();
            while (it.hasNext()) {
                ((C6853k) ((Map.Entry) it.next()).getValue()).m29973c(appContext, this);
            }
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m26917h(C3152d c3152d, String objectName, C2676d appContext) {
        Intrinsics.checkNotNullParameter(c3152d, "<this>");
        Intrinsics.checkNotNullParameter(objectName, "objectName");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        C2677e c2677eM12265d = c3152d.m12265d();
        if (c2677eM12265d.hasNext()) {
            AbstractC9476a.m40298b("[ExpoModulesCore] Attaching static functions");
            while (c2677eM12265d.hasNext()) {
                try {
                    ((AbstractC6169a) c2677eM12265d.next()).mo26463a(appContext, this, objectName);
                } catch (Throwable th) {
                    AbstractC9476a.m40300d();
                    throw th;
                }
            }
            Unit unit = Unit.f30640a;
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m26918i(C6321t c6321t, String moduleName, String viewKey, C2676d appContext, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(c6321t, "<this>");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(viewKey, "viewKey");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        List listM27006b = c6321t.m27006b();
        if (listM27006b.isEmpty()) {
            return;
        }
        AbstractC9476a.m40298b("[ExpoModulesCore] " + ("Attaching view prototype for " + c6321t.m27008d()));
        try {
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(runtime.mo35369c());
            Iterator it = listM27006b.iterator();
            while (it.hasNext()) {
                ((AbstractC6175g) it.next()).mo26463a(appContext, jSDecoratorsBridgingObject, c6321t.m27008d());
            }
            if (!Intrinsics.m34617b(viewKey, "DEFAULT_MODULE_VIEW")) {
                moduleName = moduleName + "_" + c6321t.m27008d();
            }
            registerObject(moduleName, jSDecoratorsBridgingObject);
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m26919j(Map map, String modulesName, C2676d appContext, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(modulesName, "modulesName");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        if (map.isEmpty()) {
            return;
        }
        AbstractC9476a.m40298b("[ExpoModulesCore] Attaching view prototypes");
        try {
            JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(runtime.mo35369c());
            for (Map.Entry entry : map.entrySet()) {
                String str = modulesName;
                C2676d c2676d = appContext;
                AbstractC8276b abstractC8276b = runtime;
                jSDecoratorsBridgingObject.m26918i((C6321t) entry.getValue(), str, (String) entry.getKey(), c2676d, abstractC8276b);
                modulesName = str;
                appContext = c2676d;
                runtime = abstractC8276b;
            }
            registerObject("ViewPrototypes", jSDecoratorsBridgingObject);
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m26920k(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        registerProperty("__expo_module_name__", false, new ExpectedType[0], new JNIFunctionBody() { // from class: g7.a
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return JSDecoratorsBridgingObject.m26911l(name, objArr);
            }
        }, false, new ExpectedType[0], null);
    }

    public final native void registerAsyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, JNIAsyncFunctionBody body);

    public final native void registerClass(String name, JSDecoratorsBridgingObject prototypeDecorator, JSDecoratorsBridgingObject constructorDecorator, boolean takesOwner, Class<?> ownerClass, boolean isSharedRef, ExpectedType[] desiredTypes, JNIFunctionBody body);

    public final native void registerConstant(String name, JNINoArgsFunctionBody getter);

    public final native void registerConstants(NativeMap constants);

    public final native void registerObject(String name, JSDecoratorsBridgingObject jsDecoratorsBridgingObject);

    public final native void registerProperty(String name, boolean getterTakesOwner, ExpectedType[] getterExpectedType, JNIFunctionBody getter, boolean setterTakesOwner, ExpectedType[] setterExpectedType, JNIFunctionBody setter);

    public final native void registerSyncFunction(String name, boolean takesOwner, boolean enumerable, ExpectedType[] desiredTypes, int cppReturnType, JNIFunctionBody body);
}
