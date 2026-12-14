package p253V0;

import java.util.List;
import p378f1.AbstractC6405c;
import p378f1.AbstractC6412j;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2618b extends AbstractC2623g {
    public C2618b(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public int m10168r() {
        return m10169s(m10148b(), m10150d());
    }

    /* JADX INFO: renamed from: s */
    public int m10169s(C6643a c6643a, float f10) {
        float f11;
        Float f12;
        if (c6643a.f25906b == null || c6643a.f25907c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C6645c c6645c = this.f9266e;
        if (c6645c == null || (f12 = c6643a.f25912h) == null) {
            f11 = f10;
        } else {
            f11 = f10;
            Integer num = (Integer) c6645c.m29062b(c6643a.f25911g, f12.floatValue(), (Integer) c6643a.f25906b, (Integer) c6643a.f25907c, f11, m10151e(), m10152f());
            if (num != null) {
                return num.intValue();
            }
        }
        return AbstractC6405c.m27302c(AbstractC6412j.m27337b(f11, 0.0f, 1.0f), ((Integer) c6643a.f25906b).intValue(), ((Integer) c6643a.f25907c).intValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer mo10154i(C6643a c6643a, float f10) {
        return Integer.valueOf(m10169s(c6643a, f10));
    }
}
