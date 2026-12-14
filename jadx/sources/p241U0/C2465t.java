package p241U0;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p253V0.AbstractC2617a;
import p253V0.C2618b;
import p253V0.C2636t;
import p314a1.C3197s;
import p328b1.AbstractC3971b;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: U0.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2465t extends AbstractC2446a {

    /* JADX INFO: renamed from: q */
    private final AbstractC3971b f8677q;

    /* JADX INFO: renamed from: r */
    private final String f8678r;

    /* JADX INFO: renamed from: s */
    private final boolean f8679s;

    /* JADX INFO: renamed from: t */
    private final AbstractC2617a f8680t;

    /* JADX INFO: renamed from: u */
    private AbstractC2617a f8681u;

    public C2465t(C2250L c2250l, AbstractC3971b abstractC3971b, C3197s c3197s) {
        super(c2250l, abstractC3971b, c3197s.m12437b().m12448b(), c3197s.m12440e().m12450b(), c3197s.m12442g(), c3197s.m12444i(), c3197s.m12445j(), c3197s.m12441f(), c3197s.m12439d());
        this.f8677q = abstractC3971b;
        this.f8678r = c3197s.m12443h();
        this.f8679s = c3197s.m12446k();
        AbstractC2617a abstractC2617aMo12123l = c3197s.m12438c().mo12123l();
        this.f8680t = abstractC2617aMo12123l;
        abstractC2617aMo12123l.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l);
    }

    @Override // p241U0.AbstractC2446a, p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        if (this.f8679s) {
            return;
        }
        this.f8545i.setColor(((C2618b) this.f8680t).m10168r());
        AbstractC2617a abstractC2617a = this.f8681u;
        if (abstractC2617a != null) {
            this.f8545i.setColorFilter((ColorFilter) abstractC2617a.mo10153h());
        }
        super.mo9475d(canvas, matrix, i10, c6404b);
    }

    @Override // p241U0.AbstractC2446a, p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        super.mo9476e(obj, c6645c);
        if (obj == InterfaceC2257T.f7675b) {
            this.f8680t.m10160o(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7668N) {
            AbstractC2617a abstractC2617a = this.f8681u;
            if (abstractC2617a != null) {
                this.f8677q.m18112I(abstractC2617a);
            }
            if (c6645c == null) {
                this.f8681u = null;
                return;
            }
            C2636t c2636t = new C2636t(c6645c);
            this.f8681u = c2636t;
            c2636t.m10147a(this);
            this.f8677q.m18118j(this.f8680t);
        }
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f8678r;
    }
}
