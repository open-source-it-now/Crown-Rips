package p485n8;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: n8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8344b {
    /* JADX INFO: renamed from: a */
    public static int m35919a(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: b */
    public static int m35920b(Object obj, Object obj2, Function1... selectors) {
        Intrinsics.checkNotNullParameter(selectors, "selectors");
        if (selectors.length > 0) {
            return m35921c(obj, obj2, selectors);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX INFO: renamed from: c */
    private static final int m35921c(Object obj, Object obj2, Function1[] function1Arr) {
        for (Function1 function1 : function1Arr) {
            int iM35919a = m35919a((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
            if (iM35919a != 0) {
                return iM35919a;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static Comparator m35922d() {
        C8347e c8347e = C8347e.f31598a;
        Intrinsics.m34620e(c8347e, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return c8347e;
    }

    /* JADX INFO: renamed from: e */
    public static Comparator m35923e() {
        C8348f c8348f = C8348f.f31599a;
        Intrinsics.m34620e(c8348f, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>");
        return c8348f;
    }
}
