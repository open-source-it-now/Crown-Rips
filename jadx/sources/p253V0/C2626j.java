package p253V0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2626j extends AbstractC2623g {

    /* JADX INFO: renamed from: i */
    private final PointF f9292i;

    /* JADX INFO: renamed from: j */
    private final float[] f9293j;

    /* JADX INFO: renamed from: k */
    private final float[] f9294k;

    /* JADX INFO: renamed from: l */
    private final PathMeasure f9295l;

    /* JADX INFO: renamed from: m */
    private C2625i f9296m;

    public C2626j(List list) {
        super(list);
        this.f9292i = new PointF();
        this.f9293j = new float[2];
        this.f9294k = new float[2];
        this.f9295l = new PathMeasure();
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo10154i(C6643a c6643a, float f10) {
        float f11;
        C2625i c2625i = (C2625i) c6643a;
        Path pathM10189k = c2625i.m10189k();
        C6645c c6645c = this.f9266e;
        if (c6645c == null || c6643a.f25912h == null) {
            f11 = f10;
        } else {
            f11 = f10;
            PointF pointF = (PointF) c6645c.m29062b(c2625i.f25911g, c2625i.f25912h.floatValue(), (PointF) c2625i.f25906b, (PointF) c2625i.f25907c, m10151e(), f11, m10152f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathM10189k == null) {
            return (PointF) c6643a.f25906b;
        }
        if (this.f9296m != c2625i) {
            this.f9295l.setPath(pathM10189k, false);
            this.f9296m = c2625i;
        }
        float length = this.f9295l.getLength();
        float f12 = f11 * length;
        this.f9295l.getPosTan(f12, this.f9293j, this.f9294k);
        PointF pointF2 = this.f9292i;
        float[] fArr = this.f9293j;
        pointF2.set(fArr[0], fArr[1]);
        if (f12 < 0.0f) {
            PointF pointF3 = this.f9292i;
            float[] fArr2 = this.f9294k;
            pointF3.offset(fArr2[0] * f12, fArr2[1] * f12);
        } else if (f12 > length) {
            PointF pointF4 = this.f9292i;
            float[] fArr3 = this.f9294k;
            float f13 = f12 - length;
            pointF4.offset(fArr3[0] * f13, fArr3[1] * f13);
        }
        return this.f9292i;
    }
}
