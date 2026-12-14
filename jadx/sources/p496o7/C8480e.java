package p496o7;

import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p259V6.AbstractC2697y;
import p357d7.C6024e;
import p357d7.C6036q;
import p357d7.C6044y;
import p462l8.AbstractC8213r;
import p472m7.AbstractC8276b;

/* JADX INFO: renamed from: o7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8480e {

    /* JADX INFO: renamed from: a */
    private final WeakReference f32170a;

    /* JADX INFO: renamed from: b */
    private int f32171b;

    /* JADX INFO: renamed from: c */
    private Map f32172c;

    public C8480e(AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.f32170a = AbstractC2697y.m10453a(runtime);
        this.f32171b = C8478c.m36651b(1);
        this.f32172c = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: c */
    private final int m36661c(int i10) throws C6044y {
        if (this.f32172c.containsKey(C8478c.m36650a(i10)) || i10 == 0 || i10 >= this.f32171b) {
            return i10;
        }
        throw new C6044y();
    }

    /* JADX INFO: renamed from: d */
    private final int m36662d() {
        int i10;
        synchronized (this) {
            i10 = this.f32171b;
            this.f32171b = C8478c.m36651b(i10 + 1);
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m36663a(SharedObject sharedObject, JavaScriptObject js) throws C6024e {
        Intrinsics.checkNotNullParameter(sharedObject, "native");
        Intrinsics.checkNotNullParameter(js, "js");
        int iM36662d = m36662d();
        sharedObject.m26943C0(iM36662d);
        JavaScriptObject.m26883i(js, "__expo_shared_object_id__", iM36662d, null, 4, null);
        AbstractC8276b abstractC8276b = (AbstractC8276b) this.f32170a.get();
        if (abstractC8276b == null) {
            throw new C6024e();
        }
        abstractC8276b.mo35370d().setNativeStateForSharedObject(iM36662d, js);
        int iMo26658j = sharedObject.mo26658j();
        if (iMo26658j > 0) {
            js.setExternalMemoryPressure(iMo26658j);
        }
        if (sharedObject instanceof SharedRef) {
            JavaScriptObject.m26884j(js, "nativeRefType", ((SharedRef) sharedObject).getNativeRefType(), null, 4, null);
        }
        JavaScriptWeakObject javaScriptWeakObjectCreateWeak = js.createWeak();
        synchronized (this) {
            this.f32172c.put(C8478c.m36650a(iM36662d), AbstractC8213r.m35247a(sharedObject, javaScriptWeakObjectCreateWeak));
            Unit unit = Unit.f30640a;
        }
        if (sharedObject.getRuntimeContextHolder().get() == null) {
            sharedObject.m26949x0(AbstractC2697y.m10453a(abstractC8276b));
        }
        return iM36662d;
    }

    /* JADX INFO: renamed from: b */
    public final void m36664b(int i10) {
        Pair pair;
        synchronized (this) {
            pair = (Pair) this.f32172c.remove(C8478c.m36650a(i10));
        }
        if (pair != null) {
            SharedObject sharedObject = (SharedObject) pair.getFirst();
            sharedObject.m26943C0(C8478c.m36651b(0));
            sharedObject.mo26741Y0();
        }
    }

    /* JADX INFO: renamed from: e */
    public final JavaScriptObject m36665e(SharedObject sharedObject) {
        JavaScriptObject javaScriptObjectLock;
        JavaScriptWeakObject javaScriptWeakObject;
        Intrinsics.checkNotNullParameter(sharedObject, "native");
        synchronized (this) {
            Pair pair = (Pair) this.f32172c.get(C8478c.m36650a(sharedObject.m26942B()));
            javaScriptObjectLock = (pair == null || (javaScriptWeakObject = (JavaScriptWeakObject) pair.m34240d()) == null) ? null : javaScriptWeakObject.lock();
        }
        return javaScriptObjectLock;
    }

    /* JADX INFO: renamed from: f */
    public final SharedObject m36666f(int i10) throws C6036q {
        Pair pair = (Pair) this.f32172c.get(C8478c.m36650a(m36661c(i10)));
        SharedObject sharedObject = pair != null ? (SharedObject) pair.m34239c() : null;
        if (sharedObject != null) {
            return sharedObject;
        }
        throw new C6036q();
    }

    /* JADX INFO: renamed from: g */
    public final SharedObject m36667g(int i10) {
        SharedObject sharedObject;
        synchronized (this) {
            Pair pair = (Pair) this.f32172c.get(C8478c.m36650a(i10));
            sharedObject = pair != null ? (SharedObject) pair.m34239c() : null;
        }
        return sharedObject;
    }

    /* JADX INFO: renamed from: h */
    public final JavaScriptWeakObject m36668h(SharedObject nativeObject) {
        JavaScriptWeakObject javaScriptWeakObject;
        Intrinsics.checkNotNullParameter(nativeObject, "nativeObject");
        synchronized (this) {
            Pair pair = (Pair) this.f32172c.get(C8478c.m36650a(nativeObject.m26942B()));
            javaScriptWeakObject = pair != null ? (JavaScriptWeakObject) pair.m34240d() : null;
        }
        return javaScriptWeakObject;
    }
}
