package p069F8;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.internal.Intrinsics;
import p201Q8.C2090k;
import p213R8.AbstractC2182f;

/* JADX INFO: renamed from: F8.Z0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0689Z0 {

    /* JADX INFO: renamed from: a */
    private static final ConcurrentMap f2279a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static final C2090k m2779a(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoaderM8281j = AbstractC2182f.m8281j(cls);
        C0722k1 c0722k1 = new C0722k1(classLoaderM8281j);
        ConcurrentMap concurrentMap = f2279a;
        WeakReference weakReference = (WeakReference) concurrentMap.get(c0722k1);
        if (weakReference != null) {
            C2090k c2090k = (C2090k) weakReference.get();
            if (c2090k != null) {
                return c2090k;
            }
            concurrentMap.remove(c0722k1, weakReference);
        }
        C2090k c2090kM8098a = C2090k.f7220c.m8098a(classLoaderM8281j);
        while (true) {
            try {
                ConcurrentMap concurrentMap2 = f2279a;
                WeakReference weakReference2 = (WeakReference) concurrentMap2.putIfAbsent(c0722k1, new WeakReference(c2090kM8098a));
                if (weakReference2 == null) {
                    c0722k1.m2918a(null);
                    return c2090kM8098a;
                }
                C2090k c2090k2 = (C2090k) weakReference2.get();
                if (c2090k2 != null) {
                    c0722k1.m2918a(null);
                    return c2090k2;
                }
                concurrentMap2.remove(c0722k1, weakReference2);
            } catch (Throwable th) {
                c0722k1.m2918a(null);
                throw th;
            }
        }
    }
}
