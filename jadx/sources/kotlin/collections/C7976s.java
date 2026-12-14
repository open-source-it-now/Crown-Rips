package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import p485n8.AbstractC8343a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7976s extends C7975r {
    /* JADX INFO: renamed from: h */
    public static ArrayList m34522h(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(m34523i(elements, true));
    }

    /* JADX INFO: renamed from: i */
    public static final Collection m34523i(Object[] objArr, boolean z10) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        return new C7965h(objArr, z10);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Collection m34524j(Object[] objArr, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return m34523i(objArr, z10);
    }

    /* JADX INFO: renamed from: k */
    public static final int m34525k(List list, Comparable comparable, int i10, int i11) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        m34535u(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            int iA = AbstractC8343a.m35919a((Comparable) list.get(i13), comparable);
            if (iA < 0) {
                i10 = i13 + 1;
            } else {
                if (iA <= 0) {
                    return i13;
                }
                i12 = i13 - 1;
            }
        }
        return -(i10 + 1);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m34526l(List list, Comparable comparable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return m34525k(list, comparable, i10, i11);
    }

    /* JADX INFO: renamed from: m */
    public static List m34527m() {
        return C7936D.f30645a;
    }

    /* JADX INFO: renamed from: n */
    public static IntRange m34528n(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return new IntRange(0, collection.size() - 1);
    }

    /* JADX INFO: renamed from: o */
    public static int m34529o(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: p */
    public static List m34530p(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length > 0 ? C7970m.m34408d(elements) : m34527m();
    }

    /* JADX INFO: renamed from: q */
    public static List m34531q(Object obj) {
        return obj != null ? C7975r.m34519e(obj) : m34527m();
    }

    /* JADX INFO: renamed from: r */
    public static List m34532r(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return C7972o.m34440E(elements);
    }

    /* JADX INFO: renamed from: s */
    public static List m34533s(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(m34523i(elements, true));
    }

    /* JADX INFO: renamed from: t */
    public static final List m34534t(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : C7975r.m34519e(list.get(0));
        }
        return m34527m();
    }

    /* JADX INFO: renamed from: u */
    private static final void m34535u(int i10, int i11, int i12) {
        if (i11 > i12) {
            throw new IllegalArgumentException("fromIndex (" + i11 + ") is greater than toIndex (" + i12 + ").");
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i11 + ") is less than zero.");
        }
        if (i12 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i12 + ") is greater than size (" + i10 + ").");
    }

    /* JADX INFO: renamed from: v */
    public static void m34536v() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    /* JADX INFO: renamed from: w */
    public static void m34537w() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
