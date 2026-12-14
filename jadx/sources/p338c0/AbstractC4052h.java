package p338c0;

import android.support.v4.media.session.AbstractC3267b;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;
import p156N.AbstractC1618W;

/* JADX INFO: renamed from: c0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4052h implements C4047c.c {

    /* JADX INFO: renamed from: d */
    final Object f16668d;

    /* JADX INFO: renamed from: e */
    final AbstractC4053i f16669e;

    /* JADX INFO: renamed from: j */
    private float f16674j;

    /* JADX INFO: renamed from: m */
    private C4047c f16677m;

    /* JADX INFO: renamed from: n */
    public static final p f16652n = new f("translationX");

    /* JADX INFO: renamed from: o */
    public static final p f16653o = new g("translationY");

    /* JADX INFO: renamed from: p */
    public static final p f16654p = new h("translationZ");

    /* JADX INFO: renamed from: q */
    public static final p f16655q = new i("scaleX");

    /* JADX INFO: renamed from: r */
    public static final p f16656r = new j("scaleY");

    /* JADX INFO: renamed from: s */
    public static final p f16657s = new k("rotation");

    /* JADX INFO: renamed from: t */
    public static final p f16658t = new l("rotationX");

    /* JADX INFO: renamed from: u */
    public static final p f16659u = new m("rotationY");

    /* JADX INFO: renamed from: v */
    public static final p f16660v = new n("x");

    /* JADX INFO: renamed from: w */
    public static final p f16661w = new a("y");

    /* JADX INFO: renamed from: x */
    public static final p f16662x = new b("z");

    /* JADX INFO: renamed from: y */
    public static final p f16663y = new c("alpha");

    /* JADX INFO: renamed from: z */
    public static final p f16664z = new d("scrollX");

    /* JADX INFO: renamed from: A */
    public static final p f16651A = new e("scrollY");

    /* JADX INFO: renamed from: a */
    float f16665a = 0.0f;

    /* JADX INFO: renamed from: b */
    float f16666b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    boolean f16667c = false;

    /* JADX INFO: renamed from: f */
    boolean f16670f = false;

    /* JADX INFO: renamed from: g */
    float f16671g = Float.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    float f16672h = -Float.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    private long f16673i = 0;

    /* JADX INFO: renamed from: k */
    private final ArrayList f16675k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private final ArrayList f16676l = new ArrayList();

    /* JADX INFO: renamed from: c0.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends p {
        a(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getY();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setY(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends p {
        b(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return AbstractC1618W.m6070J(view);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            AbstractC1618W.m6059A0(view, f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends p {
        c(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getAlpha();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends p {
        d(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getScrollX();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends p {
        e(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getScrollY();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends p {
        f(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getTranslationX();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class g extends p {
        g(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getTranslationY();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class h extends p {
        h(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return AbstractC1618W.m6067G(view);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            AbstractC1618W.m6136y0(view, f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class i extends p {
        i(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getScaleX();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class j extends p {
        j(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getScaleY();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class k extends p {
        k(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getRotation();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setRotation(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class l extends p {
        l(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getRotationX();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class m extends p {
        m(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getRotationY();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class n extends p {
        n(String str) {
            super(str, null);
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo18307a(View view) {
            return view.getX();
        }

        @Override // p338c0.AbstractC4053i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo18308b(View view, float f10) {
            view.setX(f10);
        }
    }

    /* JADX INFO: renamed from: c0.h$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class o {

        /* JADX INFO: renamed from: a */
        float f16678a;

        /* JADX INFO: renamed from: b */
        float f16679b;

        o() {
        }
    }

    /* JADX INFO: renamed from: c0.h$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class p extends AbstractC4053i {
        /* synthetic */ p(String str, f fVar) {
            this(str);
        }

        private p(String str) {
            super(str);
        }
    }

    AbstractC4052h(Object obj, AbstractC4053i abstractC4053i) {
        this.f16668d = obj;
        this.f16669e = abstractC4053i;
        if (abstractC4053i == f16657s || abstractC4053i == f16658t || abstractC4053i == f16659u) {
            this.f16674j = 0.1f;
            return;
        }
        if (abstractC4053i == f16663y) {
            this.f16674j = 0.00390625f;
        } else if (abstractC4053i == f16655q || abstractC4053i == f16656r) {
            this.f16674j = 0.002f;
        } else {
            this.f16674j = 1.0f;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m18297b(boolean z10) {
        this.f16670f = false;
        m18301c().m18287k(this);
        this.f16673i = 0L;
        this.f16667c = false;
        for (int i10 = 0; i10 < this.f16675k.size(); i10++) {
            if (this.f16675k.get(i10) != null) {
                AbstractC3267b.m12643a(this.f16675k.get(i10));
                throw null;
            }
        }
        m18299g(this.f16675k);
    }

    /* JADX INFO: renamed from: d */
    private float m18298d() {
        return this.f16669e.mo18307a(this.f16668d);
    }

    /* JADX INFO: renamed from: g */
    private static void m18299g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m18300j() {
        if (this.f16670f) {
            return;
        }
        this.f16670f = true;
        if (!this.f16667c) {
            this.f16666b = m18298d();
        }
        float f10 = this.f16666b;
        if (f10 > this.f16671g || f10 < this.f16672h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        m18301c().m18283d(this, 0L);
    }

    @Override // p338c0.C4047c.c
    /* JADX INFO: renamed from: a */
    public boolean mo18289a(long j10) {
        long j11 = this.f16673i;
        if (j11 == 0) {
            this.f16673i = j10;
            m18304h(this.f16666b);
            return false;
        }
        long j12 = j10 - j11;
        this.f16673i = j10;
        float fM18285g = m18301c().m18285g();
        boolean zMo18306k = mo18306k(fM18285g == 0.0f ? 2147483647L : (long) (j12 / fM18285g));
        float fMin = Math.min(this.f16666b, this.f16671g);
        this.f16666b = fMin;
        float fMax = Math.max(fMin, this.f16672h);
        this.f16666b = fMax;
        m18304h(fMax);
        if (zMo18306k) {
            m18297b(false);
        }
        return zMo18306k;
    }

    /* JADX INFO: renamed from: c */
    public C4047c m18301c() {
        C4047c c4047c = this.f16677m;
        return c4047c != null ? c4047c : C4047c.m18281h();
    }

    /* JADX INFO: renamed from: e */
    float m18302e() {
        return this.f16674j * 0.75f;
    }

    /* JADX INFO: renamed from: f */
    public boolean m18303f() {
        return this.f16670f;
    }

    /* JADX INFO: renamed from: h */
    void m18304h(float f10) {
        this.f16669e.mo18308b(this.f16668d, f10);
        for (int i10 = 0; i10 < this.f16676l.size(); i10++) {
            if (this.f16676l.get(i10) != null) {
                AbstractC3267b.m12643a(this.f16676l.get(i10));
                throw null;
            }
        }
        m18299g(this.f16676l);
    }

    /* JADX INFO: renamed from: i */
    public void mo18305i() {
        if (!m18301c().m18286j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f16670f) {
            return;
        }
        m18300j();
    }

    /* JADX INFO: renamed from: k */
    abstract boolean mo18306k(long j10);
}
