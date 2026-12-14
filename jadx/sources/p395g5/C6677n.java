package p395g5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p382f5.C6479a;

/* JADX INFO: renamed from: g5.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6677n {

    /* JADX INFO: renamed from: a */
    public float f26111a;

    /* JADX INFO: renamed from: b */
    public float f26112b;

    /* JADX INFO: renamed from: c */
    public float f26113c;

    /* JADX INFO: renamed from: d */
    public float f26114d;

    /* JADX INFO: renamed from: e */
    public float f26115e;

    /* JADX INFO: renamed from: f */
    public float f26116f;

    /* JADX INFO: renamed from: g */
    private final List f26117g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private final List f26118h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private boolean f26119i;

    /* JADX INFO: renamed from: g5.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends g {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f26120c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Matrix f26121d;

        a(List list, Matrix matrix) {
            this.f26120c = list;
            this.f26121d = matrix;
        }

        @Override // p395g5.C6677n.g
        /* JADX INFO: renamed from: a */
        public void mo29372a(Matrix matrix, C6479a c6479a, int i10, Canvas canvas) {
            Iterator it = this.f26120c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).mo29372a(this.f26121d, c6479a, i10, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: g5.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends g {

        /* JADX INFO: renamed from: c */
        private final d f26123c;

        public b(d dVar) {
            this.f26123c = dVar;
        }

        @Override // p395g5.C6677n.g
        /* JADX INFO: renamed from: a */
        public void mo29372a(Matrix matrix, C6479a c6479a, int i10, Canvas canvas) {
            c6479a.m27574a(canvas, matrix, new RectF(this.f26123c.m29383k(), this.f26123c.m29387o(), this.f26123c.m29384l(), this.f26123c.m29382j()), i10, this.f26123c.m29385m(), this.f26123c.m29386n());
        }
    }

    /* JADX INFO: renamed from: g5.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c extends g {

        /* JADX INFO: renamed from: c */
        private final e f26124c;

        /* JADX INFO: renamed from: d */
        private final float f26125d;

        /* JADX INFO: renamed from: e */
        private final float f26126e;

        public c(e eVar, float f10, float f11) {
            this.f26124c = eVar;
            this.f26125d = f10;
            this.f26126e = f11;
        }

        @Override // p395g5.C6677n.g
        /* JADX INFO: renamed from: a */
        public void mo29372a(Matrix matrix, C6479a c6479a, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f26124c.f26135c - this.f26126e, this.f26124c.f26134b - this.f26125d), 0.0f);
            this.f26138a.set(matrix);
            this.f26138a.preTranslate(this.f26125d, this.f26126e);
            this.f26138a.preRotate(m29373c());
            c6479a.m27575b(canvas, this.f26138a, rectF, i10);
        }

        /* JADX INFO: renamed from: c */
        float m29373c() {
            return (float) Math.toDegrees(Math.atan((this.f26124c.f26135c - this.f26126e) / (this.f26124c.f26134b - this.f26125d)));
        }
    }

    /* JADX INFO: renamed from: g5.n$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d extends f {

        /* JADX INFO: renamed from: h */
        private static final RectF f26127h = new RectF();

        /* JADX INFO: renamed from: b */
        public float f26128b;

        /* JADX INFO: renamed from: c */
        public float f26129c;

        /* JADX INFO: renamed from: d */
        public float f26130d;

        /* JADX INFO: renamed from: e */
        public float f26131e;

        /* JADX INFO: renamed from: f */
        public float f26132f;

        /* JADX INFO: renamed from: g */
        public float f26133g;

        public d(float f10, float f11, float f12, float f13) {
            m29389q(f10);
            m29393u(f11);
            m29390r(f12);
            m29388p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public float m29382j() {
            return this.f26131e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public float m29383k() {
            return this.f26128b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public float m29384l() {
            return this.f26130d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public float m29385m() {
            return this.f26132f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public float m29386n() {
            return this.f26133g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public float m29387o() {
            return this.f26129c;
        }

        /* JADX INFO: renamed from: p */
        private void m29388p(float f10) {
            this.f26131e = f10;
        }

        /* JADX INFO: renamed from: q */
        private void m29389q(float f10) {
            this.f26128b = f10;
        }

        /* JADX INFO: renamed from: r */
        private void m29390r(float f10) {
            this.f26130d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public void m29391s(float f10) {
            this.f26132f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public void m29392t(float f10) {
            this.f26133g = f10;
        }

        /* JADX INFO: renamed from: u */
        private void m29393u(float f10) {
            this.f26129c = f10;
        }

        @Override // p395g5.C6677n.f
        /* JADX INFO: renamed from: a */
        public void mo29394a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f26136a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f26127h;
            rectF.set(m29383k(), m29387o(), m29384l(), m29382j());
            path.arcTo(rectF, m29385m(), m29386n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: g5.n$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class e extends f {

        /* JADX INFO: renamed from: b */
        private float f26134b;

        /* JADX INFO: renamed from: c */
        private float f26135c;

        @Override // p395g5.C6677n.f
        /* JADX INFO: renamed from: a */
        public void mo29394a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f26136a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f26134b, this.f26135c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: g5.n$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        protected final Matrix f26136a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo29394a(Matrix matrix, Path path);
    }

    /* JADX INFO: renamed from: g5.n$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class g {

        /* JADX INFO: renamed from: b */
        static final Matrix f26137b = new Matrix();

        /* JADX INFO: renamed from: a */
        final Matrix f26138a = new Matrix();

        g() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo29372a(Matrix matrix, C6479a c6479a, int i10, Canvas canvas);

        /* JADX INFO: renamed from: b */
        public final void m29399b(C6479a c6479a, int i10, Canvas canvas) {
            mo29372a(f26137b, c6479a, i10, canvas);
        }
    }

    public C6677n() {
        m29370n(0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: b */
    private void m29351b(float f10) {
        if (m29353g() == f10) {
            return;
        }
        float fM29353g = ((f10 - m29353g()) + 360.0f) % 360.0f;
        if (fM29353g > 180.0f) {
            return;
        }
        d dVar = new d(m29365i(), m29366j(), m29365i(), m29366j());
        dVar.m29391s(m29353g());
        dVar.m29392t(fM29353g);
        this.f26118h.add(new b(dVar));
        m29355p(f10);
    }

    /* JADX INFO: renamed from: c */
    private void m29352c(g gVar, float f10, float f11) {
        m29351b(f10);
        this.f26118h.add(gVar);
        m29355p(f11);
    }

    /* JADX INFO: renamed from: g */
    private float m29353g() {
        return this.f26115e;
    }

    /* JADX INFO: renamed from: h */
    private float m29354h() {
        return this.f26116f;
    }

    /* JADX INFO: renamed from: p */
    private void m29355p(float f10) {
        this.f26115e = f10;
    }

    /* JADX INFO: renamed from: q */
    private void m29356q(float f10) {
        this.f26116f = f10;
    }

    /* JADX INFO: renamed from: r */
    private void m29357r(float f10) {
        this.f26113c = f10;
    }

    /* JADX INFO: renamed from: s */
    private void m29358s(float f10) {
        this.f26114d = f10;
    }

    /* JADX INFO: renamed from: t */
    private void m29359t(float f10) {
        this.f26111a = f10;
    }

    /* JADX INFO: renamed from: u */
    private void m29360u(float f10) {
        this.f26112b = f10;
    }

    /* JADX INFO: renamed from: a */
    public void m29361a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.m29391s(f14);
        dVar.m29392t(f15);
        this.f26117g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        m29352c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        m29357r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        m29358s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    /* JADX INFO: renamed from: d */
    public void m29362d(Matrix matrix, Path path) {
        int size = this.f26117g.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f) this.f26117g.get(i10)).mo29394a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m29363e() {
        return this.f26119i;
    }

    /* JADX INFO: renamed from: f */
    g m29364f(Matrix matrix) {
        m29351b(m29354h());
        return new a(new ArrayList(this.f26118h), new Matrix(matrix));
    }

    /* JADX INFO: renamed from: i */
    float m29365i() {
        return this.f26113c;
    }

    /* JADX INFO: renamed from: j */
    float m29366j() {
        return this.f26114d;
    }

    /* JADX INFO: renamed from: k */
    float m29367k() {
        return this.f26111a;
    }

    /* JADX INFO: renamed from: l */
    float m29368l() {
        return this.f26112b;
    }

    /* JADX INFO: renamed from: m */
    public void m29369m(float f10, float f11) {
        e eVar = new e();
        eVar.f26134b = f10;
        eVar.f26135c = f11;
        this.f26117g.add(eVar);
        c cVar = new c(eVar, m29365i(), m29366j());
        m29352c(cVar, cVar.m29373c() + 270.0f, cVar.m29373c() + 270.0f);
        m29357r(f10);
        m29358s(f11);
    }

    /* JADX INFO: renamed from: n */
    public void m29370n(float f10, float f11) {
        m29371o(f10, f11, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: o */
    public void m29371o(float f10, float f11, float f12, float f13) {
        m29359t(f10);
        m29360u(f11);
        m29357r(f10);
        m29358s(f11);
        m29355p(f12);
        m29356q((f12 + f13) % 360.0f);
        this.f26117g.clear();
        this.f26118h.clear();
        this.f26119i = false;
    }
}
