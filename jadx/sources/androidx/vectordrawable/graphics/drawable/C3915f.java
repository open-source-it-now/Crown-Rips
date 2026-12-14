package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import androidx.collection.C3487a;
import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p012B.AbstractC0100k;
import p012B.AbstractC0103n;
import p012B.C0093d;
import p024C.AbstractC0228g;
import p036D.AbstractC0428a;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3915f extends AbstractC3914e {

    /* JADX INFO: renamed from: q */
    static final PorterDuff.Mode f15928q = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    private h f15929b;

    /* JADX INFO: renamed from: c */
    private PorterDuffColorFilter f15930c;

    /* JADX INFO: renamed from: d */
    private ColorFilter f15931d;

    /* JADX INFO: renamed from: e */
    private boolean f15932e;

    /* JADX INFO: renamed from: f */
    private boolean f15933f;

    /* JADX INFO: renamed from: i */
    private Drawable.ConstantState f15934i;

    /* JADX INFO: renamed from: n */
    private final float[] f15935n;

    /* JADX INFO: renamed from: o */
    private final Matrix f15936o;

    /* JADX INFO: renamed from: p */
    private final Rect f15937p;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends f {
        b() {
        }

        /* JADX INFO: renamed from: f */
        private void m17699f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f15964b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f15963a = AbstractC0228g.m901d(string2);
            }
            this.f15965c = AbstractC0103n.m465g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.C3915f.f
        /* JADX INFO: renamed from: c */
        public boolean mo17700c() {
            return true;
        }

        /* JADX INFO: renamed from: e */
        public void m17701e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (AbstractC0103n.m466h(xmlPullParser, "pathData")) {
                TypedArray typedArrayM467i = AbstractC0103n.m467i(resources, theme, attributeSet, AbstractC3910a.f15901d);
                m17699f(typedArrayM467i, xmlPullParser);
                typedArrayM467i.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class e {
        private e() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo17705a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo17706b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        int f15984a;

        /* JADX INFO: renamed from: b */
        g f15985b;

        /* JADX INFO: renamed from: c */
        ColorStateList f15986c;

        /* JADX INFO: renamed from: d */
        PorterDuff.Mode f15987d;

        /* JADX INFO: renamed from: e */
        boolean f15988e;

        /* JADX INFO: renamed from: f */
        Bitmap f15989f;

        /* JADX INFO: renamed from: g */
        ColorStateList f15990g;

        /* JADX INFO: renamed from: h */
        PorterDuff.Mode f15991h;

        /* JADX INFO: renamed from: i */
        int f15992i;

        /* JADX INFO: renamed from: j */
        boolean f15993j;

        /* JADX INFO: renamed from: k */
        boolean f15994k;

        /* JADX INFO: renamed from: l */
        Paint f15995l;

        public h(h hVar) {
            this.f15986c = null;
            this.f15987d = C3915f.f15928q;
            if (hVar != null) {
                this.f15984a = hVar.f15984a;
                g gVar = new g(hVar.f15985b);
                this.f15985b = gVar;
                if (hVar.f15985b.f15972e != null) {
                    gVar.f15972e = new Paint(hVar.f15985b.f15972e);
                }
                if (hVar.f15985b.f15971d != null) {
                    this.f15985b.f15971d = new Paint(hVar.f15985b.f15971d);
                }
                this.f15986c = hVar.f15986c;
                this.f15987d = hVar.f15987d;
                this.f15988e = hVar.f15988e;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m17719a(int i10, int i11) {
            return i10 == this.f15989f.getWidth() && i11 == this.f15989f.getHeight();
        }

        /* JADX INFO: renamed from: b */
        public boolean m17720b() {
            return !this.f15994k && this.f15990g == this.f15986c && this.f15991h == this.f15987d && this.f15993j == this.f15988e && this.f15992i == this.f15985b.getRootAlpha();
        }

        /* JADX INFO: renamed from: c */
        public void m17721c(int i10, int i11) {
            if (this.f15989f == null || !m17719a(i10, i11)) {
                this.f15989f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f15994k = true;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m17722d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f15989f, (Rect) null, rect, m17723e(colorFilter));
        }

        /* JADX INFO: renamed from: e */
        public Paint m17723e(ColorFilter colorFilter) {
            if (!m17724f() && colorFilter == null) {
                return null;
            }
            if (this.f15995l == null) {
                Paint paint = new Paint();
                this.f15995l = paint;
                paint.setFilterBitmap(true);
            }
            this.f15995l.setAlpha(this.f15985b.getRootAlpha());
            this.f15995l.setColorFilter(colorFilter);
            return this.f15995l;
        }

        /* JADX INFO: renamed from: f */
        public boolean m17724f() {
            return this.f15985b.getRootAlpha() < 255;
        }

        /* JADX INFO: renamed from: g */
        public boolean m17725g() {
            return this.f15985b.m17717f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15984a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m17726h(int[] iArr) {
            boolean zM17718g = this.f15985b.m17718g(iArr);
            this.f15994k |= zM17718g;
            return zM17718g;
        }

        /* JADX INFO: renamed from: i */
        public void m17727i() {
            this.f15990g = this.f15986c;
            this.f15991h = this.f15987d;
            this.f15992i = this.f15985b.getRootAlpha();
            this.f15993j = this.f15988e;
            this.f15994k = false;
        }

        /* JADX INFO: renamed from: j */
        public void m17728j(int i10, int i11) {
            this.f15989f.eraseColor(0);
            this.f15985b.m17716b(new Canvas(this.f15989f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C3915f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C3915f(this);
        }

        public h() {
            this.f15986c = null;
            this.f15987d = C3915f.f15928q;
            this.f15985b = new g();
        }
    }

    C3915f() {
        this.f15933f = true;
        this.f15935n = new float[9];
        this.f15936o = new Matrix();
        this.f15937p = new Rect();
        this.f15929b = new h();
    }

    /* JADX INFO: renamed from: a */
    static int m17690a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    /* JADX INFO: renamed from: b */
    public static C3915f m17691b(Resources resources, int i10, Resources.Theme theme) {
        C3915f c3915f = new C3915f();
        c3915f.f15927a = AbstractC0100k.m436f(resources, i10, theme);
        c3915f.f15934i = new i(c3915f.f15927a.getConstantState());
        return c3915f;
    }

    /* JADX INFO: renamed from: d */
    private void m17692d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f15929b;
        g gVar = hVar.f15985b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f15975h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.m17707g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f15951b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f15983p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f15984a = cVar.f15966d | hVar.f15984a;
                    z10 = false;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.m17701e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f15951b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f15983p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f15984a = bVar.f15966d | hVar.f15984a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.m17710c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f15951b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f15983p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f15984a = dVar2.f15960k | hVar.f15984a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m17693e() {
        return isAutoMirrored() && AbstractC0428a.m1616f(this) == 1;
    }

    /* JADX INFO: renamed from: f */
    private static PorterDuff.Mode m17694f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m17695h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f15929b;
        g gVar = hVar.f15985b;
        hVar.f15987d = m17694f(AbstractC0103n.m465g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM461c = AbstractC0103n.m461c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM461c != null) {
            hVar.f15986c = colorStateListM461c;
        }
        hVar.f15988e = AbstractC0103n.m459a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f15988e);
        gVar.f15978k = AbstractC0103n.m464f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f15978k);
        float fM464f = AbstractC0103n.m464f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f15979l);
        gVar.f15979l = fM464f;
        if (gVar.f15978k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM464f <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f15976i = typedArray.getDimension(3, gVar.f15976i);
        float dimension = typedArray.getDimension(2, gVar.f15977j);
        gVar.f15977j = dimension;
        if (gVar.f15976i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(AbstractC0103n.m464f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f15981n = string;
            gVar.f15983p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    /* JADX INFO: renamed from: c */
    Object m17696c(String str) {
        return this.f15929b.f15985b.f15983p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f15927a;
        if (drawable == null) {
            return false;
        }
        AbstractC0428a.m1612b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f15937p);
        if (this.f15937p.width() <= 0 || this.f15937p.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f15931d;
        if (colorFilter == null) {
            colorFilter = this.f15930c;
        }
        canvas.getMatrix(this.f15936o);
        this.f15936o.getValues(this.f15935n);
        float fAbs = Math.abs(this.f15935n[0]);
        float fAbs2 = Math.abs(this.f15935n[4]);
        float fAbs3 = Math.abs(this.f15935n[1]);
        float fAbs4 = Math.abs(this.f15935n[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f15937p.width() * fAbs);
        int iHeight = (int) (this.f15937p.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f15937p;
        canvas.translate(rect.left, rect.top);
        if (m17693e()) {
            canvas.translate(this.f15937p.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f15937p.offsetTo(0, 0);
        this.f15929b.m17721c(iMin, iMin2);
        if (!this.f15933f) {
            this.f15929b.m17728j(iMin, iMin2);
        } else if (!this.f15929b.m17720b()) {
            this.f15929b.m17728j(iMin, iMin2);
            this.f15929b.m17727i();
        }
        this.f15929b.m17722d(canvas, colorFilter, this.f15937p);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: g */
    void m17697g(boolean z10) {
        this.f15933f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f15927a;
        return drawable != null ? AbstractC0428a.m1614d(drawable) : this.f15929b.f15985b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f15929b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f15927a;
        return drawable != null ? AbstractC0428a.m1615e(drawable) : this.f15931d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f15927a != null) {
            return new i(this.f15927a.getConstantState());
        }
        this.f15929b.f15984a = getChangingConfigurations();
        return this.f15929b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f15929b.f15985b.f15977j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f15929b.f15985b.f15976i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: renamed from: i */
    PorterDuffColorFilter m17698i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f15927a;
        return drawable != null ? AbstractC0428a.m1618h(drawable) : this.f15929b.f15988e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f15929b;
        if (hVar == null) {
            return false;
        }
        if (hVar.m17725g()) {
            return true;
        }
        ColorStateList colorStateList = this.f15929b.f15986c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f15932e && super.mutate() == this) {
            this.f15929b = new h(this.f15929b);
            this.f15932e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f15929b;
        ColorStateList colorStateList = hVar.f15986c;
        if (colorStateList == null || (mode = hVar.f15987d) == null) {
            z10 = false;
        } else {
            this.f15930c = m17698i(this.f15930c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.m17725g() || !hVar.m17726h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f15929b.f15985b.getRootAlpha() != i10) {
            this.f15929b.f15985b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1620j(drawable, z10);
        } else {
            this.f15929b.f15988e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1624n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1625o(drawable, colorStateList);
            return;
        }
        h hVar = this.f15929b;
        if (hVar.f15986c != colorStateList) {
            hVar.f15986c = colorStateList;
            this.f15930c = m17698i(this.f15930c, colorStateList, hVar.f15987d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1626p(drawable, mode);
            return;
        }
        h hVar = this.f15929b;
        if (hVar.f15987d != mode) {
            hVar.f15987d = mode;
            this.f15930c = m17698i(this.f15930c, hVar.f15986c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        private final Drawable.ConstantState f15996a;

        public i(Drawable.ConstantState constantState) {
            this.f15996a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f15996a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15996a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C3915f c3915f = new C3915f();
            c3915f.f15927a = (VectorDrawable) this.f15996a.newDrawable();
            return c3915f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C3915f c3915f = new C3915f();
            c3915f.f15927a = (VectorDrawable) this.f15996a.newDrawable(resources);
            return c3915f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C3915f c3915f = new C3915f();
            c3915f.f15927a = (VectorDrawable) this.f15996a.newDrawable(resources, theme);
            return c3915f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f15931d = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: a */
        protected AbstractC0228g.b[] f15963a;

        /* JADX INFO: renamed from: b */
        String f15964b;

        /* JADX INFO: renamed from: c */
        int f15965c;

        /* JADX INFO: renamed from: d */
        int f15966d;

        public f() {
            super();
            this.f15963a = null;
            this.f15965c = 0;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo17700c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public void m17711d(Path path) {
            path.reset();
            AbstractC0228g.b[] bVarArr = this.f15963a;
            if (bVarArr != null) {
                AbstractC0228g.b.m916h(bVarArr, path);
            }
        }

        public AbstractC0228g.b[] getPathData() {
            return this.f15963a;
        }

        public String getPathName() {
            return this.f15964b;
        }

        public void setPathData(AbstractC0228g.b[] bVarArr) {
            if (AbstractC0228g.m899b(this.f15963a, bVarArr)) {
                AbstractC0228g.m908k(this.f15963a, bVarArr);
            } else {
                this.f15963a = AbstractC0228g.m903f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f15963a = null;
            this.f15965c = 0;
            this.f15964b = fVar.f15964b;
            this.f15966d = fVar.f15966d;
            this.f15963a = AbstractC0228g.m903f(fVar.f15963a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1617g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f15929b;
        hVar.f15985b = new g();
        TypedArray typedArrayM467i = AbstractC0103n.m467i(resources, theme, attributeSet, AbstractC3910a.f15898a);
        m17695h(typedArrayM467i, xmlPullParser, theme);
        typedArrayM467i.recycle();
        hVar.f15984a = getChangingConfigurations();
        hVar.f15994k = true;
        m17692d(resources, xmlPullParser, attributeSet, theme);
        this.f15930c = m17698i(this.f15930c, hVar.f15986c, hVar.f15987d);
    }

    C3915f(h hVar) {
        this.f15933f = true;
        this.f15935n = new float[9];
        this.f15936o = new Matrix();
        this.f15937p = new Rect();
        this.f15929b = hVar;
        this.f15930c = m17698i(this.f15930c, hVar.f15986c, hVar.f15987d);
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends f {

        /* JADX INFO: renamed from: e */
        private int[] f15938e;

        /* JADX INFO: renamed from: f */
        C0093d f15939f;

        /* JADX INFO: renamed from: g */
        float f15940g;

        /* JADX INFO: renamed from: h */
        C0093d f15941h;

        /* JADX INFO: renamed from: i */
        float f15942i;

        /* JADX INFO: renamed from: j */
        float f15943j;

        /* JADX INFO: renamed from: k */
        float f15944k;

        /* JADX INFO: renamed from: l */
        float f15945l;

        /* JADX INFO: renamed from: m */
        float f15946m;

        /* JADX INFO: renamed from: n */
        Paint.Cap f15947n;

        /* JADX INFO: renamed from: o */
        Paint.Join f15948o;

        /* JADX INFO: renamed from: p */
        float f15949p;

        c() {
            this.f15940g = 0.0f;
            this.f15942i = 1.0f;
            this.f15943j = 1.0f;
            this.f15944k = 0.0f;
            this.f15945l = 1.0f;
            this.f15946m = 0.0f;
            this.f15947n = Paint.Cap.BUTT;
            this.f15948o = Paint.Join.MITER;
            this.f15949p = 4.0f;
        }

        /* JADX INFO: renamed from: e */
        private Paint.Cap m17702e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        /* JADX INFO: renamed from: f */
        private Paint.Join m17703f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        /* JADX INFO: renamed from: h */
        private void m17704h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f15938e = null;
            if (AbstractC0103n.m466h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f15964b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f15963a = AbstractC0228g.m901d(string2);
                }
                this.f15941h = AbstractC0103n.m463e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f15943j = AbstractC0103n.m464f(typedArray, xmlPullParser, "fillAlpha", 12, this.f15943j);
                this.f15947n = m17702e(AbstractC0103n.m465g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f15947n);
                this.f15948o = m17703f(AbstractC0103n.m465g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f15948o);
                this.f15949p = AbstractC0103n.m464f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f15949p);
                this.f15939f = AbstractC0103n.m463e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f15942i = AbstractC0103n.m464f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f15942i);
                this.f15940g = AbstractC0103n.m464f(typedArray, xmlPullParser, "strokeWidth", 4, this.f15940g);
                this.f15945l = AbstractC0103n.m464f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f15945l);
                this.f15946m = AbstractC0103n.m464f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f15946m);
                this.f15944k = AbstractC0103n.m464f(typedArray, xmlPullParser, "trimPathStart", 5, this.f15944k);
                this.f15965c = AbstractC0103n.m465g(typedArray, xmlPullParser, "fillType", 13, this.f15965c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.C3915f.e
        /* JADX INFO: renamed from: a */
        public boolean mo17705a() {
            return this.f15941h.m397i() || this.f15939f.m397i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C3915f.e
        /* JADX INFO: renamed from: b */
        public boolean mo17706b(int[] iArr) {
            return this.f15939f.m398j(iArr) | this.f15941h.m398j(iArr);
        }

        /* JADX INFO: renamed from: g */
        public void m17707g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM467i = AbstractC0103n.m467i(resources, theme, attributeSet, AbstractC3910a.f15900c);
            m17704h(typedArrayM467i, xmlPullParser, theme);
            typedArrayM467i.recycle();
        }

        float getFillAlpha() {
            return this.f15943j;
        }

        int getFillColor() {
            return this.f15941h.m394e();
        }

        float getStrokeAlpha() {
            return this.f15942i;
        }

        int getStrokeColor() {
            return this.f15939f.m394e();
        }

        float getStrokeWidth() {
            return this.f15940g;
        }

        float getTrimPathEnd() {
            return this.f15945l;
        }

        float getTrimPathOffset() {
            return this.f15946m;
        }

        float getTrimPathStart() {
            return this.f15944k;
        }

        void setFillAlpha(float f10) {
            this.f15943j = f10;
        }

        void setFillColor(int i10) {
            this.f15941h.m399k(i10);
        }

        void setStrokeAlpha(float f10) {
            this.f15942i = f10;
        }

        void setStrokeColor(int i10) {
            this.f15939f.m399k(i10);
        }

        void setStrokeWidth(float f10) {
            this.f15940g = f10;
        }

        void setTrimPathEnd(float f10) {
            this.f15945l = f10;
        }

        void setTrimPathOffset(float f10) {
            this.f15946m = f10;
        }

        void setTrimPathStart(float f10) {
            this.f15944k = f10;
        }

        c(c cVar) {
            super(cVar);
            this.f15940g = 0.0f;
            this.f15942i = 1.0f;
            this.f15943j = 1.0f;
            this.f15944k = 0.0f;
            this.f15945l = 1.0f;
            this.f15946m = 0.0f;
            this.f15947n = Paint.Cap.BUTT;
            this.f15948o = Paint.Join.MITER;
            this.f15949p = 4.0f;
            this.f15938e = cVar.f15938e;
            this.f15939f = cVar.f15939f;
            this.f15940g = cVar.f15940g;
            this.f15942i = cVar.f15942i;
            this.f15941h = cVar.f15941h;
            this.f15965c = cVar.f15965c;
            this.f15943j = cVar.f15943j;
            this.f15944k = cVar.f15944k;
            this.f15945l = cVar.f15945l;
            this.f15946m = cVar.f15946m;
            this.f15947n = cVar.f15947n;
            this.f15948o = cVar.f15948o;
            this.f15949p = cVar.f15949p;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class g {

        /* JADX INFO: renamed from: q */
        private static final Matrix f15967q = new Matrix();

        /* JADX INFO: renamed from: a */
        private final Path f15968a;

        /* JADX INFO: renamed from: b */
        private final Path f15969b;

        /* JADX INFO: renamed from: c */
        private final Matrix f15970c;

        /* JADX INFO: renamed from: d */
        Paint f15971d;

        /* JADX INFO: renamed from: e */
        Paint f15972e;

        /* JADX INFO: renamed from: f */
        private PathMeasure f15973f;

        /* JADX INFO: renamed from: g */
        private int f15974g;

        /* JADX INFO: renamed from: h */
        final d f15975h;

        /* JADX INFO: renamed from: i */
        float f15976i;

        /* JADX INFO: renamed from: j */
        float f15977j;

        /* JADX INFO: renamed from: k */
        float f15978k;

        /* JADX INFO: renamed from: l */
        float f15979l;

        /* JADX INFO: renamed from: m */
        int f15980m;

        /* JADX INFO: renamed from: n */
        String f15981n;

        /* JADX INFO: renamed from: o */
        Boolean f15982o;

        /* JADX INFO: renamed from: p */
        final C3487a f15983p;

        public g() {
            this.f15970c = new Matrix();
            this.f15976i = 0.0f;
            this.f15977j = 0.0f;
            this.f15978k = 0.0f;
            this.f15979l = 0.0f;
            this.f15980m = JfifUtil.MARKER_FIRST_BYTE;
            this.f15981n = null;
            this.f15982o = null;
            this.f15983p = new C3487a();
            this.f15975h = new d();
            this.f15968a = new Path();
            this.f15969b = new Path();
        }

        /* JADX INFO: renamed from: a */
        private static float m17712a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        /* JADX INFO: renamed from: c */
        private void m17713c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f15950a.set(matrix);
            dVar2.f15950a.preConcat(dVar2.f15959j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f15951b.size()) {
                e eVar = (e) dVar2.f15951b.get(i12);
                if (eVar instanceof d) {
                    m17713c((d) eVar, dVar2.f15950a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    m17714d(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: d */
        private void m17714d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f15978k;
            float f11 = i11 / this.f15979l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f15950a;
            this.f15970c.set(matrix);
            this.f15970c.postScale(f10, f11);
            float fM17715e = m17715e(matrix);
            if (fM17715e == 0.0f) {
                return;
            }
            fVar.m17711d(this.f15968a);
            Path path = this.f15968a;
            this.f15969b.reset();
            if (fVar.mo17700c()) {
                this.f15969b.setFillType(fVar.f15965c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f15969b.addPath(path, this.f15970c);
                canvas.clipPath(this.f15969b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f15944k;
            if (f12 != 0.0f || cVar.f15945l != 1.0f) {
                float f13 = cVar.f15946m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f15945l + f13) % 1.0f;
                if (this.f15973f == null) {
                    this.f15973f = new PathMeasure();
                }
                this.f15973f.setPath(this.f15968a, false);
                float length = this.f15973f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                if (f16 > f17) {
                    this.f15973f.getSegment(f16, length, path, true);
                    this.f15973f.getSegment(0.0f, f17, path, true);
                } else {
                    this.f15973f.getSegment(f16, f17, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f15969b.addPath(path, this.f15970c);
            if (cVar.f15941h.m400l()) {
                C0093d c0093d = cVar.f15941h;
                if (this.f15972e == null) {
                    Paint paint = new Paint(1);
                    this.f15972e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f15972e;
                if (c0093d.m396h()) {
                    Shader shaderM395f = c0093d.m395f();
                    shaderM395f.setLocalMatrix(this.f15970c);
                    paint2.setShader(shaderM395f);
                    paint2.setAlpha(Math.round(cVar.f15943j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
                    paint2.setColor(C3915f.m17690a(c0093d.m394e(), cVar.f15943j));
                }
                paint2.setColorFilter(colorFilter);
                this.f15969b.setFillType(cVar.f15965c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f15969b, paint2);
            }
            if (cVar.f15939f.m400l()) {
                C0093d c0093d2 = cVar.f15939f;
                if (this.f15971d == null) {
                    Paint paint3 = new Paint(1);
                    this.f15971d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f15971d;
                Paint.Join join = cVar.f15948o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f15947n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f15949p);
                if (c0093d2.m396h()) {
                    Shader shaderM395f2 = c0093d2.m395f();
                    shaderM395f2.setLocalMatrix(this.f15970c);
                    paint4.setShader(shaderM395f2);
                    paint4.setAlpha(Math.round(cVar.f15942i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(JfifUtil.MARKER_FIRST_BYTE);
                    paint4.setColor(C3915f.m17690a(c0093d2.m394e(), cVar.f15942i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f15940g * fMin * fM17715e);
                canvas.drawPath(this.f15969b, paint4);
            }
        }

        /* JADX INFO: renamed from: e */
        private float m17715e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM17712a = m17712a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fM17712a) / fMax;
            }
            return 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public void m17716b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            m17713c(this.f15975h, f15967q, canvas, i10, i11, colorFilter);
        }

        /* JADX INFO: renamed from: f */
        public boolean m17717f() {
            if (this.f15982o == null) {
                this.f15982o = Boolean.valueOf(this.f15975h.mo17705a());
            }
            return this.f15982o.booleanValue();
        }

        /* JADX INFO: renamed from: g */
        public boolean m17718g(int[] iArr) {
            return this.f15975h.mo17706b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f15980m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f15980m = i10;
        }

        public g(g gVar) {
            this.f15970c = new Matrix();
            this.f15976i = 0.0f;
            this.f15977j = 0.0f;
            this.f15978k = 0.0f;
            this.f15979l = 0.0f;
            this.f15980m = JfifUtil.MARKER_FIRST_BYTE;
            this.f15981n = null;
            this.f15982o = null;
            C3487a c3487a = new C3487a();
            this.f15983p = c3487a;
            this.f15975h = new d(gVar.f15975h, c3487a);
            this.f15968a = new Path(gVar.f15968a);
            this.f15969b = new Path(gVar.f15969b);
            this.f15976i = gVar.f15976i;
            this.f15977j = gVar.f15977j;
            this.f15978k = gVar.f15978k;
            this.f15979l = gVar.f15979l;
            this.f15974g = gVar.f15974g;
            this.f15980m = gVar.f15980m;
            this.f15981n = gVar.f15981n;
            String str = gVar.f15981n;
            if (str != null) {
                c3487a.put(str, this);
            }
            this.f15982o = gVar.f15982o;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends e {

        /* JADX INFO: renamed from: a */
        final Matrix f15950a;

        /* JADX INFO: renamed from: b */
        final ArrayList f15951b;

        /* JADX INFO: renamed from: c */
        float f15952c;

        /* JADX INFO: renamed from: d */
        private float f15953d;

        /* JADX INFO: renamed from: e */
        private float f15954e;

        /* JADX INFO: renamed from: f */
        private float f15955f;

        /* JADX INFO: renamed from: g */
        private float f15956g;

        /* JADX INFO: renamed from: h */
        private float f15957h;

        /* JADX INFO: renamed from: i */
        private float f15958i;

        /* JADX INFO: renamed from: j */
        final Matrix f15959j;

        /* JADX INFO: renamed from: k */
        int f15960k;

        /* JADX INFO: renamed from: l */
        private int[] f15961l;

        /* JADX INFO: renamed from: m */
        private String f15962m;

        public d(d dVar, C3487a c3487a) {
            f bVar;
            super();
            this.f15950a = new Matrix();
            this.f15951b = new ArrayList();
            this.f15952c = 0.0f;
            this.f15953d = 0.0f;
            this.f15954e = 0.0f;
            this.f15955f = 1.0f;
            this.f15956g = 1.0f;
            this.f15957h = 0.0f;
            this.f15958i = 0.0f;
            Matrix matrix = new Matrix();
            this.f15959j = matrix;
            this.f15962m = null;
            this.f15952c = dVar.f15952c;
            this.f15953d = dVar.f15953d;
            this.f15954e = dVar.f15954e;
            this.f15955f = dVar.f15955f;
            this.f15956g = dVar.f15956g;
            this.f15957h = dVar.f15957h;
            this.f15958i = dVar.f15958i;
            this.f15961l = dVar.f15961l;
            String str = dVar.f15962m;
            this.f15962m = str;
            this.f15960k = dVar.f15960k;
            if (str != null) {
                c3487a.put(str, this);
            }
            matrix.set(dVar.f15959j);
            ArrayList arrayList = dVar.f15951b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                Object obj = arrayList.get(i10);
                if (obj instanceof d) {
                    this.f15951b.add(new d((d) obj, c3487a));
                } else {
                    if (obj instanceof c) {
                        bVar = new c((c) obj);
                    } else {
                        if (!(obj instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) obj);
                    }
                    this.f15951b.add(bVar);
                    Object obj2 = bVar.f15964b;
                    if (obj2 != null) {
                        c3487a.put(obj2, bVar);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        private void m17708d() {
            this.f15959j.reset();
            this.f15959j.postTranslate(-this.f15953d, -this.f15954e);
            this.f15959j.postScale(this.f15955f, this.f15956g);
            this.f15959j.postRotate(this.f15952c, 0.0f, 0.0f);
            this.f15959j.postTranslate(this.f15957h + this.f15953d, this.f15958i + this.f15954e);
        }

        /* JADX INFO: renamed from: e */
        private void m17709e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f15961l = null;
            this.f15952c = AbstractC0103n.m464f(typedArray, xmlPullParser, "rotation", 5, this.f15952c);
            this.f15953d = typedArray.getFloat(1, this.f15953d);
            this.f15954e = typedArray.getFloat(2, this.f15954e);
            this.f15955f = AbstractC0103n.m464f(typedArray, xmlPullParser, "scaleX", 3, this.f15955f);
            this.f15956g = AbstractC0103n.m464f(typedArray, xmlPullParser, "scaleY", 4, this.f15956g);
            this.f15957h = AbstractC0103n.m464f(typedArray, xmlPullParser, "translateX", 6, this.f15957h);
            this.f15958i = AbstractC0103n.m464f(typedArray, xmlPullParser, "translateY", 7, this.f15958i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f15962m = string;
            }
            m17708d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C3915f.e
        /* JADX INFO: renamed from: a */
        public boolean mo17705a() {
            for (int i10 = 0; i10 < this.f15951b.size(); i10++) {
                if (((e) this.f15951b.get(i10)).mo17705a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.C3915f.e
        /* JADX INFO: renamed from: b */
        public boolean mo17706b(int[] iArr) {
            boolean zMo17706b = false;
            for (int i10 = 0; i10 < this.f15951b.size(); i10++) {
                zMo17706b |= ((e) this.f15951b.get(i10)).mo17706b(iArr);
            }
            return zMo17706b;
        }

        /* JADX INFO: renamed from: c */
        public void m17710c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM467i = AbstractC0103n.m467i(resources, theme, attributeSet, AbstractC3910a.f15899b);
            m17709e(typedArrayM467i, xmlPullParser);
            typedArrayM467i.recycle();
        }

        public String getGroupName() {
            return this.f15962m;
        }

        public Matrix getLocalMatrix() {
            return this.f15959j;
        }

        public float getPivotX() {
            return this.f15953d;
        }

        public float getPivotY() {
            return this.f15954e;
        }

        public float getRotation() {
            return this.f15952c;
        }

        public float getScaleX() {
            return this.f15955f;
        }

        public float getScaleY() {
            return this.f15956g;
        }

        public float getTranslateX() {
            return this.f15957h;
        }

        public float getTranslateY() {
            return this.f15958i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f15953d) {
                this.f15953d = f10;
                m17708d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f15954e) {
                this.f15954e = f10;
                m17708d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f15952c) {
                this.f15952c = f10;
                m17708d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f15955f) {
                this.f15955f = f10;
                m17708d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f15956g) {
                this.f15956g = f10;
                m17708d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f15957h) {
                this.f15957h = f10;
                m17708d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f15958i) {
                this.f15958i = f10;
                m17708d();
            }
        }

        public d() {
            super();
            this.f15950a = new Matrix();
            this.f15951b = new ArrayList();
            this.f15952c = 0.0f;
            this.f15953d = 0.0f;
            this.f15954e = 0.0f;
            this.f15955f = 1.0f;
            this.f15956g = 1.0f;
            this.f15957h = 0.0f;
            this.f15958i = 0.0f;
            this.f15959j = new Matrix();
            this.f15962m = null;
        }
    }
}
