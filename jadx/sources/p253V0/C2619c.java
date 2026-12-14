package p253V0;

import android.graphics.Color;
import android.graphics.Matrix;
import p328b1.AbstractC3971b;
import p351d1.C5989j;
import p378f1.C6404b;
import p391g1.C6644b;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2619c implements AbstractC2617a.b {

    /* JADX INFO: renamed from: a */
    private final AbstractC3971b f9276a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2617a.b f9277b;

    /* JADX INFO: renamed from: c */
    private final AbstractC2617a f9278c;

    /* JADX INFO: renamed from: d */
    private final C2620d f9279d;

    /* JADX INFO: renamed from: e */
    private final C2620d f9280e;

    /* JADX INFO: renamed from: f */
    private final C2620d f9281f;

    /* JADX INFO: renamed from: g */
    private final C2620d f9282g;

    /* JADX INFO: renamed from: h */
    private Matrix f9283h;

    /* JADX INFO: renamed from: V0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends C6645c {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C6645c f9284d;

        a(C6645c c6645c) {
            this.f9284d = c6645c;
        }

        @Override // p391g1.C6645c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo10177a(C6644b c6644b) {
            Float f10 = (Float) this.f9284d.mo10177a(c6644b);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public C2619c(AbstractC2617a.b bVar, AbstractC3971b abstractC3971b, C5989j c5989j) {
        this.f9277b = bVar;
        this.f9276a = abstractC3971b;
        AbstractC2617a abstractC2617aMo12123l = c5989j.m25476a().mo12123l();
        this.f9278c = abstractC2617aMo12123l;
        abstractC2617aMo12123l.m10147a(this);
        abstractC3971b.m18118j(abstractC2617aMo12123l);
        C2620d c2620dMo12123l = c5989j.m25479d().mo12123l();
        this.f9279d = c2620dMo12123l;
        c2620dMo12123l.m10147a(this);
        abstractC3971b.m18118j(c2620dMo12123l);
        C2620d c2620dMo12123l2 = c5989j.m25477b().mo12123l();
        this.f9280e = c2620dMo12123l2;
        c2620dMo12123l2.m10147a(this);
        abstractC3971b.m18118j(c2620dMo12123l2);
        C2620d c2620dMo12123l3 = c5989j.m25478c().mo12123l();
        this.f9281f = c2620dMo12123l3;
        c2620dMo12123l3.m10147a(this);
        abstractC3971b.m18118j(c2620dMo12123l3);
        C2620d c2620dMo12123l4 = c5989j.m25480e().mo12123l();
        this.f9282g = c2620dMo12123l4;
        c2620dMo12123l4.m10147a(this);
        abstractC3971b.m18118j(c2620dMo12123l4);
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        this.f9277b.mo9473a();
    }

    /* JADX INFO: renamed from: b */
    public C6404b m10171b(Matrix matrix, int i10) {
        float fM10179r = this.f9280e.m10179r() * 0.017453292f;
        float fFloatValue = ((Float) this.f9281f.mo10153h()).floatValue();
        double d10 = fM10179r;
        float fSin = ((float) Math.sin(d10)) * fFloatValue;
        float fCos = ((float) Math.cos(d10 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.f9282g.mo10153h()).floatValue();
        int iIntValue = ((Integer) this.f9278c.mo10153h()).intValue();
        C6404b c6404b = new C6404b(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((((Float) this.f9279d.mo10153h()).floatValue() * i10) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        c6404b.m27299k(matrix);
        if (this.f9283h == null) {
            this.f9283h = new Matrix();
        }
        this.f9276a.f16357x.m10211i().invert(this.f9283h);
        c6404b.m27299k(this.f9283h);
        return c6404b;
    }

    /* JADX INFO: renamed from: c */
    public void m10172c(C6645c c6645c) {
        this.f9278c.m10160o(c6645c);
    }

    /* JADX INFO: renamed from: d */
    public void m10173d(C6645c c6645c) {
        this.f9280e.m10160o(c6645c);
    }

    /* JADX INFO: renamed from: e */
    public void m10174e(C6645c c6645c) {
        this.f9281f.m10160o(c6645c);
    }

    /* JADX INFO: renamed from: f */
    public void m10175f(C6645c c6645c) {
        if (c6645c == null) {
            this.f9279d.m10160o(null);
        } else {
            this.f9279d.m10160o(new a(c6645c));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m10176g(C6645c c6645c) {
        this.f9282g.m10160o(c6645c);
    }
}
