package p253V0;

import java.util.List;
import p378f1.AbstractC6412j;
import p391g1.C6643a;
import p391g1.C6645c;
import p391g1.C6646d;

/* JADX INFO: renamed from: V0.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2628l extends AbstractC2623g {

    /* JADX INFO: renamed from: i */
    private final C6646d f9298i;

    public C2628l(List list) {
        super(list);
        this.f9298i = new C6646d();
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C6646d mo10154i(C6643a c6643a, float f10) {
        Object obj;
        float f11;
        Object obj2 = c6643a.f25906b;
        if (obj2 == null || (obj = c6643a.f25907c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C6646d c6646d = (C6646d) obj2;
        C6646d c6646d2 = (C6646d) obj;
        C6645c c6645c = this.f9266e;
        if (c6645c != null) {
            f11 = f10;
            C6646d c6646d3 = (C6646d) c6645c.m29062b(c6643a.f25911g, c6643a.f25912h.floatValue(), c6646d, c6646d2, f11, m10151e(), m10152f());
            if (c6646d3 != null) {
                return c6646d3;
            }
        } else {
            f11 = f10;
        }
        this.f9298i.m29067d(AbstractC6412j.m27344i(c6646d.m29065b(), c6646d2.m29065b(), f11), AbstractC6412j.m27344i(c6646d.m29066c(), c6646d2.m29066c(), f11));
        return this.f9298i;
    }
}
