package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p473m8.C8279b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.collections.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7975r {
    /* JADX INFO: renamed from: a */
    public static List m34515a(List builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        return ((C8279b) builder).m35409u();
    }

    /* JADX INFO: renamed from: b */
    public static final Object[] m34516b(Object[] objArr, boolean z10) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        if (z10 && Intrinsics.m34617b(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: c */
    public static List m34517c() {
        return new C8279b(0, 1, null);
    }

    /* JADX INFO: renamed from: d */
    public static List m34518d(int i10) {
        return new C8279b(i10);
    }

    /* JADX INFO: renamed from: e */
    public static List m34519e(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        Intrinsics.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    /* JADX INFO: renamed from: f */
    public static List m34520f(Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        List listM34266V0 = CollectionsKt___CollectionsKt.m34266V0(iterable);
        Collections.shuffle(listM34266V0);
        return listM34266V0;
    }

    /* JADX INFO: renamed from: g */
    public static Object[] m34521g(int i10, Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }
}
