package p118J9;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;

/* JADX INFO: renamed from: J9.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1131z {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap f3668a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f3669b = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final int m4253g(AbstractC1131z abstractC1131z, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return abstractC1131z.f3669b.getAndIncrement();
    }

    /* JADX INFO: renamed from: b */
    public final Map m4254b() {
        return this.f3668a;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo1558c(ConcurrentHashMap concurrentHashMap, String str, Function1 function1);

    /* JADX INFO: renamed from: d */
    public final C1119n m4255d(InterfaceC8064d kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        return new C1119n(m4257f(kClass));
    }

    /* JADX INFO: renamed from: e */
    public final int m4256e(String keyQualifiedName) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        return mo1558c(this.f3668a, keyQualifiedName, new C1130y(this));
    }

    /* JADX INFO: renamed from: f */
    public final int m4257f(InterfaceC8064d kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String strMo2719c = kClass.mo2719c();
        Intrinsics.m34619d(strMo2719c);
        return m4256e(strMo2719c);
    }

    /* JADX INFO: renamed from: h */
    protected final Collection m4258h() {
        Collection collectionValues = this.f3668a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
