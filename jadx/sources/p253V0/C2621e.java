package p253V0;

import java.util.List;
import p314a1.C3182d;
import p391g1.C6643a;

/* JADX INFO: renamed from: V0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2621e extends AbstractC2623g {

    /* JADX INFO: renamed from: i */
    private final C3182d f9286i;

    public C2621e(List list) {
        super(list);
        int iMax = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C3182d c3182d = (C3182d) ((C6643a) list.get(i10)).f25906b;
            if (c3182d != null) {
                iMax = Math.max(iMax, c3182d.m12359f());
            }
        }
        this.f9286i = new C3182d(new float[iMax], new int[iMax]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C3182d mo10154i(C6643a c6643a, float f10) {
        this.f9286i.m12360g((C3182d) c6643a.f25906b, (C3182d) c6643a.f25907c, f10);
        return this.f9286i;
    }
}
