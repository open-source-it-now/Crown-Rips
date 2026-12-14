package p314a1;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p289Y0.C2900a;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6412j;

/* JADX INFO: renamed from: a1.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3193o {

    /* JADX INFO: renamed from: a */
    private final List f11415a;

    /* JADX INFO: renamed from: b */
    private PointF f11416b;

    /* JADX INFO: renamed from: c */
    private boolean f11417c;

    public C3193o(PointF pointF, boolean z10, List list) {
        this.f11416b = pointF;
        this.f11417c = z10;
        this.f11415a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public List m12420a() {
        return this.f11415a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m12421b() {
        return this.f11416b;
    }

    /* JADX INFO: renamed from: c */
    public void m12422c(C3193o c3193o, C3193o c3193o2, float f10) {
        if (this.f11416b == null) {
            this.f11416b = new PointF();
        }
        this.f11417c = c3193o.m12423d() || c3193o2.m12423d();
        if (c3193o.m12420a().size() != c3193o2.m12420a().size()) {
            AbstractC6407e.m27306c("Curves must have the same number of control points. Shape 1: " + c3193o.m12420a().size() + "\tShape 2: " + c3193o2.m12420a().size());
        }
        int iMin = Math.min(c3193o.m12420a().size(), c3193o2.m12420a().size());
        if (this.f11415a.size() < iMin) {
            for (int size = this.f11415a.size(); size < iMin; size++) {
                this.f11415a.add(new C2900a());
            }
        } else if (this.f11415a.size() > iMin) {
            for (int size2 = this.f11415a.size() - 1; size2 >= iMin; size2--) {
                List list = this.f11415a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM12421b = c3193o.m12421b();
        PointF pointFM12421b2 = c3193o2.m12421b();
        m12425f(AbstractC6412j.m27344i(pointFM12421b.x, pointFM12421b2.x, f10), AbstractC6412j.m27344i(pointFM12421b.y, pointFM12421b2.y, f10));
        for (int size3 = this.f11415a.size() - 1; size3 >= 0; size3--) {
            C2900a c2900a = (C2900a) c3193o.m12420a().get(size3);
            C2900a c2900a2 = (C2900a) c3193o2.m12420a().get(size3);
            PointF pointFM11345a = c2900a.m11345a();
            PointF pointFM11346b = c2900a.m11346b();
            PointF pointFM11347c = c2900a.m11347c();
            PointF pointFM11345a2 = c2900a2.m11345a();
            PointF pointFM11346b2 = c2900a2.m11346b();
            PointF pointFM11347c2 = c2900a2.m11347c();
            ((C2900a) this.f11415a.get(size3)).m11348d(AbstractC6412j.m27344i(pointFM11345a.x, pointFM11345a2.x, f10), AbstractC6412j.m27344i(pointFM11345a.y, pointFM11345a2.y, f10));
            ((C2900a) this.f11415a.get(size3)).m11349e(AbstractC6412j.m27344i(pointFM11346b.x, pointFM11346b2.x, f10), AbstractC6412j.m27344i(pointFM11346b.y, pointFM11346b2.y, f10));
            ((C2900a) this.f11415a.get(size3)).m11350f(AbstractC6412j.m27344i(pointFM11347c.x, pointFM11347c2.x, f10), AbstractC6412j.m27344i(pointFM11347c.y, pointFM11347c2.y, f10));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m12423d() {
        return this.f11417c;
    }

    /* JADX INFO: renamed from: e */
    public void m12424e(boolean z10) {
        this.f11417c = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m12425f(float f10, float f11) {
        if (this.f11416b == null) {
            this.f11416b = new PointF();
        }
        this.f11416b.set(f10, f11);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f11415a.size() + "closed=" + this.f11417c + '}';
    }

    public C3193o() {
        this.f11415a = new ArrayList();
    }
}
