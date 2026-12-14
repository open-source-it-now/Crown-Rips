package p378f1;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p241U0.InterfaceC2456k;
import p289Y0.C2900a;
import p289Y0.C2904e;
import p314a1.C3193o;

/* JADX INFO: renamed from: f1.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6412j {

    /* JADX INFO: renamed from: a */
    private static final PointF f24707a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m27336a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m27337b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    /* JADX INFO: renamed from: c */
    public static int m27338c(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m27339d(float f10, float f11, float f12) {
        return f10 >= f11 && f10 <= f12;
    }

    /* JADX INFO: renamed from: e */
    private static int m27340e(int i10, int i11) {
        int i12 = i10 / i11;
        return (((i10 ^ i11) >= 0) || i10 % i11 == 0) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: f */
    static int m27341f(float f10, float f11) {
        return m27342g((int) f10, (int) f11);
    }

    /* JADX INFO: renamed from: g */
    private static int m27342g(int i10, int i11) {
        return i10 - (i11 * m27340e(i10, i11));
    }

    /* JADX INFO: renamed from: h */
    public static void m27343h(C3193o c3193o, Path path) {
        Path path2;
        path.reset();
        PointF pointFM12421b = c3193o.m12421b();
        path.moveTo(pointFM12421b.x, pointFM12421b.y);
        f24707a.set(pointFM12421b.x, pointFM12421b.y);
        int i10 = 0;
        while (i10 < c3193o.m12420a().size()) {
            C2900a c2900a = (C2900a) c3193o.m12420a().get(i10);
            PointF pointFM11345a = c2900a.m11345a();
            PointF pointFM11346b = c2900a.m11346b();
            PointF pointFM11347c = c2900a.m11347c();
            PointF pointF = f24707a;
            if (pointFM11345a.equals(pointF) && pointFM11346b.equals(pointFM11347c)) {
                path.lineTo(pointFM11347c.x, pointFM11347c.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM11345a.x, pointFM11345a.y, pointFM11346b.x, pointFM11346b.y, pointFM11347c.x, pointFM11347c.y);
            }
            pointF.set(pointFM11347c.x, pointFM11347c.y);
            i10++;
            path = path2;
        }
        Path path3 = path;
        if (c3193o.m12423d()) {
            path3.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m27344i(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* JADX INFO: renamed from: j */
    public static int m27345j(int i10, int i11, float f10) {
        return (int) (i10 + (f10 * (i11 - i10)));
    }

    /* JADX INFO: renamed from: k */
    public static void m27346k(C2904e c2904e, int i10, List list, C2904e c2904e2, InterfaceC2456k interfaceC2456k) {
        if (c2904e.m11364c(interfaceC2456k.getName(), i10)) {
            list.add(c2904e2.m11363a(interfaceC2456k.getName()).m11369i(interfaceC2456k));
        }
    }
}
