package p395g5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: renamed from: g5.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6676m {

    /* JADX INFO: renamed from: a */
    private final C6677n[] f26093a = new C6677n[4];

    /* JADX INFO: renamed from: b */
    private final Matrix[] f26094b = new Matrix[4];

    /* JADX INFO: renamed from: c */
    private final Matrix[] f26095c = new Matrix[4];

    /* JADX INFO: renamed from: d */
    private final PointF f26096d = new PointF();

    /* JADX INFO: renamed from: e */
    private final Path f26097e = new Path();

    /* JADX INFO: renamed from: f */
    private final Path f26098f = new Path();

    /* JADX INFO: renamed from: g */
    private final C6677n f26099g = new C6677n();

    /* JADX INFO: renamed from: h */
    private final float[] f26100h = new float[2];

    /* JADX INFO: renamed from: i */
    private final float[] f26101i = new float[2];

    /* JADX INFO: renamed from: j */
    private final Path f26102j = new Path();

    /* JADX INFO: renamed from: k */
    private final Path f26103k = new Path();

    /* JADX INFO: renamed from: l */
    private boolean f26104l = true;

    /* JADX INFO: renamed from: g5.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {

        /* JADX INFO: renamed from: a */
        static final C6676m f26105a = new C6676m();
    }

    /* JADX INFO: renamed from: g5.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo29266a(C6677n c6677n, Matrix matrix, int i10);

        /* JADX INFO: renamed from: b */
        void mo29267b(C6677n c6677n, Matrix matrix, int i10);
    }

    /* JADX INFO: renamed from: g5.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final C6675l f26106a;

        /* JADX INFO: renamed from: b */
        public final Path f26107b;

        /* JADX INFO: renamed from: c */
        public final RectF f26108c;

        /* JADX INFO: renamed from: d */
        public final b f26109d;

        /* JADX INFO: renamed from: e */
        public final float f26110e;

        c(C6675l c6675l, float f10, RectF rectF, b bVar, Path path) {
            this.f26109d = bVar;
            this.f26106a = c6675l;
            this.f26110e = f10;
            this.f26108c = rectF;
            this.f26107b = path;
        }
    }

    public C6676m() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f26093a[i10] = new C6677n();
            this.f26094b[i10] = new Matrix();
            this.f26095c[i10] = new Matrix();
        }
    }

    /* JADX INFO: renamed from: a */
    private float m29338a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    /* JADX INFO: renamed from: b */
    private void m29339b(c cVar, int i10) {
        this.f26100h[0] = this.f26093a[i10].m29367k();
        this.f26100h[1] = this.f26093a[i10].m29368l();
        this.f26094b[i10].mapPoints(this.f26100h);
        if (i10 == 0) {
            Path path = cVar.f26107b;
            float[] fArr = this.f26100h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f26107b;
            float[] fArr2 = this.f26100h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f26093a[i10].m29362d(this.f26094b[i10], cVar.f26107b);
        b bVar = cVar.f26109d;
        if (bVar != null) {
            bVar.mo29267b(this.f26093a[i10], this.f26094b[i10], i10);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m29340c(c cVar, int i10) {
        int i11 = (i10 + 1) % 4;
        this.f26100h[0] = this.f26093a[i10].m29365i();
        this.f26100h[1] = this.f26093a[i10].m29366j();
        this.f26094b[i10].mapPoints(this.f26100h);
        this.f26101i[0] = this.f26093a[i11].m29367k();
        this.f26101i[1] = this.f26093a[i11].m29368l();
        this.f26094b[i11].mapPoints(this.f26101i);
        float[] fArr = this.f26100h;
        float f10 = fArr[0];
        float[] fArr2 = this.f26101i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fM29343h = m29343h(cVar.f26108c, i10);
        this.f26099g.m29370n(0.0f, 0.0f);
        C6670g c6670gM29344i = m29344i(i10, cVar.f26106a);
        c6670gM29344i.m29198b(fMax, fM29343h, cVar.f26110e, this.f26099g);
        this.f26102j.reset();
        this.f26099g.m29362d(this.f26095c[i10], this.f26102j);
        if (this.f26104l && (c6670gM29344i.m29197a() || m29346k(this.f26102j, i10) || m29346k(this.f26102j, i11))) {
            Path path = this.f26102j;
            path.op(path, this.f26098f, Path.Op.DIFFERENCE);
            this.f26100h[0] = this.f26099g.m29367k();
            this.f26100h[1] = this.f26099g.m29368l();
            this.f26095c[i10].mapPoints(this.f26100h);
            Path path2 = this.f26097e;
            float[] fArr3 = this.f26100h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f26099g.m29362d(this.f26095c[i10], this.f26097e);
        } else {
            this.f26099g.m29362d(this.f26095c[i10], cVar.f26107b);
        }
        b bVar = cVar.f26109d;
        if (bVar != null) {
            bVar.mo29266a(this.f26099g, this.f26095c[i10], i10);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m29341e(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* JADX INFO: renamed from: g */
    private AbstractC6668e m29342g(int i10, C6675l c6675l) {
        if (i10 == 1) {
            return c6675l.m29289k();
        }
        if (i10 != 2) {
            return i10 != 3 ? c6675l.m29296s() : c6675l.m29294q();
        }
        return c6675l.m29287i();
    }

    /* JADX INFO: renamed from: h */
    private float m29343h(RectF rectF, int i10) {
        float[] fArr = this.f26100h;
        C6677n c6677n = this.f26093a[i10];
        fArr[0] = c6677n.f26113c;
        fArr[1] = c6677n.f26114d;
        this.f26094b[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.f26100h[0]) : Math.abs(rectF.centerY() - this.f26100h[1]);
    }

    /* JADX INFO: renamed from: i */
    private C6670g m29344i(int i10, C6675l c6675l) {
        if (i10 == 1) {
            return c6675l.m29286h();
        }
        if (i10 != 2) {
            return i10 != 3 ? c6675l.m29292o() : c6675l.m29293p();
        }
        return c6675l.m29291n();
    }

    /* JADX INFO: renamed from: j */
    public static C6676m m29345j() {
        return a.f26105a;
    }

    /* JADX INFO: renamed from: k */
    private boolean m29346k(Path path, int i10) {
        this.f26103k.reset();
        this.f26093a[i10].m29362d(this.f26094b[i10], this.f26103k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f26103k.computeBounds(rectF, true);
        path.op(this.f26103k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX INFO: renamed from: l */
    private void m29347l(c cVar, int i10, float[] fArr) {
        m29342g(i10, cVar.f26106a).m29196b(this.f26093a[i10], 90.0f, cVar.f26110e, cVar.f26108c, fArr == null ? m29350f(i10, cVar.f26106a) : new C6666c(fArr[i10]));
        float fM29338a = m29338a(i10);
        this.f26094b[i10].reset();
        m29341e(i10, cVar.f26108c, this.f26096d);
        Matrix matrix = this.f26094b[i10];
        PointF pointF = this.f26096d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f26094b[i10].preRotate(fM29338a);
    }

    /* JADX INFO: renamed from: m */
    private void m29348m(int i10) {
        this.f26100h[0] = this.f26093a[i10].m29365i();
        this.f26100h[1] = this.f26093a[i10].m29366j();
        this.f26094b[i10].mapPoints(this.f26100h);
        float fM29338a = m29338a(i10);
        this.f26095c[i10].reset();
        Matrix matrix = this.f26095c[i10];
        float[] fArr = this.f26100h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f26095c[i10].preRotate(fM29338a);
    }

    /* JADX INFO: renamed from: d */
    public void m29349d(C6675l c6675l, float[] fArr, float f10, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f26097e.rewind();
        this.f26098f.rewind();
        this.f26098f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(c6675l, f10, rectF, bVar, path);
        for (int i10 = 0; i10 < 4; i10++) {
            m29347l(cVar, i10, fArr);
            m29348m(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            m29339b(cVar, i11);
            m29340c(cVar, i11);
        }
        path.close();
        this.f26097e.close();
        if (this.f26097e.isEmpty()) {
            return;
        }
        path.op(this.f26097e, Path.Op.UNION);
    }

    /* JADX INFO: renamed from: f */
    InterfaceC6667d m29350f(int i10, C6675l c6675l) {
        if (i10 == 1) {
            return c6675l.m29290l();
        }
        if (i10 != 2) {
            return i10 != 3 ? c6675l.m29297t() : c6675l.m29295r();
        }
        return c6675l.m29288j();
    }
}
