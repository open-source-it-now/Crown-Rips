package p355d5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.Xml;
import p012B.AbstractC0100k;
import p173O4.AbstractC1794j;
import p376f.AbstractC6399j;
import p614y.AbstractC9375c;

/* JADX INFO: renamed from: d5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6012d {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f22859a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f22860b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f22861c;

    /* JADX INFO: renamed from: d */
    public final String f22862d;

    /* JADX INFO: renamed from: e */
    public String f22863e;

    /* JADX INFO: renamed from: f */
    public final int f22864f;

    /* JADX INFO: renamed from: g */
    public final int f22865g;

    /* JADX INFO: renamed from: h */
    public final boolean f22866h;

    /* JADX INFO: renamed from: i */
    public final float f22867i;

    /* JADX INFO: renamed from: j */
    public final float f22868j;

    /* JADX INFO: renamed from: k */
    public final float f22869k;

    /* JADX INFO: renamed from: l */
    public final boolean f22870l;

    /* JADX INFO: renamed from: m */
    public final float f22871m;

    /* JADX INFO: renamed from: n */
    private ColorStateList f22872n;

    /* JADX INFO: renamed from: o */
    private float f22873o;

    /* JADX INFO: renamed from: p */
    private final int f22874p;

    /* JADX INFO: renamed from: q */
    private boolean f22875q = false;

    /* JADX INFO: renamed from: r */
    private boolean f22876r = false;

    /* JADX INFO: renamed from: s */
    private Typeface f22877s;

    /* JADX INFO: renamed from: d5.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC0100k.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC6014f f22878a;

        a(AbstractC6014f abstractC6014f) {
            this.f22878a = abstractC6014f;
        }

        @Override // p012B.AbstractC0100k.e
        /* JADX INFO: renamed from: f */
        public void mo455f(int i10) {
            C6012d.this.f22875q = true;
            this.f22878a.mo22836a(i10);
        }

        @Override // p012B.AbstractC0100k.e
        /* JADX INFO: renamed from: g */
        public void mo456g(Typeface typeface) {
            C6012d c6012d = C6012d.this;
            c6012d.f22877s = Typeface.create(typeface, c6012d.f22864f);
            C6012d.this.f22875q = true;
            this.f22878a.mo22837b(C6012d.this.f22877s, false);
        }
    }

    /* JADX INFO: renamed from: d5.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC6014f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f22880a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ TextPaint f22881b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC6014f f22882c;

        b(Context context, TextPaint textPaint, AbstractC6014f abstractC6014f) {
            this.f22880a = context;
            this.f22881b = textPaint;
            this.f22882c = abstractC6014f;
        }

        @Override // p355d5.AbstractC6014f
        /* JADX INFO: renamed from: a */
        public void mo22836a(int i10) {
            this.f22882c.mo22836a(i10);
        }

        @Override // p355d5.AbstractC6014f
        /* JADX INFO: renamed from: b */
        public void mo22837b(Typeface typeface, boolean z10) {
            C6012d.this.m25576r(this.f22880a, this.f22881b, typeface);
            this.f22882c.mo22837b(typeface, z10);
        }
    }

    public C6012d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, AbstractC6399j.f24427B2);
        m25573o(typedArrayObtainStyledAttributes.getDimension(AbstractC6399j.f24432C2, 0.0f));
        m25572n(AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC6399j.f24447F2));
        this.f22859a = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC6399j.f24452G2);
        this.f22860b = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC6399j.f24457H2);
        this.f22864f = typedArrayObtainStyledAttributes.getInt(AbstractC6399j.f24442E2, 0);
        this.f22865g = typedArrayObtainStyledAttributes.getInt(AbstractC6399j.f24437D2, 1);
        int iM25555e = AbstractC6011c.m25555e(typedArrayObtainStyledAttributes, AbstractC6399j.f24485O2, AbstractC6399j.f24477M2);
        this.f22874p = typedArrayObtainStyledAttributes.getResourceId(iM25555e, 0);
        this.f22862d = typedArrayObtainStyledAttributes.getString(iM25555e);
        this.f22866h = typedArrayObtainStyledAttributes.getBoolean(AbstractC6399j.f24493Q2, false);
        this.f22861c = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC6399j.f24461I2);
        this.f22867i = typedArrayObtainStyledAttributes.getFloat(AbstractC6399j.f24465J2, 0.0f);
        this.f22868j = typedArrayObtainStyledAttributes.getFloat(AbstractC6399j.f24469K2, 0.0f);
        this.f22869k = typedArrayObtainStyledAttributes.getFloat(AbstractC6399j.f24473L2, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, AbstractC1794j.f6210Q2);
        this.f22870l = typedArrayObtainStyledAttributes2.hasValue(AbstractC1794j.f6216R2);
        this.f22871m = typedArrayObtainStyledAttributes2.getFloat(AbstractC1794j.f6216R2, 0.0f);
        this.f22863e = typedArrayObtainStyledAttributes2.getString(AbstractC6011c.m25555e(typedArrayObtainStyledAttributes2, AbstractC1794j.f6234U2, AbstractC1794j.f6222S2));
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: d */
    private void m25562d() {
        String str;
        if (this.f22877s == null && (str = this.f22862d) != null) {
            this.f22877s = Typeface.create(str, this.f22864f);
        }
        if (this.f22877s == null) {
            int i10 = this.f22865g;
            if (i10 == 1) {
                this.f22877s = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f22877s = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f22877s = Typeface.DEFAULT;
            } else {
                this.f22877s = Typeface.MONOSPACE;
            }
            this.f22877s = Typeface.create(this.f22877s, this.f22864f);
        }
    }

    /* JADX INFO: renamed from: i */
    private Typeface m25563i(Context context) {
        Typeface typefaceCreate;
        if (this.f22876r) {
            return null;
        }
        this.f22876r = true;
        String strM25565m = m25565m(context, this.f22874p);
        if (strM25565m == null || (typefaceCreate = Typeface.create(strM25565m, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(typefaceCreate, this.f22864f);
    }

    /* JADX INFO: renamed from: l */
    private boolean m25564l(Context context) {
        if (AbstractC6013e.m25577a()) {
            m25567f(context);
            return true;
        }
        if (this.f22875q) {
            return true;
        }
        int i10 = this.f22874p;
        if (i10 == 0) {
            return false;
        }
        Typeface typefaceM433c = AbstractC0100k.m433c(context, i10);
        if (typefaceM433c != null) {
            this.f22877s = typefaceM433c;
            this.f22875q = true;
            return true;
        }
        Typeface typefaceM25563i = m25563i(context);
        if (typefaceM25563i == null) {
            return false;
        }
        this.f22877s = typefaceM25563i;
        this.f22875q = true;
        return true;
    }

    /* JADX INFO: renamed from: m */
    private static String m25565m(Context context, int i10) {
        Resources resources = context.getResources();
        if (i10 != 0 && resources.getResourceTypeName(i10).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i10);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), AbstractC9375c.f35172h);
                        String string = typedArrayObtainAttributes.getString(AbstractC9375c.f35180p);
                        typedArrayObtainAttributes.recycle();
                        return string;
                    }
                    xml.next();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Typeface m25566e() {
        m25562d();
        return this.f22877s;
    }

    /* JADX INFO: renamed from: f */
    public Typeface m25567f(Context context) {
        if (this.f22875q) {
            return this.f22877s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM438h = AbstractC0100k.m438h(context, this.f22874p);
                this.f22877s = typefaceM438h;
                if (typefaceM438h != null) {
                    this.f22877s = Typeface.create(typefaceM438h, this.f22864f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f22862d, e10);
            }
        }
        m25562d();
        this.f22875q = true;
        return this.f22877s;
    }

    /* JADX INFO: renamed from: g */
    public void m25568g(Context context, TextPaint textPaint, AbstractC6014f abstractC6014f) {
        m25576r(context, textPaint, m25566e());
        m25569h(context, new b(context, textPaint, abstractC6014f));
    }

    /* JADX INFO: renamed from: h */
    public void m25569h(Context context, AbstractC6014f abstractC6014f) {
        if (!m25564l(context)) {
            m25562d();
        }
        int i10 = this.f22874p;
        if (i10 == 0) {
            this.f22875q = true;
        }
        if (this.f22875q) {
            abstractC6014f.mo22837b(this.f22877s, true);
            return;
        }
        try {
            AbstractC0100k.m440j(context, i10, new a(abstractC6014f), null);
        } catch (Resources.NotFoundException unused) {
            this.f22875q = true;
            abstractC6014f.mo22836a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f22862d, e10);
            this.f22875q = true;
            abstractC6014f.mo22836a(-3);
        }
    }

    /* JADX INFO: renamed from: j */
    public ColorStateList m25570j() {
        return this.f22872n;
    }

    /* JADX INFO: renamed from: k */
    public float m25571k() {
        return this.f22873o;
    }

    /* JADX INFO: renamed from: n */
    public void m25572n(ColorStateList colorStateList) {
        this.f22872n = colorStateList;
    }

    /* JADX INFO: renamed from: o */
    public void m25573o(float f10) {
        this.f22873o = f10;
    }

    /* JADX INFO: renamed from: p */
    public void m25574p(Context context, TextPaint textPaint, AbstractC6014f abstractC6014f) {
        m25575q(context, textPaint, abstractC6014f);
        ColorStateList colorStateList = this.f22872n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f22869k;
        float f11 = this.f22867i;
        float f12 = this.f22868j;
        ColorStateList colorStateList2 = this.f22861c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: q */
    public void m25575q(Context context, TextPaint textPaint, AbstractC6014f abstractC6014f) {
        Typeface typeface;
        if (m25564l(context) && this.f22875q && (typeface = this.f22877s) != null) {
            m25576r(context, textPaint, typeface);
        } else {
            m25568g(context, textPaint, abstractC6014f);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m25576r(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM25579a = AbstractC6016h.m25579a(context, typeface);
        if (typefaceM25579a != null) {
            typeface = typefaceM25579a;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f22864f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f22873o);
        textPaint.setFontVariationSettings(this.f22863e);
        if (this.f22870l) {
            textPaint.setLetterSpacing(this.f22871m);
        }
    }
}
