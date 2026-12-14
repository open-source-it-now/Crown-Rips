package p253V0;

import android.graphics.PointF;
import java.util.List;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2627k extends AbstractC2623g {

    /* JADX INFO: renamed from: i */
    private final PointF f9297i;

    public C2627k(List list) {
        super(list);
        this.f9297i = new PointF();
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo10154i(C6643a c6643a, float f10) {
        return mo10155j(c6643a, f10, f10, f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo10155j(C6643a c6643a, float f10, float f11, float f12) {
        Object obj;
        PointF pointF;
        Object obj2 = c6643a.f25906b;
        if (obj2 == null || (obj = c6643a.f25907c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        C6645c c6645c = this.f9266e;
        if (c6645c != null && (pointF = (PointF) c6645c.m29062b(c6643a.f25911g, c6643a.f25912h.floatValue(), pointF2, pointF3, f10, m10151e(), m10152f())) != null) {
            return pointF;
        }
        PointF pointF4 = this.f9297i;
        float f13 = pointF2.x;
        float f14 = f13 + (f11 * (pointF3.x - f13));
        float f15 = pointF2.y;
        pointF4.set(f14, f15 + (f12 * (pointF3.y - f15)));
        return this.f9297i;
    }
}
