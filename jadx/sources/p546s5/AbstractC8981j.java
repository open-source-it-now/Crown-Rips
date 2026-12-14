package p546s5;

import java.util.Arrays;

/* JADX INFO: renamed from: s5.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8981j extends AbstractC8975d {
    /* JADX INFO: renamed from: a */
    public static boolean m38485a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m38486b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
