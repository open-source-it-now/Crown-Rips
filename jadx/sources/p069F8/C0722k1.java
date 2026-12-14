package p069F8;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F8.k1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C0722k1 {

    /* JADX INFO: renamed from: a */
    private final WeakReference f2337a;

    /* JADX INFO: renamed from: b */
    private final int f2338b;

    /* JADX INFO: renamed from: c */
    private ClassLoader f2339c;

    public C0722k1(ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f2337a = new WeakReference(classLoader);
        this.f2338b = System.identityHashCode(classLoader);
        this.f2339c = classLoader;
    }

    /* JADX INFO: renamed from: a */
    public final void m2918a(ClassLoader classLoader) {
        this.f2339c = classLoader;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0722k1) && this.f2337a.get() == ((C0722k1) obj).f2337a.get();
    }

    public int hashCode() {
        return this.f2338b;
    }

    public String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f2337a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
