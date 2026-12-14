package p253V0;

import java.util.List;
import p378f1.AbstractC6412j;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2620d extends AbstractC2623g {
    public C2620d(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public float m10179r() {
        return m10180s(m10148b(), m10150d());
    }

    /* JADX INFO: renamed from: s */
    float m10180s(C6643a c6643a, float f10) {
        float f11;
        if (c6643a.f25906b == null || c6643a.f25907c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C6645c c6645c = this.f9266e;
        if (c6645c != null) {
            f11 = f10;
            Float f12 = (Float) c6645c.m29062b(c6643a.f25911g, c6643a.f25912h.floatValue(), (Float) c6643a.f25906b, (Float) c6643a.f25907c, f11, m10151e(), m10152f());
            if (f12 != null) {
                return f12.floatValue();
            }
        } else {
            f11 = f10;
        }
        return AbstractC6412j.m27344i(c6643a.m29051g(), c6643a.m29048d(), f11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float mo10154i(C6643a c6643a, float f10) {
        return Float.valueOf(m10180s(c6643a, f10));
    }
}
