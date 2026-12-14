package p496o7;

import expo.modules.kotlin.jni.JavaScriptObject;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import expo.modules.kotlin.sharedobjects.SharedObject;
import kotlin.jvm.internal.Intrinsics;
import p472m7.AbstractC8276b;

/* JADX INFO: renamed from: o7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8478c {

    /* JADX INFO: renamed from: a */
    private final int f32169a;

    private /* synthetic */ C8478c(int i10) {
        this.f32169a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C8478c m36650a(int i10) {
        return new C8478c(i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m36652c(int i10, Object obj) {
        return (obj instanceof C8478c) && i10 == ((C8478c) obj).m36659j();
    }

    /* JADX INFO: renamed from: d */
    public static int m36653d(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: e */
    public static final JavaScriptObject m36654e(int i10, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        SharedObject sharedObjectM36656g = m36656g(i10, runtime);
        if (sharedObjectM36656g == null) {
            return null;
        }
        return runtime.mo35371e().m36665e(sharedObjectM36656g);
    }

    /* JADX INFO: renamed from: f */
    public static final SharedObject m36655f(int i10, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        return runtime.mo35371e().m36666f(i10);
    }

    /* JADX INFO: renamed from: g */
    public static final SharedObject m36656g(int i10, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        return runtime.mo35371e().m36667g(i10);
    }

    /* JADX INFO: renamed from: h */
    public static String m36657h(int i10) {
        return "SharedObjectId(value=" + i10 + ")";
    }

    /* JADX INFO: renamed from: i */
    public static final JavaScriptWeakObject m36658i(int i10, AbstractC8276b runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        SharedObject sharedObjectM36656g = m36656g(i10, runtime);
        if (sharedObjectM36656g == null) {
            return null;
        }
        return runtime.mo35371e().m36668h(sharedObjectM36656g);
    }

    public boolean equals(Object obj) {
        return m36652c(this.f32169a, obj);
    }

    public int hashCode() {
        return m36653d(this.f32169a);
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int m36659j() {
        return this.f32169a;
    }

    public String toString() {
        return m36657h(this.f32169a);
    }

    /* JADX INFO: renamed from: b */
    public static int m36651b(int i10) {
        return i10;
    }
}
