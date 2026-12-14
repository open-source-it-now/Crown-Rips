package kotlin.collections;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7982y extends C7981x {
    /* JADX INFO: renamed from: O */
    public static List m34555O(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return new C7951T(list);
    }

    /* JADX INFO: renamed from: P */
    public static List m34556P(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return new C7950S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final int m34557Q(List list, int i10) {
        if (i10 >= 0 && i10 <= C7976s.m34529o(list)) {
            return C7976s.m34529o(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new IntRange(0, C7976s.m34529o(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final int m34558R(List list, int i10) {
        return C7976s.m34529o(list) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final int m34559S(List list, int i10) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new IntRange(0, list.size()) + "].");
    }
}
