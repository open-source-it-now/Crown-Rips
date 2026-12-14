package p506p2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;

/* JADX INFO: renamed from: p2.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8584h {

    /* JADX INFO: renamed from: a */
    private final int f32406a;

    public C8584h(int i10) {
        this.f32406a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m37119a(int i10) {
        int i11 = i10 % this.f32406a;
        Integer numValueOf = Integer.valueOf(i11);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i11 + this.f32406a;
    }

    /* JADX INFO: renamed from: b */
    public final int m37120b() {
        return this.f32406a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m37121c(int i10, int i11, int i12) {
        int iM37119a = m37119a(i12 + i10);
        if (i10 < iM37119a) {
            return i10 <= i11 && i11 <= iM37119a;
        }
        return (i10 <= i11 && i11 <= this.f32406a) || (i11 >= 0 && i11 <= iM37119a);
    }

    /* JADX INFO: renamed from: d */
    public final List m37122d(int i10, int i11) {
        IntRange intRangeP = AbstractC8056f.m34721p(0, i11);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(intRangeP, 10));
        Iterator it = intRangeP.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(m37119a(((AbstractC7941I) it).nextInt() + i10)));
        }
        return arrayList;
    }
}
