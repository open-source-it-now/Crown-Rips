package p250U9;

import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2596k {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m10079b(Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return m10078a(obj);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m10080c(Object obj, Object obj2) {
        if (obj == null) {
            return m10078a(obj2);
        }
        if (obj instanceof ArrayList) {
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(obj2);
            return m10078a(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return m10078a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static Object m10078a(Object obj) {
        return obj;
    }
}
