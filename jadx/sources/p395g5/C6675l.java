package p395g5;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p173O4.AbstractC1794j;

/* JADX INFO: renamed from: g5.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6675l {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC6667d f26068m = new C6673j(0.5f);

    /* JADX INFO: renamed from: a */
    AbstractC6668e f26069a;

    /* JADX INFO: renamed from: b */
    AbstractC6668e f26070b;

    /* JADX INFO: renamed from: c */
    AbstractC6668e f26071c;

    /* JADX INFO: renamed from: d */
    AbstractC6668e f26072d;

    /* JADX INFO: renamed from: e */
    InterfaceC6667d f26073e;

    /* JADX INFO: renamed from: f */
    InterfaceC6667d f26074f;

    /* JADX INFO: renamed from: g */
    InterfaceC6667d f26075g;

    /* JADX INFO: renamed from: h */
    InterfaceC6667d f26076h;

    /* JADX INFO: renamed from: i */
    C6670g f26077i;

    /* JADX INFO: renamed from: j */
    C6670g f26078j;

    /* JADX INFO: renamed from: k */
    C6670g f26079k;

    /* JADX INFO: renamed from: l */
    C6670g f26080l;

    /* JADX INFO: renamed from: g5.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC6667d mo29265a(InterfaceC6667d interfaceC6667d);
    }

    /* JADX INFO: renamed from: a */
    public static b m29278a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public static b m29279b(Context context, int i10, int i11) {
        return m29280c(context, i10, i11, 0);
    }

    /* JADX INFO: renamed from: c */
    private static b m29280c(Context context, int i10, int i11, int i12) {
        return m29281d(context, i10, i11, new C6664a(i12));
    }

    /* JADX INFO: renamed from: d */
    private static b m29281d(Context context, int i10, int i11, InterfaceC6667d interfaceC6667d) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i10);
        if (i11 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i11, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC1794j.f6404t3);
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6411u3, 0);
            int i13 = typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6432x3, i12);
            int i14 = typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6439y3, i12);
            int i15 = typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6425w3, i12);
            int i16 = typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6418v3, i12);
            InterfaceC6667d interfaceC6667dM29285m = m29285m(typedArrayObtainStyledAttributes, AbstractC1794j.f6446z3, interfaceC6667d);
            InterfaceC6667d interfaceC6667dM29285m2 = m29285m(typedArrayObtainStyledAttributes, AbstractC1794j.f6123C3, interfaceC6667dM29285m);
            InterfaceC6667d interfaceC6667dM29285m3 = m29285m(typedArrayObtainStyledAttributes, AbstractC1794j.f6130D3, interfaceC6667dM29285m);
            InterfaceC6667d interfaceC6667dM29285m4 = m29285m(typedArrayObtainStyledAttributes, AbstractC1794j.f6116B3, interfaceC6667dM29285m);
            return new b().m29317A(i13, interfaceC6667dM29285m2).m29321E(i14, interfaceC6667dM29285m3).m29334w(i15, interfaceC6667dM29285m4).m29330s(i16, m29285m(typedArrayObtainStyledAttributes, AbstractC1794j.f6109A3, interfaceC6667dM29285m));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: e */
    public static b m29282e(Context context, AttributeSet attributeSet, int i10, int i11) {
        return m29283f(context, attributeSet, i10, i11, 0);
    }

    /* JADX INFO: renamed from: f */
    public static b m29283f(Context context, AttributeSet attributeSet, int i10, int i11, int i12) {
        return m29284g(context, attributeSet, i10, i11, new C6664a(i12));
    }

    /* JADX INFO: renamed from: g */
    public static b m29284g(Context context, AttributeSet attributeSet, int i10, int i11, InterfaceC6667d interfaceC6667d) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6168J2, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6174K2, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6180L2, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m29281d(context, resourceId, resourceId2, interfaceC6667d);
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC6667d m29285m(TypedArray typedArray, int i10, InterfaceC6667d interfaceC6667d) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new C6664a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new C6673j(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC6667d;
    }

    /* JADX INFO: renamed from: h */
    public C6670g m29286h() {
        return this.f26079k;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6668e m29287i() {
        return this.f26072d;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC6667d m29288j() {
        return this.f26076h;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC6668e m29289k() {
        return this.f26071c;
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC6667d m29290l() {
        return this.f26075g;
    }

    /* JADX INFO: renamed from: n */
    public C6670g m29291n() {
        return this.f26080l;
    }

    /* JADX INFO: renamed from: o */
    public C6670g m29292o() {
        return this.f26078j;
    }

    /* JADX INFO: renamed from: p */
    public C6670g m29293p() {
        return this.f26077i;
    }

    /* JADX INFO: renamed from: q */
    public AbstractC6668e m29294q() {
        return this.f26069a;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC6667d m29295r() {
        return this.f26073e;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC6668e m29296s() {
        return this.f26070b;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC6667d m29297t() {
        return this.f26074f;
    }

    public String toString() {
        return "[" + m29295r() + ", " + m29297t() + ", " + m29290l() + ", " + m29288j() + "]";
    }

    /* JADX INFO: renamed from: u */
    public boolean m29298u() {
        return (this.f26070b instanceof C6674k) && (this.f26069a instanceof C6674k) && (this.f26071c instanceof C6674k) && (this.f26072d instanceof C6674k);
    }

    /* JADX INFO: renamed from: v */
    public boolean m29299v(RectF rectF) {
        boolean z10 = this.f26080l.getClass().equals(C6670g.class) && this.f26078j.getClass().equals(C6670g.class) && this.f26077i.getClass().equals(C6670g.class) && this.f26079k.getClass().equals(C6670g.class);
        float fMo29192a = this.f26073e.mo29192a(rectF);
        return z10 && ((this.f26074f.mo29192a(rectF) > fMo29192a ? 1 : (this.f26074f.mo29192a(rectF) == fMo29192a ? 0 : -1)) == 0 && (this.f26076h.mo29192a(rectF) > fMo29192a ? 1 : (this.f26076h.mo29192a(rectF) == fMo29192a ? 0 : -1)) == 0 && (this.f26075g.mo29192a(rectF) > fMo29192a ? 1 : (this.f26075g.mo29192a(rectF) == fMo29192a ? 0 : -1)) == 0) && m29298u();
    }

    /* JADX INFO: renamed from: w */
    public b m29300w() {
        return new b(this);
    }

    /* JADX INFO: renamed from: x */
    public C6675l m29301x(float f10) {
        return m29300w().m29326o(f10).m29325m();
    }

    /* JADX INFO: renamed from: y */
    public C6675l m29302y(InterfaceC6667d interfaceC6667d) {
        return m29300w().m29327p(interfaceC6667d).m29325m();
    }

    /* JADX INFO: renamed from: z */
    public C6675l m29303z(c cVar) {
        return m29300w().m29320D(cVar.mo29265a(m29295r())).m29324H(cVar.mo29265a(m29297t())).m29333v(cVar.mo29265a(m29288j())).m29337z(cVar.mo29265a(m29290l())).m29325m();
    }

    private C6675l(b bVar) {
        this.f26069a = bVar.f26081a;
        this.f26070b = bVar.f26082b;
        this.f26071c = bVar.f26083c;
        this.f26072d = bVar.f26084d;
        this.f26073e = bVar.f26085e;
        this.f26074f = bVar.f26086f;
        this.f26075g = bVar.f26087g;
        this.f26076h = bVar.f26088h;
        this.f26077i = bVar.f26089i;
        this.f26078j = bVar.f26090j;
        this.f26079k = bVar.f26091k;
        this.f26080l = bVar.f26092l;
    }

    /* JADX INFO: renamed from: g5.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private AbstractC6668e f26081a;

        /* JADX INFO: renamed from: b */
        private AbstractC6668e f26082b;

        /* JADX INFO: renamed from: c */
        private AbstractC6668e f26083c;

        /* JADX INFO: renamed from: d */
        private AbstractC6668e f26084d;

        /* JADX INFO: renamed from: e */
        private InterfaceC6667d f26085e;

        /* JADX INFO: renamed from: f */
        private InterfaceC6667d f26086f;

        /* JADX INFO: renamed from: g */
        private InterfaceC6667d f26087g;

        /* JADX INFO: renamed from: h */
        private InterfaceC6667d f26088h;

        /* JADX INFO: renamed from: i */
        private C6670g f26089i;

        /* JADX INFO: renamed from: j */
        private C6670g f26090j;

        /* JADX INFO: renamed from: k */
        private C6670g f26091k;

        /* JADX INFO: renamed from: l */
        private C6670g f26092l;

        public b() {
            this.f26081a = AbstractC6672i.m29271b();
            this.f26082b = AbstractC6672i.m29271b();
            this.f26083c = AbstractC6672i.m29271b();
            this.f26084d = AbstractC6672i.m29271b();
            this.f26085e = new C6664a(0.0f);
            this.f26086f = new C6664a(0.0f);
            this.f26087g = new C6664a(0.0f);
            this.f26088h = new C6664a(0.0f);
            this.f26089i = AbstractC6672i.m29272c();
            this.f26090j = AbstractC6672i.m29272c();
            this.f26091k = AbstractC6672i.m29272c();
            this.f26092l = AbstractC6672i.m29272c();
        }

        /* JADX INFO: renamed from: n */
        private static float m29316n(AbstractC6668e abstractC6668e) {
            if (abstractC6668e instanceof C6674k) {
                return ((C6674k) abstractC6668e).f26067a;
            }
            if (abstractC6668e instanceof C6669f) {
                return ((C6669f) abstractC6668e).f26004a;
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: A */
        public b m29317A(int i10, InterfaceC6667d interfaceC6667d) {
            return m29318B(AbstractC6672i.m29270a(i10)).m29320D(interfaceC6667d);
        }

        /* JADX INFO: renamed from: B */
        public b m29318B(AbstractC6668e abstractC6668e) {
            this.f26081a = abstractC6668e;
            float fM29316n = m29316n(abstractC6668e);
            if (fM29316n != -1.0f) {
                m29319C(fM29316n);
            }
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m29319C(float f10) {
            this.f26085e = new C6664a(f10);
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m29320D(InterfaceC6667d interfaceC6667d) {
            this.f26085e = interfaceC6667d;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m29321E(int i10, InterfaceC6667d interfaceC6667d) {
            return m29322F(AbstractC6672i.m29270a(i10)).m29324H(interfaceC6667d);
        }

        /* JADX INFO: renamed from: F */
        public b m29322F(AbstractC6668e abstractC6668e) {
            this.f26082b = abstractC6668e;
            float fM29316n = m29316n(abstractC6668e);
            if (fM29316n != -1.0f) {
                m29323G(fM29316n);
            }
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m29323G(float f10) {
            this.f26086f = new C6664a(f10);
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m29324H(InterfaceC6667d interfaceC6667d) {
            this.f26086f = interfaceC6667d;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public C6675l m29325m() {
            return new C6675l(this);
        }

        /* JADX INFO: renamed from: o */
        public b m29326o(float f10) {
            return m29319C(f10).m29323G(f10).m29336y(f10).m29332u(f10);
        }

        /* JADX INFO: renamed from: p */
        public b m29327p(InterfaceC6667d interfaceC6667d) {
            return m29320D(interfaceC6667d).m29324H(interfaceC6667d).m29337z(interfaceC6667d).m29333v(interfaceC6667d);
        }

        /* JADX INFO: renamed from: q */
        public b m29328q(int i10, float f10) {
            return m29329r(AbstractC6672i.m29270a(i10)).m29326o(f10);
        }

        /* JADX INFO: renamed from: r */
        public b m29329r(AbstractC6668e abstractC6668e) {
            return m29318B(abstractC6668e).m29322F(abstractC6668e).m29335x(abstractC6668e).m29331t(abstractC6668e);
        }

        /* JADX INFO: renamed from: s */
        public b m29330s(int i10, InterfaceC6667d interfaceC6667d) {
            return m29331t(AbstractC6672i.m29270a(i10)).m29333v(interfaceC6667d);
        }

        /* JADX INFO: renamed from: t */
        public b m29331t(AbstractC6668e abstractC6668e) {
            this.f26084d = abstractC6668e;
            float fM29316n = m29316n(abstractC6668e);
            if (fM29316n != -1.0f) {
                m29332u(fM29316n);
            }
            return this;
        }

        /* JADX INFO: renamed from: u */
        public b m29332u(float f10) {
            this.f26088h = new C6664a(f10);
            return this;
        }

        /* JADX INFO: renamed from: v */
        public b m29333v(InterfaceC6667d interfaceC6667d) {
            this.f26088h = interfaceC6667d;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m29334w(int i10, InterfaceC6667d interfaceC6667d) {
            return m29335x(AbstractC6672i.m29270a(i10)).m29337z(interfaceC6667d);
        }

        /* JADX INFO: renamed from: x */
        public b m29335x(AbstractC6668e abstractC6668e) {
            this.f26083c = abstractC6668e;
            float fM29316n = m29316n(abstractC6668e);
            if (fM29316n != -1.0f) {
                m29336y(fM29316n);
            }
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m29336y(float f10) {
            this.f26087g = new C6664a(f10);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m29337z(InterfaceC6667d interfaceC6667d) {
            this.f26087g = interfaceC6667d;
            return this;
        }

        public b(C6675l c6675l) {
            this.f26081a = AbstractC6672i.m29271b();
            this.f26082b = AbstractC6672i.m29271b();
            this.f26083c = AbstractC6672i.m29271b();
            this.f26084d = AbstractC6672i.m29271b();
            this.f26085e = new C6664a(0.0f);
            this.f26086f = new C6664a(0.0f);
            this.f26087g = new C6664a(0.0f);
            this.f26088h = new C6664a(0.0f);
            this.f26089i = AbstractC6672i.m29272c();
            this.f26090j = AbstractC6672i.m29272c();
            this.f26091k = AbstractC6672i.m29272c();
            this.f26092l = AbstractC6672i.m29272c();
            this.f26081a = c6675l.f26069a;
            this.f26082b = c6675l.f26070b;
            this.f26083c = c6675l.f26071c;
            this.f26084d = c6675l.f26072d;
            this.f26085e = c6675l.f26073e;
            this.f26086f = c6675l.f26074f;
            this.f26087g = c6675l.f26075g;
            this.f26088h = c6675l.f26076h;
            this.f26089i = c6675l.f26077i;
            this.f26090j = c6675l.f26078j;
            this.f26091k = c6675l.f26079k;
            this.f26092l = c6675l.f26080l;
        }
    }

    public C6675l() {
        this.f26069a = AbstractC6672i.m29271b();
        this.f26070b = AbstractC6672i.m29271b();
        this.f26071c = AbstractC6672i.m29271b();
        this.f26072d = AbstractC6672i.m29271b();
        this.f26073e = new C6664a(0.0f);
        this.f26074f = new C6664a(0.0f);
        this.f26075g = new C6664a(0.0f);
        this.f26076h = new C6664a(0.0f);
        this.f26077i = AbstractC6672i.m29272c();
        this.f26078j = AbstractC6672i.m29272c();
        this.f26079k = AbstractC6672i.m29272c();
        this.f26080l = AbstractC6672i.m29272c();
    }
}
