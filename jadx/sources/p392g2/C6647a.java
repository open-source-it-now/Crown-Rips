package p392g2;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Iterator;
import p098I1.AbstractC0924k;
import p291Y2.C2918b;
import p379f2.C6430f;
import p379f2.C6431g;
import p379f2.C6439o;
import p379f2.InterfaceC6427c;
import p379f2.InterfaceC6441q;
import p416i2.InterfaceC6834c;

/* JADX INFO: renamed from: g2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6647a implements InterfaceC6834c {

    /* JADX INFO: renamed from: a */
    private final Drawable f25933a;

    /* JADX INFO: renamed from: b */
    private final Resources f25934b;

    /* JADX INFO: renamed from: c */
    private C6650d f25935c;

    /* JADX INFO: renamed from: d */
    private final C6649c f25936d;

    /* JADX INFO: renamed from: e */
    private final C6430f f25937e;

    /* JADX INFO: renamed from: f */
    private final C6431g f25938f;

    C6647a(C6648b c6648b) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f25933a = colorDrawable;
        if (C2918b.m11442d()) {
            C2918b.m11439a("GenericDraweeHierarchy()");
        }
        this.f25934b = c6648b.m29110o();
        this.f25935c = c6648b.m29113r();
        C6431g c6431g = new C6431g(colorDrawable);
        this.f25938f = c6431g;
        int i10 = 1;
        int size = c6648b.m29104i() != null ? c6648b.m29104i().size() : 1;
        int i11 = (size == 0 ? 1 : size) + (c6648b.m29107l() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i11 + 6];
        drawableArr[0] = m29069h(c6648b.m29100e(), null);
        drawableArr[1] = m29069h(c6648b.m29105j(), c6648b.m29106k());
        drawableArr[2] = m29068g(c6431g, c6648b.m29099d(), c6648b.m29098c(), c6648b.m29097b());
        drawableArr[3] = m29069h(c6648b.m29108m(), c6648b.m29109n());
        drawableArr[4] = m29069h(c6648b.m29111p(), c6648b.m29112q());
        drawableArr[5] = m29069h(c6648b.m29102g(), c6648b.m29103h());
        if (i11 > 0) {
            if (c6648b.m29104i() != null) {
                Iterator it = c6648b.m29104i().iterator();
                i10 = 0;
                while (it.hasNext()) {
                    drawableArr[i10 + 6] = m29069h((Drawable) it.next(), null);
                    i10++;
                }
            }
            if (c6648b.m29107l() != null) {
                drawableArr[i10 + 6] = m29069h(c6648b.m29107l(), null);
            }
        }
        C6430f c6430f = new C6430f(drawableArr, false, 2);
        this.f25937e = c6430f;
        c6430f.m27426u(c6648b.m29101f());
        C6649c c6649c = new C6649c(AbstractC6651e.m29136e(c6430f, this.f25935c));
        this.f25936d = c6649c;
        c6649c.mutate();
        m29077s();
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: g */
    private Drawable m29068g(Drawable drawable, InterfaceC6441q interfaceC6441q, PointF pointF, ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return AbstractC6651e.m29138g(drawable, interfaceC6441q, pointF);
    }

    /* JADX INFO: renamed from: h */
    private Drawable m29069h(Drawable drawable, InterfaceC6441q interfaceC6441q) {
        return AbstractC6651e.m29137f(AbstractC6651e.m29135d(drawable, this.f25935c, this.f25934b), interfaceC6441q);
    }

    /* JADX INFO: renamed from: i */
    private void m29070i(int i10) {
        if (i10 >= 0) {
            this.f25937e.m27422l(i10);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m29071j() {
        m29072k(1);
        m29072k(2);
        m29072k(3);
        m29072k(4);
        m29072k(5);
    }

    /* JADX INFO: renamed from: k */
    private void m29072k(int i10) {
        if (i10 >= 0) {
            this.f25937e.m27423m(i10);
        }
    }

    /* JADX INFO: renamed from: n */
    private InterfaceC6427c m29073n(int i10) {
        InterfaceC6427c interfaceC6427cM27396c = this.f25937e.m27396c(i10);
        interfaceC6427cM27396c.mo27400s();
        return interfaceC6427cM27396c.mo27400s() instanceof C6439o ? (C6439o) interfaceC6427cM27396c.mo27400s() : interfaceC6427cM27396c;
    }

    /* JADX INFO: renamed from: p */
    private C6439o m29074p(int i10) {
        InterfaceC6427c interfaceC6427cM29073n = m29073n(i10);
        return interfaceC6427cM29073n instanceof C6439o ? (C6439o) interfaceC6427cM29073n : AbstractC6651e.m29142k(interfaceC6427cM29073n, InterfaceC6441q.f24879a);
    }

    /* JADX INFO: renamed from: q */
    private boolean m29075q(int i10) {
        return m29073n(i10) instanceof C6439o;
    }

    /* JADX INFO: renamed from: r */
    private void m29076r() {
        this.f25938f.mo27399l(this.f25933a);
    }

    /* JADX INFO: renamed from: s */
    private void m29077s() {
        C6430f c6430f = this.f25937e;
        if (c6430f != null) {
            c6430f.m27419h();
            this.f25937e.m27421k();
            m29071j();
            m29070i(1);
            this.f25937e.m27424o();
            this.f25937e.m27420j();
        }
    }

    /* JADX INFO: renamed from: u */
    private void m29078u(int i10, Drawable drawable) {
        if (drawable == null) {
            this.f25937e.m27398f(i10, null);
        } else {
            m29073n(i10).mo27399l(AbstractC6651e.m29135d(drawable, this.f25935c, this.f25934b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    private void m29079x(float f10) {
        Drawable drawableM27395b = this.f25937e.m27395b(3);
        if (drawableM27395b == 0) {
            return;
        }
        if (f10 >= 0.999f) {
            if (drawableM27395b instanceof Animatable) {
                ((Animatable) drawableM27395b).stop();
            }
            m29072k(3);
        } else {
            if (drawableM27395b instanceof Animatable) {
                ((Animatable) drawableM27395b).start();
            }
            m29070i(3);
        }
        drawableM27395b.setLevel(Math.round(f10 * 10000.0f));
    }

    @Override // p416i2.InterfaceC6834c
    /* JADX INFO: renamed from: a */
    public void mo29080a(Drawable drawable) {
        this.f25936d.m29115x(drawable);
    }

    @Override // p416i2.InterfaceC6834c
    /* JADX INFO: renamed from: b */
    public void mo29081b(Throwable th) {
        this.f25937e.m27419h();
        m29071j();
        if (this.f25937e.m27395b(4) != null) {
            m29070i(4);
        } else {
            m29070i(1);
        }
        this.f25937e.m27420j();
    }

    @Override // p416i2.InterfaceC6834c
    /* JADX INFO: renamed from: c */
    public void mo29082c(Throwable th) {
        this.f25937e.m27419h();
        m29071j();
        if (this.f25937e.m27395b(5) != null) {
            m29070i(5);
        } else {
            m29070i(1);
        }
        this.f25937e.m27420j();
    }

    @Override // p416i2.InterfaceC6834c
    /* JADX INFO: renamed from: d */
    public void mo29083d(float f10, boolean z10) {
        if (this.f25937e.m27395b(3) == null) {
            return;
        }
        this.f25937e.m27419h();
        m29079x(f10);
        if (z10) {
            this.f25937e.m27424o();
        }
        this.f25937e.m27420j();
    }

    @Override // p416i2.InterfaceC6833b
    /* JADX INFO: renamed from: e */
    public Drawable mo29084e() {
        return this.f25936d;
    }

    @Override // p416i2.InterfaceC6834c
    /* JADX INFO: renamed from: f */
    public void mo29085f(Drawable drawable, float f10, boolean z10) {
        Drawable drawableM29135d = AbstractC6651e.m29135d(drawable, this.f25935c, this.f25934b);
        drawableM29135d.mutate();
        this.f25938f.mo27399l(drawableM29135d);
        this.f25937e.m27419h();
        m29071j();
        m29070i(2);
        m29079x(f10);
        if (z10) {
            this.f25937e.m27424o();
        }
        this.f25937e.m27420j();
    }

    @Override // p416i2.InterfaceC6833b
    public Rect getBounds() {
        return this.f25936d.getBounds();
    }

    /* JADX INFO: renamed from: l */
    public PointF m29086l() {
        if (m29075q(2)) {
            return m29074p(2).m27458z();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC6441q m29087m() {
        if (m29075q(2)) {
            return m29074p(2).m27454A();
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public C6650d m29088o() {
        return this.f25935c;
    }

    @Override // p416i2.InterfaceC6834c
    public void reset() {
        m29076r();
        m29077s();
    }

    /* JADX INFO: renamed from: t */
    public void m29089t(InterfaceC6441q interfaceC6441q) {
        AbstractC0924k.m3502g(interfaceC6441q);
        m29074p(2).m27456C(interfaceC6441q);
    }

    /* JADX INFO: renamed from: v */
    public void m29090v(int i10) {
        this.f25937e.m27426u(i10);
    }

    /* JADX INFO: renamed from: w */
    public void m29091w(Drawable drawable, InterfaceC6441q interfaceC6441q) {
        m29078u(1, drawable);
        m29074p(1).m27456C(interfaceC6441q);
    }

    /* JADX INFO: renamed from: y */
    public void m29092y(Drawable drawable) {
        m29078u(3, drawable);
    }

    /* JADX INFO: renamed from: z */
    public void m29093z(C6650d c6650d) {
        this.f25935c = c6650d;
        AbstractC6651e.m29141j(this.f25936d, c6650d);
        for (int i10 = 0; i10 < this.f25937e.m27397e(); i10++) {
            AbstractC6651e.m29140i(m29073n(i10), this.f25935c, this.f25934b);
        }
    }
}
