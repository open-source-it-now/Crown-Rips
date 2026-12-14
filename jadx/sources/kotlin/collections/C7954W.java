package kotlin.collections;

import java.util.Collections;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p473m8.C8287j;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7954W {
    /* JADX INFO: renamed from: a */
    public static Set m34360a(Set builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return ((C8287j) builder).m35496d();
    }

    /* JADX INFO: renamed from: b */
    public static Set m34361b() {
        return new C8287j();
    }

    /* JADX INFO: renamed from: c */
    public static Set m34362c(int i10) {
        return new C8287j(i10);
    }

    /* JADX INFO: renamed from: d */
    public static Set m34363d(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        Intrinsics.checkNotNullExpressionValue(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
