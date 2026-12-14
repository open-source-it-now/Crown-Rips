package p328b1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p024C.AbstractC0227f;
import p217S0.AbstractC2271e;
import p217S0.C2250L;
import p217S0.C2277k;
import p229T0.C2355a;
import p241U0.InterfaceC2450e;
import p253V0.AbstractC2617a;
import p253V0.C2620d;
import p253V0.C2624h;
import p253V0.C2635s;
import p289Y0.C2904e;
import p289Y0.InterfaceC2905f;
import p314a1.C3179a;
import p314a1.C3187i;
import p314a1.EnumC3186h;
import p351d1.C5989j;
import p378f1.AbstractC6407e;
import p378f1.AbstractC6418p;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: b1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3971b implements InterfaceC2450e, AbstractC2617a.b, InterfaceC2905f {

    /* JADX INFO: renamed from: A */
    private Paint f16331A;

    /* JADX INFO: renamed from: B */
    float f16332B;

    /* JADX INFO: renamed from: C */
    BlurMaskFilter f16333C;

    /* JADX INFO: renamed from: a */
    private final Path f16334a = new Path();

    /* JADX INFO: renamed from: b */
    private final Matrix f16335b = new Matrix();

    /* JADX INFO: renamed from: c */
    private final Matrix f16336c = new Matrix();

    /* JADX INFO: renamed from: d */
    private final Paint f16337d = new C2355a(1);

    /* JADX INFO: renamed from: e */
    private final Paint f16338e;

    /* JADX INFO: renamed from: f */
    private final Paint f16339f;

    /* JADX INFO: renamed from: g */
    private final Paint f16340g;

    /* JADX INFO: renamed from: h */
    private final Paint f16341h;

    /* JADX INFO: renamed from: i */
    private final RectF f16342i;

    /* JADX INFO: renamed from: j */
    private final RectF f16343j;

    /* JADX INFO: renamed from: k */
    private final RectF f16344k;

    /* JADX INFO: renamed from: l */
    private final RectF f16345l;

    /* JADX INFO: renamed from: m */
    private final RectF f16346m;

    /* JADX INFO: renamed from: n */
    private final String f16347n;

    /* JADX INFO: renamed from: o */
    protected final Matrix f16348o;

    /* JADX INFO: renamed from: p */
    final C2250L f16349p;

    /* JADX INFO: renamed from: q */
    final C3974e f16350q;

    /* JADX INFO: renamed from: r */
    private C2624h f16351r;

    /* JADX INFO: renamed from: s */
    private C2620d f16352s;

    /* JADX INFO: renamed from: t */
    private AbstractC3971b f16353t;

    /* JADX INFO: renamed from: u */
    private AbstractC3971b f16354u;

    /* JADX INFO: renamed from: v */
    private List f16355v;

    /* JADX INFO: renamed from: w */
    private final List f16356w;

    /* JADX INFO: renamed from: x */
    public final C2635s f16357x;

    /* JADX INFO: renamed from: y */
    private boolean f16358y;

    /* JADX INFO: renamed from: z */
    private boolean f16359z;

    /* JADX INFO: renamed from: b1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f16360a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f16361b;

        static {
            int[] iArr = new int[C3187i.a.values().length];
            f16361b = iArr;
            try {
                iArr[C3187i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16361b[C3187i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16361b[C3187i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16361b[C3187i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C3974e.a.values().length];
            f16360a = iArr2;
            try {
                iArr2[C3974e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16360a[C3974e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16360a[C3974e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16360a[C3974e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16360a[C3974e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f16360a[C3974e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f16360a[C3974e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    AbstractC3971b(C2250L c2250l, C3974e c3974e) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f16338e = new C2355a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f16339f = new C2355a(1, mode2);
        C2355a c2355a = new C2355a(1);
        this.f16340g = c2355a;
        this.f16341h = new C2355a(PorterDuff.Mode.CLEAR);
        this.f16342i = new RectF();
        this.f16343j = new RectF();
        this.f16344k = new RectF();
        this.f16345l = new RectF();
        this.f16346m = new RectF();
        this.f16348o = new Matrix();
        this.f16356w = new ArrayList();
        this.f16358y = true;
        this.f16332B = 0.0f;
        this.f16349p = c2250l;
        this.f16350q = c3974e;
        this.f16347n = c3974e.m18135j() + "#draw";
        if (c3974e.m18134i() == C3974e.b.INVERT) {
            c2355a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c2355a.setXfermode(new PorterDuffXfermode(mode));
        }
        C2635s c2635sM12132b = c3974e.m18149x().m12132b();
        this.f16357x = c2635sM12132b;
        c2635sM12132b.m10208e(this);
        if (c3974e.m18133h() != null && !c3974e.m18133h().isEmpty()) {
            C2624h c2624h = new C2624h(c3974e.m18133h());
            this.f16351r = c2624h;
            Iterator it = c2624h.m10185a().iterator();
            while (it.hasNext()) {
                ((AbstractC2617a) it.next()).m10147a(this);
            }
            for (AbstractC2617a abstractC2617a : this.f16351r.m10187c()) {
                m18118j(abstractC2617a);
                abstractC2617a.m10147a(this);
            }
        }
        m18095P();
    }

    /* JADX INFO: renamed from: E */
    private void m18090E(RectF rectF, Matrix matrix) {
        this.f16344k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m18110C()) {
            int size = this.f16351r.m10186b().size();
            for (int i10 = 0; i10 < size; i10++) {
                C3187i c3187i = (C3187i) this.f16351r.m10186b().get(i10);
                Path path = (Path) ((AbstractC2617a) this.f16351r.m10185a().get(i10)).mo10153h();
                if (path != null) {
                    this.f16334a.set(path);
                    this.f16334a.transform(matrix);
                    int i11 = a.f16361b[c3187i.m12385a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && c3187i.m12388d()) {
                        return;
                    }
                    this.f16334a.computeBounds(this.f16346m, false);
                    if (i10 == 0) {
                        this.f16344k.set(this.f16346m);
                    } else {
                        RectF rectF2 = this.f16344k;
                        rectF2.set(Math.min(rectF2.left, this.f16346m.left), Math.min(this.f16344k.top, this.f16346m.top), Math.max(this.f16344k.right, this.f16346m.right), Math.max(this.f16344k.bottom, this.f16346m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f16344k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m18091F(RectF rectF, Matrix matrix) {
        if (m18111D() && this.f16350q.m18134i() != C3974e.b.INVERT) {
            this.f16345l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f16353t.mo9477f(this.f16345l, matrix, true);
            if (rectF.intersect(this.f16345l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m18092G() {
        this.f16349p.invalidateSelf();
    }

    /* JADX INFO: renamed from: H */
    private void m18093H(float f10) {
        this.f16349p.m8746J().m8903n().m8831a(this.f16350q.m18135j(), f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m18094O(boolean z10) {
        if (z10 != this.f16358y) {
            this.f16358y = z10;
            m18092G();
        }
    }

    /* JADX INFO: renamed from: P */
    private void m18095P() {
        if (this.f16350q.m18131f().isEmpty()) {
            m18094O(true);
            return;
        }
        C2620d c2620d = new C2620d(this.f16350q.m18131f());
        this.f16352s = c2620d;
        c2620d.m10158m();
        this.f16352s.m10147a(new AbstractC2617a.b() { // from class: b1.a
            @Override // p253V0.AbstractC2617a.b
            /* JADX INFO: renamed from: a */
            public final void mo9473a() {
                AbstractC3971b abstractC3971b = this.f16330a;
                abstractC3971b.m18094O(abstractC3971b.f16352s.m10179r() == 1.0f);
            }
        });
        m18094O(((Float) this.f16352s.mo10153h()).floatValue() == 1.0f);
        m18118j(this.f16352s);
    }

    /* JADX INFO: renamed from: k */
    private void m18097k(Canvas canvas, Matrix matrix, AbstractC2617a abstractC2617a, AbstractC2617a abstractC2617a2) {
        this.f16334a.set((Path) abstractC2617a.mo10153h());
        this.f16334a.transform(matrix);
        this.f16337d.setAlpha((int) (((Integer) abstractC2617a2.mo10153h()).intValue() * 2.55f));
        canvas.drawPath(this.f16334a, this.f16337d);
    }

    /* JADX INFO: renamed from: l */
    private void m18098l(Canvas canvas, Matrix matrix, AbstractC2617a abstractC2617a, AbstractC2617a abstractC2617a2) {
        AbstractC6418p.m27384n(canvas, this.f16342i, this.f16338e);
        this.f16334a.set((Path) abstractC2617a.mo10153h());
        this.f16334a.transform(matrix);
        this.f16337d.setAlpha((int) (((Integer) abstractC2617a2.mo10153h()).intValue() * 2.55f));
        canvas.drawPath(this.f16334a, this.f16337d);
        canvas.restore();
    }

    /* JADX INFO: renamed from: m */
    private void m18099m(Canvas canvas, Matrix matrix, AbstractC2617a abstractC2617a, AbstractC2617a abstractC2617a2) {
        AbstractC6418p.m27384n(canvas, this.f16342i, this.f16337d);
        canvas.drawRect(this.f16342i, this.f16337d);
        this.f16334a.set((Path) abstractC2617a.mo10153h());
        this.f16334a.transform(matrix);
        this.f16337d.setAlpha((int) (((Integer) abstractC2617a2.mo10153h()).intValue() * 2.55f));
        canvas.drawPath(this.f16334a, this.f16339f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: n */
    private void m18100n(Canvas canvas, Matrix matrix, AbstractC2617a abstractC2617a, AbstractC2617a abstractC2617a2) {
        AbstractC6418p.m27384n(canvas, this.f16342i, this.f16338e);
        canvas.drawRect(this.f16342i, this.f16337d);
        this.f16339f.setAlpha((int) (((Integer) abstractC2617a2.mo10153h()).intValue() * 2.55f));
        this.f16334a.set((Path) abstractC2617a.mo10153h());
        this.f16334a.transform(matrix);
        canvas.drawPath(this.f16334a, this.f16339f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: o */
    private void m18101o(Canvas canvas, Matrix matrix, AbstractC2617a abstractC2617a, AbstractC2617a abstractC2617a2) {
        AbstractC6418p.m27384n(canvas, this.f16342i, this.f16339f);
        canvas.drawRect(this.f16342i, this.f16337d);
        this.f16339f.setAlpha((int) (((Integer) abstractC2617a2.mo10153h()).intValue() * 2.55f));
        this.f16334a.set((Path) abstractC2617a.mo10153h());
        this.f16334a.transform(matrix);
        canvas.drawPath(this.f16334a, this.f16339f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: p */
    private void m18102p(Canvas canvas, Matrix matrix) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Layer#saveLayer");
        }
        AbstractC6418p.m27385o(canvas, this.f16342i, this.f16338e, 19);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("Layer#saveLayer");
        }
        for (int i10 = 0; i10 < this.f16351r.m10186b().size(); i10++) {
            C3187i c3187i = (C3187i) this.f16351r.m10186b().get(i10);
            AbstractC2617a abstractC2617a = (AbstractC2617a) this.f16351r.m10185a().get(i10);
            AbstractC2617a abstractC2617a2 = (AbstractC2617a) this.f16351r.m10187c().get(i10);
            int i11 = a.f16361b[c3187i.m12385a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f16337d.setColor(-16777216);
                        this.f16337d.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
                        canvas.drawRect(this.f16342i, this.f16337d);
                    }
                    if (c3187i.m12388d()) {
                        m18101o(canvas, matrix, abstractC2617a, abstractC2617a2);
                    } else {
                        m18103q(canvas, matrix, abstractC2617a);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (c3187i.m12388d()) {
                            m18099m(canvas, matrix, abstractC2617a, abstractC2617a2);
                        } else {
                            m18097k(canvas, matrix, abstractC2617a, abstractC2617a2);
                        }
                    }
                } else if (c3187i.m12388d()) {
                    m18100n(canvas, matrix, abstractC2617a, abstractC2617a2);
                } else {
                    m18098l(canvas, matrix, abstractC2617a, abstractC2617a2);
                }
            } else if (m18104r()) {
                this.f16337d.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
                canvas.drawRect(this.f16342i, this.f16337d);
            }
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Layer#restoreLayer");
        }
        canvas.restore();
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("Layer#restoreLayer");
        }
    }

    /* JADX INFO: renamed from: q */
    private void m18103q(Canvas canvas, Matrix matrix, AbstractC2617a abstractC2617a) {
        this.f16334a.set((Path) abstractC2617a.mo10153h());
        this.f16334a.transform(matrix);
        canvas.drawPath(this.f16334a, this.f16339f);
    }

    /* JADX INFO: renamed from: r */
    private boolean m18104r() {
        if (this.f16351r.m10185a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f16351r.m10186b().size(); i10++) {
            if (((C3187i) this.f16351r.m10186b().get(i10)).m12385a() != C3187i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m18105s() {
        if (this.f16355v != null) {
            return;
        }
        if (this.f16354u == null) {
            this.f16355v = Collections.EMPTY_LIST;
            return;
        }
        this.f16355v = new ArrayList();
        for (AbstractC3971b abstractC3971b = this.f16354u; abstractC3971b != null; abstractC3971b = abstractC3971b.f16354u) {
            this.f16355v.add(abstractC3971b);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m18106u(Canvas canvas) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Layer#clearLayer");
        }
        RectF rectF = this.f16342i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f16341h);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("Layer#clearLayer");
        }
    }

    /* JADX INFO: renamed from: w */
    static AbstractC3971b m18107w(C3972c c3972c, C3974e c3974e, C2250L c2250l, C2277k c2277k) {
        switch (a.f16360a[c3974e.m18132g().ordinal()]) {
            case 1:
                return new C3976g(c2250l, c3974e, c3972c, c2277k);
            case 2:
                return new C3972c(c2250l, c3974e, c2277k.m8904o(c3974e.m18139n()), c2277k);
            case 3:
                return new C3977h(c2250l, c3974e);
            case 4:
                return new C3973d(c2250l, c3974e);
            case 5:
                return new C3975f(c2250l, c3974e);
            case 6:
                return new C3978i(c2250l, c3974e);
            default:
                AbstractC6407e.m27306c("Unknown layer type " + c3974e.m18132g());
                return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public C5989j m18108A() {
        return this.f16350q.m18129d();
    }

    /* JADX INFO: renamed from: B */
    C3974e m18109B() {
        return this.f16350q;
    }

    /* JADX INFO: renamed from: C */
    boolean m18110C() {
        C2624h c2624h = this.f16351r;
        return (c2624h == null || c2624h.m10185a().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    boolean m18111D() {
        return this.f16353t != null;
    }

    /* JADX INFO: renamed from: I */
    public void m18112I(AbstractC2617a abstractC2617a) {
        this.f16356w.remove(abstractC2617a);
    }

    /* JADX INFO: renamed from: K */
    void m18114K(AbstractC3971b abstractC3971b) {
        this.f16353t = abstractC3971b;
    }

    /* JADX INFO: renamed from: L */
    void mo18115L(boolean z10) {
        if (z10 && this.f16331A == null) {
            this.f16331A = new C2355a();
        }
        this.f16359z = z10;
    }

    /* JADX INFO: renamed from: M */
    void m18116M(AbstractC3971b abstractC3971b) {
        this.f16354u = abstractC3971b;
    }

    /* JADX INFO: renamed from: N */
    void mo18117N(float f10) {
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("BaseLayer#setProgress");
            AbstractC2271e.m8848b("BaseLayer#setProgress.transform");
        }
        this.f16357x.m10215m(f10);
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("BaseLayer#setProgress.transform");
        }
        if (this.f16351r != null) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8848b("BaseLayer#setProgress.mask");
            }
            for (int i10 = 0; i10 < this.f16351r.m10185a().size(); i10++) {
                ((AbstractC2617a) this.f16351r.m10185a().get(i10)).mo10159n(f10);
            }
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("BaseLayer#setProgress.mask");
            }
        }
        if (this.f16352s != null) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8848b("BaseLayer#setProgress.inout");
            }
            this.f16352s.mo10159n(f10);
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("BaseLayer#setProgress.inout");
            }
        }
        if (this.f16353t != null) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8848b("BaseLayer#setProgress.matte");
            }
            this.f16353t.mo18117N(f10);
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("BaseLayer#setProgress.matte");
            }
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("BaseLayer#setProgress.animations." + this.f16356w.size());
        }
        for (int i11 = 0; i11 < this.f16356w.size(); i11++) {
            ((AbstractC2617a) this.f16356w.get(i11)).mo10159n(f10);
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("BaseLayer#setProgress.animations." + this.f16356w.size());
            AbstractC2271e.m8849c("BaseLayer#setProgress");
        }
    }

    @Override // p253V0.AbstractC2617a.b
    /* JADX INFO: renamed from: a */
    public void mo9473a() {
        m18092G();
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: d */
    public void mo9475d(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        Paint paint;
        Integer num;
        AbstractC2271e.m8848b(this.f16347n);
        if (!this.f16358y || this.f16350q.m18150y()) {
            AbstractC2271e.m8849c(this.f16347n);
            return;
        }
        m18105s();
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Layer#parentMatrix");
        }
        this.f16335b.reset();
        this.f16335b.set(matrix);
        for (int size = this.f16355v.size() - 1; size >= 0; size--) {
            this.f16335b.preConcat(((AbstractC3971b) this.f16355v.get(size)).f16357x.m10211i());
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("Layer#parentMatrix");
        }
        AbstractC2617a abstractC2617aM10213k = this.f16357x.m10213k();
        int iIntValue = (int) ((((i10 / 255.0f) * ((abstractC2617aM10213k == null || (num = (Integer) abstractC2617aM10213k.mo10153h()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
        if (!m18111D() && !m18110C() && m18120x() == EnumC3186h.NORMAL) {
            this.f16335b.preConcat(this.f16357x.m10211i());
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8848b("Layer#drawLayer");
            }
            mo18119v(canvas, this.f16335b, iIntValue, c6404b);
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("Layer#drawLayer");
            }
            m18093H(AbstractC2271e.m8849c(this.f16347n));
            return;
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8848b("Layer#computeBounds");
        }
        mo9477f(this.f16342i, this.f16335b, false);
        m18091F(this.f16342i, matrix);
        this.f16335b.preConcat(this.f16357x.m10211i());
        m18090E(this.f16342i, this.f16335b);
        this.f16343j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f16336c);
        if (!this.f16336c.isIdentity()) {
            Matrix matrix2 = this.f16336c;
            matrix2.invert(matrix2);
            this.f16336c.mapRect(this.f16343j);
        }
        if (!this.f16342i.intersect(this.f16343j)) {
            this.f16342i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (AbstractC2271e.m8854h()) {
            AbstractC2271e.m8849c("Layer#computeBounds");
        }
        if (this.f16342i.width() >= 1.0f && this.f16342i.height() >= 1.0f) {
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8848b("Layer#saveLayer");
            }
            this.f16337d.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
            AbstractC0227f.m895b(this.f16337d, m18120x().m12384b());
            AbstractC6418p.m27384n(canvas, this.f16342i, this.f16337d);
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("Layer#saveLayer");
            }
            if (m18120x() != EnumC3186h.MULTIPLY) {
                m18106u(canvas);
            }
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8848b("Layer#drawLayer");
            }
            mo18119v(canvas, this.f16335b, iIntValue, c6404b);
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("Layer#drawLayer");
            }
            if (m18110C()) {
                m18102p(canvas, this.f16335b);
            }
            if (m18111D()) {
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8848b("Layer#drawMatte");
                    AbstractC2271e.m8848b("Layer#saveLayer");
                }
                AbstractC6418p.m27385o(canvas, this.f16342i, this.f16340g, 19);
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8849c("Layer#saveLayer");
                }
                m18106u(canvas);
                this.f16353t.mo9475d(canvas, matrix, i10, null);
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8848b("Layer#restoreLayer");
                }
                canvas.restore();
                if (AbstractC2271e.m8854h()) {
                    AbstractC2271e.m8849c("Layer#restoreLayer");
                    AbstractC2271e.m8849c("Layer#drawMatte");
                }
            }
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8848b("Layer#restoreLayer");
            }
            canvas.restore();
            if (AbstractC2271e.m8854h()) {
                AbstractC2271e.m8849c("Layer#restoreLayer");
            }
        }
        if (this.f16359z && (paint = this.f16331A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f16331A.setColor(-251901);
            this.f16331A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f16342i, this.f16331A);
            this.f16331A.setStyle(Paint.Style.FILL);
            this.f16331A.setColor(1357638635);
            canvas.drawRect(this.f16342i, this.f16331A);
        }
        m18093H(AbstractC2271e.m8849c(this.f16347n));
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        this.f16357x.m10209f(obj, c6645c);
    }

    @Override // p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        this.f16342i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m18105s();
        this.f16348o.set(matrix);
        if (z10) {
            List list = this.f16355v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f16348o.preConcat(((AbstractC3971b) this.f16355v.get(size)).f16357x.m10211i());
                }
            } else {
                AbstractC3971b abstractC3971b = this.f16354u;
                if (abstractC3971b != null) {
                    this.f16348o.preConcat(abstractC3971b.f16357x.m10211i());
                }
            }
        }
        this.f16348o.preConcat(this.f16357x.m10211i());
    }

    @Override // p241U0.InterfaceC2448c
    public String getName() {
        return this.f16350q.m18135j();
    }

    @Override // p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: i */
    public void mo9478i(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        AbstractC3971b abstractC3971b = this.f16353t;
        if (abstractC3971b != null) {
            C2904e c2904eM11363a = c2904e2.m11363a(abstractC3971b.getName());
            if (c2904e.m11364c(this.f16353t.getName(), i10)) {
                list.add(c2904eM11363a.m11369i(this.f16353t));
            }
            if (c2904e.m11367g(this.f16353t.getName(), i10) && c2904e.m11368h(getName(), i10)) {
                this.f16353t.mo18113J(c2904e, c2904e.m11366e(this.f16353t.getName(), i10) + i10, list, c2904eM11363a);
            }
        }
        if (c2904e.m11367g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                c2904e2 = c2904e2.m11363a(getName());
                if (c2904e.m11364c(getName(), i10)) {
                    list.add(c2904e2.m11369i(this));
                }
            }
            if (c2904e.m11368h(getName(), i10)) {
                mo18113J(c2904e, i10 + c2904e.m11366e(getName(), i10), list, c2904e2);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m18118j(AbstractC2617a abstractC2617a) {
        if (abstractC2617a == null) {
            return;
        }
        this.f16356w.add(abstractC2617a);
    }

    /* JADX INFO: renamed from: v */
    abstract void mo18119v(Canvas canvas, Matrix matrix, int i10, C6404b c6404b);

    /* JADX INFO: renamed from: x */
    public EnumC3186h m18120x() {
        return this.f16350q.m18126a();
    }

    /* JADX INFO: renamed from: y */
    public C3179a mo18121y() {
        return this.f16350q.m18127b();
    }

    /* JADX INFO: renamed from: z */
    public BlurMaskFilter m18122z(float f10) {
        if (this.f16332B == f10) {
            return this.f16333C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f16333C = blurMaskFilter;
        this.f16332B = f10;
        return blurMaskFilter;
    }

    @Override // p241U0.InterfaceC2448c
    /* JADX INFO: renamed from: c */
    public void mo9474c(List list, List list2) {
    }

    /* JADX INFO: renamed from: J */
    void mo18113J(C2904e c2904e, int i10, List list, C2904e c2904e2) {
    }
}
