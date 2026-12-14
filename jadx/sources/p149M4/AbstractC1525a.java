package p149M4;

import android.util.SparseArray;
import java.util.HashMap;
import p632z4.EnumC9488e;

/* JADX INFO: renamed from: M4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1525a {

    /* JADX INFO: renamed from: a */
    private static SparseArray f5072a = new SparseArray();

    /* JADX INFO: renamed from: b */
    private static HashMap f5073b;

    static {
        HashMap map = new HashMap();
        f5073b = map;
        map.put(EnumC9488e.DEFAULT, 0);
        f5073b.put(EnumC9488e.VERY_LOW, 1);
        f5073b.put(EnumC9488e.HIGHEST, 2);
        for (EnumC9488e enumC9488e : f5073b.keySet()) {
            f5072a.append(((Integer) f5073b.get(enumC9488e)).intValue(), enumC9488e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m5784a(EnumC9488e enumC9488e) {
        Integer num = (Integer) f5073b.get(enumC9488e);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC9488e);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC9488e m5785b(int i10) {
        EnumC9488e enumC9488e = (EnumC9488e) f5072a.get(i10);
        if (enumC9488e != null) {
            return enumC9488e;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }
}
