package p253V0;

import java.util.List;
import p378f1.AbstractC6412j;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2622f extends AbstractC2623g {
    public C2622f(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    int m10183r(C6643a c6643a, float f10) {
        float f11;
        if (c6643a.f25906b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iM29052h = c6643a.f25907c == null ? c6643a.m29052h() : c6643a.m29049e();
        C6645c c6645c = this.f9266e;
        if (c6645c != null) {
            f11 = f10;
            Integer num = (Integer) c6645c.m29062b(c6643a.f25911g, c6643a.f25912h.floatValue(), (Integer) c6643a.f25906b, Integer.valueOf(iM29052h), f11, m10151e(), m10152f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f11 = f10;
        }
        return AbstractC6412j.m27345j(c6643a.m29052h(), iM29052h, f11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer mo10154i(C6643a c6643a, float f10) {
        return Integer.valueOf(m10183r(c6643a, f10));
    }
}
