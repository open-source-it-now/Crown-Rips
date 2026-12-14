package p098I1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: I1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0919f extends ArrayList {
    private C0919f(int i10) {
        super(i10);
    }

    /* JADX INFO: renamed from: a */
    public static C0919f m3483a(List list) {
        return new C0919f(list);
    }

    /* JADX INFO: renamed from: b */
    public static C0919f m3484b(Object... objArr) {
        C0919f c0919f = new C0919f(objArr.length);
        Collections.addAll(c0919f, objArr);
        return c0919f;
    }

    private C0919f(List list) {
        super(list);
    }
}
