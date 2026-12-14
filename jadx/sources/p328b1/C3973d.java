package p328b1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p217S0.C2250L;
import p217S0.C2253O;
import p217S0.InterfaceC2257T;
import p229T0.C2355a;
import p253V0.AbstractC2617a;
import p253V0.C2619c;
import p253V0.C2636t;
import p378f1.AbstractC6418p;
import p378f1.C6404b;
import p378f1.C6416n;
import p391g1.C6645c;

/* JADX INFO: renamed from: b1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3973d extends AbstractC3971b {

    /* JADX INFO: renamed from: D */
    private final Paint f16373D;

    /* JADX INFO: renamed from: E */
    private final Rect f16374E;

    /* JADX INFO: renamed from: F */
    private final Rect f16375F;

    /* JADX INFO: renamed from: G */
    private final RectF f16376G;

    /* JADX INFO: renamed from: H */
    private final C2253O f16377H;

    /* JADX INFO: renamed from: I */
    private AbstractC2617a f16378I;

    /* JADX INFO: renamed from: J */
    private AbstractC2617a f16379J;

    /* JADX INFO: renamed from: K */
    private C2619c f16380K;

    /* JADX INFO: renamed from: L */
    private C6416n f16381L;

    /* JADX INFO: renamed from: M */
    private C6416n.b f16382M;

    C3973d(C2250L c2250l, C3974e c3974e) {
        super(c2250l, c3974e);
        this.f16373D = new C2355a(3);
        this.f16374E = new Rect();
        this.f16375F = new Rect();
        this.f16376G = new RectF();
        this.f16377H = c2250l.m8755P(c3974e.m18139n());
        if (m18108A() != null) {
            this.f16380K = new C2619c(this, this, m18108A());
        }
    }

    /* JADX INFO: renamed from: Q */
    private Bitmap m18125Q() {
        Bitmap bitmap;
        AbstractC2617a abstractC2617a = this.f16379J;
        if (abstractC2617a != null && (bitmap = (Bitmap) abstractC2617a.mo10153h()) != null) {
            return bitmap;
        }
        Bitmap bitmapM8740G = this.f16349p.m8740G(this.f16350q.m18139n());
        if (bitmapM8740G != null) {
            return bitmapM8740G;
        }
        C2253O c2253o = this.f16377H;
        if (c2253o != null) {
            return c2253o.m8806b();
        }
        return null;
    }

    @Override // p328b1.AbstractC3971b, p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        C2619c c2619c;
        C2619c c2619c2;
        C2619c c2619c3;
        C2619c c2619c4;
        C2619c c2619c5;
        super.mo9476e(obj, c6645c);
        if (obj == InterfaceC2257T.f7668N) {
            if (c6645c == null) {
                this.f16378I = null;
                return;
            } else {
                this.f16378I = new C2636t(c6645c);
                return;
            }
        }
        if (obj == InterfaceC2257T.f7671Q) {
            if (c6645c == null) {
                this.f16379J = null;
                return;
            } else {
                this.f16379J = new C2636t(c6645c);
                return;
            }
        }
        if (obj == InterfaceC2257T.f7678e && (c2619c5 = this.f16380K) != null) {
            c2619c5.m10172c(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7664J && (c2619c4 = this.f16380K) != null) {
            c2619c4.m10175f(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7665K && (c2619c3 = this.f16380K) != null) {
            c2619c3.m10173d(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7666L && (c2619c2 = this.f16380K) != null) {
            c2619c2.m10174e(c6645c);
        } else {
            if (obj != InterfaceC2257T.f7667M || (c2619c = this.f16380K) == null) {
                return;
            }
            c2619c.m10176g(c6645c);
        }
    }

    @Override // p328b1.AbstractC3971b, p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        Bitmap bitmapM18125Q;
        super.mo9477f(rectF, matrix, z10);
        if (this.f16377H != null) {
            float fM27375e = AbstractC6418p.m27375e();
            if (this.f16349p.m8757Q() || (bitmapM18125Q = m18125Q()) == null) {
                rectF.set(0.0f, 0.0f, this.f16377H.m8810f() * fM27375e, this.f16377H.m8808d() * fM27375e);
            } else {
                rectF.set(0.0f, 0.0f, bitmapM18125Q.getWidth() * fM27375e, bitmapM18125Q.getHeight() * fM27375e);
            }
            this.f16348o.mapRect(rectF);
        }
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: v */
    public void mo18119v(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        Bitmap bitmapM18125Q = m18125Q();
        if (bitmapM18125Q == null || bitmapM18125Q.isRecycled() || this.f16377H == null) {
            return;
        }
        float fM27375e = AbstractC6418p.m27375e();
        this.f16373D.setAlpha(i10);
        AbstractC2617a abstractC2617a = this.f16378I;
        if (abstractC2617a != null) {
            this.f16373D.setColorFilter((ColorFilter) abstractC2617a.mo10153h());
        }
        C2619c c2619c = this.f16380K;
        if (c2619c != null) {
            c6404b = c2619c.m10171b(matrix, i10);
        }
        this.f16374E.set(0, 0, bitmapM18125Q.getWidth(), bitmapM18125Q.getHeight());
        if (this.f16349p.m8757Q()) {
            this.f16375F.set(0, 0, (int) (this.f16377H.m8810f() * fM27375e), (int) (this.f16377H.m8808d() * fM27375e));
        } else {
            this.f16375F.set(0, 0, (int) (bitmapM18125Q.getWidth() * fM27375e), (int) (bitmapM18125Q.getHeight() * fM27375e));
        }
        boolean z10 = c6404b != null;
        if (z10) {
            if (this.f16381L == null) {
                this.f16381L = new C6416n();
            }
            if (this.f16382M == null) {
                this.f16382M = new C6416n.b();
            }
            this.f16382M.m27365f();
            c6404b.m27292d(i10, this.f16382M);
            RectF rectF = this.f16376G;
            Rect rect = this.f16375F;
            rectF.set(rect.left, rect.top, rect.right, rect.bottom);
            matrix.mapRect(this.f16376G);
            canvas = this.f16381L.m27359j(canvas, this.f16376G, this.f16382M);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapM18125Q, this.f16374E, this.f16375F, this.f16373D);
        if (z10) {
            this.f16381L.m27357e();
            if (this.f16381L.m27358f()) {
                return;
            }
        }
        canvas.restore();
    }
}
