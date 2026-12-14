package p491o2;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;

/* JADX INFO: renamed from: o2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8399c {

    /* JADX INFO: renamed from: a */
    private final int f31820a;

    public C8399c(int i10) {
        this.f31820a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final Map m36274a(int i10, int i11, int i12) {
        float fB = AbstractC8056f.m34707b(AbstractC8056f.m34712g(AbstractC8056f.m34708c(i12, 1), this.f31820a) * m36275b(i10), 0.0f);
        float f10 = i11;
        float f11 = f10 / AbstractC8056f.m34711f(fB, f10);
        int i13 = 0;
        IntRange intRangeP = AbstractC8056f.m34721p(0, i11);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(intRangeP, 10)), 16));
        for (Object obj : intRangeP) {
            int iIntValue = ((Number) obj).intValue();
            if (((int) (iIntValue % f11)) == 0) {
                i13 = iIntValue;
            }
            linkedHashMap.put(obj, Integer.valueOf(i13));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: b */
    public final float m36275b(int i10) {
        return i10 / 1000.0f;
    }
}
