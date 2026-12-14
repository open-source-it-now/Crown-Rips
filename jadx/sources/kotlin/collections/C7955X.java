package kotlin.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7955X extends C7954W {
    /* JADX INFO: renamed from: e */
    public static Set m34364e() {
        return C7938F.f30647a;
    }

    /* JADX INFO: renamed from: f */
    public static HashSet m34365f(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return (HashSet) C7972o.m34433A0(elements, new HashSet(C7946N.m34329e(elements.length)));
    }

    /* JADX INFO: renamed from: g */
    public static LinkedHashSet m34366g(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return (LinkedHashSet) C7972o.m34433A0(elements, new LinkedHashSet(C7946N.m34329e(elements.length)));
    }

    /* JADX INFO: renamed from: h */
    public static Set m34367h(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return (Set) C7972o.m34433A0(elements, new LinkedHashSet(C7946N.m34329e(elements.length)));
    }

    /* JADX INFO: renamed from: i */
    public static final Set m34368i(Set set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C7954W.m34363d(set.iterator().next());
        }
        return m34364e();
    }

    /* JADX INFO: renamed from: j */
    public static Set m34369j(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return C7972o.m34475V0(elements);
    }
}
