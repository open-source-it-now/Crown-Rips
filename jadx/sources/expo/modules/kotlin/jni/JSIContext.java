package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import p259V6.C2676d;
import p259V6.C2688p;
import p259V6.C2689q;
import p307Z6.C3152d;
import p472m7.AbstractC8276b;
import p496o7.C8477b;
import p496o7.C8478c;
import p496o7.C8480e;
import p535r7.C8884d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u001f\b\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0010H\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010 \u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0013H\u0086 ¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0010H\u0086 ¢\u0006\u0004\b\"\u0010\u001cJ\u001d\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$2\u0006\u0010#\u001a\u00020\u001dH\u0007¢\u0006\u0004\b%\u0010&J\u001d\u0010)\u001a\u0004\u0018\u00010(2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030$H\u0007¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010+\u001a\u00020\u000bH\u0007¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020/2\u0006\u0010+\u001a\u00020\u000bH\u0007¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b02H\u0007¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u0002052\u0006\u0010\u001f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b;\u0010<J#\u0010=\u001a\u00020\u00102\n\u00106\u001a\u0006\u0012\u0002\b\u00030$2\u0006\u0010\u001f\u001a\u00020\u0013H\u0007¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u0004\u0018\u00010\u00132\n\u00106\u001a\u0006\u0012\u0002\b\u00030$H\u0007¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0010H\u0004¢\u0006\u0004\bA\u0010\u001cJ\u000f\u0010B\u001a\u00020\u0010H\u0016¢\u0006\u0004\bB\u0010\u001cJ\u000f\u0010C\u001a\u00020\u0004H\u0016¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006J"}, m34231d2 = {"Lexpo/modules/kotlin/jni/JSIContext;", "Lexpo/modules/kotlin/jni/Destructible;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/facebook/jni/HybridData;", "mHybridData", "Ljava/lang/ref/WeakReference;", "Lm7/b;", "runtimeHolder", "<init>", "(Lcom/facebook/jni/HybridData;Ljava/lang/ref/WeakReference;)V", "", "script", "Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateScript", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;", "", "evaluateVoidScript", "(Ljava/lang/String;)V", "Lexpo/modules/kotlin/jni/JavaScriptObject;", "global", "()Lexpo/modules/kotlin/jni/JavaScriptObject;", "createObject", "Ljava/lang/Runnable;", "runnable", "scheduleOnJSThread", "(Ljava/lang/Runnable;)V", "drainJSEventLoop", "()V", "", "id", "js", "setNativeStateForSharedObject", "(ILexpo/modules/kotlin/jni/JavaScriptObject;)V", "installModuleClasses", "objectId", "Ljava/lang/Class;", "getNativeSharedObjectClass", "(I)Ljava/lang/Class;", "nativeClass", "Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "buildClassDecorator", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "getJavaScriptModuleObject", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "", "hasModule", "(Ljava/lang/String;)Z", "", "getJavaScriptModulesName", "()[Ljava/lang/String;", "", "native", "registerSharedObject", "(Ljava/lang/Object;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getSharedObject", "(I)Lexpo/modules/kotlin/jni/JavaScriptObject;", "deleteSharedObject", "(I)V", "registerClass", "(Ljava/lang/Class;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getJavascriptClass", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/JavaScriptObject;", "finalize", "close", "c", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/jni/HybridData;", "a", "Ljava/lang/ref/WeakReference;", "getRuntimeHolder", "()Ljava/lang/ref/WeakReference;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class JSIContext implements Destructible, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WeakReference runtimeHolder;
    private final HybridData mHybridData;

    public JSIContext(HybridData mHybridData, WeakReference<AbstractC8276b> runtimeHolder) {
        Intrinsics.checkNotNullParameter(mHybridData, "mHybridData");
        Intrinsics.checkNotNullParameter(runtimeHolder, "runtimeHolder");
        this.mHybridData = mHybridData;
        this.runtimeHolder = runtimeHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Iterable m26869h(C2688p it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m10410e().m29580b();
    }

    public final JSDecoratorsBridgingObject buildClassDecorator(Class<?> nativeClass) {
        C2676d c2676dMo35367a;
        Object next;
        C8884d c8884dM26469h;
        Intrinsics.checkNotNullParameter(nativeClass, "nativeClass");
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c2676dMo35367a = abstractC8276b.mo35367a()) == null) {
            return null;
        }
        Iterator it = AbstractC8092j.m34790D(CollectionsKt.m34269X(c2676dMo35367a.m10345A()), new Function1() { // from class: f7.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JSIContext.m26869h((C2688p) obj);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c8884dM26469h = ((C3152d) next).m12262a().m26469h();
        } while (!Intrinsics.m34617b(c8884dM26469h != null ? c8884dM26469h.m38010c().mo38003b() : null, nativeClass));
        C3152d c3152d = (C3152d) next;
        if (c3152d == null) {
            return null;
        }
        JSDecoratorsBridgingObject jSDecoratorsBridgingObject = new JSDecoratorsBridgingObject(abstractC8276b.mo35369c());
        jSDecoratorsBridgingObject.m26912b(c3152d, c2676dMo35367a, abstractC8276b);
        return jSDecoratorsBridgingObject;
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* JADX INFO: renamed from: c, reason: from getter */
    public HybridData getMHybridData() {
        return this.mHybridData;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.mHybridData.resetNative();
    }

    public final native JavaScriptObject createObject();

    public final void deleteSharedObject(int id) {
        C8480e c8480eMo35371e;
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c8480eMo35371e = abstractC8276b.mo35371e()) == null) {
            return;
        }
        c8480eMo35371e.m36664b(C8478c.m36651b(id));
    }

    public final native void drainJSEventLoop();

    public final native JavaScriptValue evaluateScript(String script);

    public final native void evaluateVoidScript(String script);

    protected final void finalize() {
        close();
    }

    public final JavaScriptModuleObject_ getJavaScriptModuleObject(String name) {
        C2676d c2676dMo35367a;
        C2689q c2689qM10345A;
        C2688p c2688pM10427l;
        Intrinsics.checkNotNullParameter(name, "name");
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c2676dMo35367a = abstractC8276b.mo35367a()) == null || (c2689qM10345A = c2676dMo35367a.m10345A()) == null || (c2688pM10427l = c2689qM10345A.m10427l(name)) == null) {
            return null;
        }
        return c2688pM10427l.m10411f();
    }

    public final String[] getJavaScriptModulesName() {
        C2676d c2676dMo35367a;
        C2689q c2689qM10345A;
        Map mapM10428m;
        Set setKeySet;
        String[] strArr;
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        return (abstractC8276b == null || (c2676dMo35367a = abstractC8276b.mo35367a()) == null || (c2689qM10345A = c2676dMo35367a.m10345A()) == null || (mapM10428m = c2689qM10345A.m10428m()) == null || (setKeySet = mapM10428m.keySet()) == null || (strArr = (String[]) setKeySet.toArray(new String[0])) == null) ? new String[0] : strArr;
    }

    public final JavaScriptObject getJavascriptClass(Class<?> cls) {
        C8477b c8477bMo35368b;
        Intrinsics.checkNotNullParameter(cls, "native");
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c8477bMo35368b = abstractC8276b.mo35368b()) == null) {
            return null;
        }
        return c8477bMo35368b.m36649e(cls);
    }

    public final Class<?> getNativeSharedObjectClass(int objectId) {
        C2676d c2676dMo35367a;
        SharedObject sharedObjectM36667g;
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c2676dMo35367a = abstractC8276b.mo35367a()) == null || (sharedObjectM36667g = c2676dMo35367a.m10346B().mo35371e().m36667g(C8478c.m36651b(objectId))) == null) {
            return null;
        }
        return sharedObjectM36667g.getClass();
    }

    public final JavaScriptObject getSharedObject(int id) {
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null) {
            return null;
        }
        return C8478c.m36654e(C8478c.m36651b(id), abstractC8276b);
    }

    public final native JavaScriptObject global();

    public final boolean hasModule(String name) {
        C2676d c2676dMo35367a;
        C2689q c2689qM10345A;
        Intrinsics.checkNotNullParameter(name, "name");
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c2676dMo35367a = abstractC8276b.mo35367a()) == null || (c2689qM10345A = c2676dMo35367a.m10345A()) == null) {
            return false;
        }
        return c2689qM10345A.m10430q(name);
    }

    public final native void installModuleClasses();

    public final void registerClass(Class<?> cls, JavaScriptObject js) {
        C8477b c8477bMo35368b;
        Intrinsics.checkNotNullParameter(cls, "native");
        Intrinsics.checkNotNullParameter(js, "js");
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c8477bMo35368b = abstractC8276b.mo35368b()) == null) {
            return;
        }
        c8477bMo35368b.m36648b(cls, js);
    }

    public final void registerSharedObject(Object obj, JavaScriptObject js) {
        C8480e c8480eMo35371e;
        Intrinsics.checkNotNullParameter(obj, "native");
        Intrinsics.checkNotNullParameter(js, "js");
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.runtimeHolder.get();
        if (abstractC8276b == null || (c8480eMo35371e = abstractC8276b.mo35371e()) == null) {
            return;
        }
        C8478c.m36650a(c8480eMo35371e.m36663a((SharedObject) obj, js));
    }

    public final native void scheduleOnJSThread(Runnable runnable);

    public final native void setNativeStateForSharedObject(int id, JavaScriptObject js);
}
