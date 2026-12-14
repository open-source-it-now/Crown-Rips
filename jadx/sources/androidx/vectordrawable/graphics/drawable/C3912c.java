package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.collection.C3487a;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p012B.AbstractC0100k;
import p012B.AbstractC0103n;
import p036D.AbstractC0428a;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3912c extends AbstractC3914e implements Animatable {

    /* JADX INFO: renamed from: b */
    private c f15912b;

    /* JADX INFO: renamed from: c */
    private Context f15913c;

    /* JADX INFO: renamed from: d */
    private ArgbEvaluator f15914d;

    /* JADX INFO: renamed from: e */
    d f15915e;

    /* JADX INFO: renamed from: f */
    private Animator.AnimatorListener f15916f;

    /* JADX INFO: renamed from: i */
    ArrayList f15917i;

    /* JADX INFO: renamed from: n */
    final Drawable.Callback f15918n;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Drawable.Callback {
        a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            C3912c.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            C3912c.this.scheduleSelf(runnable, j10);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            C3912c.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(C3912c.this.f15917i);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3911b) arrayList.get(i10)).mo9639b(C3912c.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(C3912c.this.f15917i);
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3911b) arrayList.get(i10)).mo9640c(C3912c.this);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        int f15921a;

        /* JADX INFO: renamed from: b */
        C3915f f15922b;

        /* JADX INFO: renamed from: c */
        AnimatorSet f15923c;

        /* JADX INFO: renamed from: d */
        ArrayList f15924d;

        /* JADX INFO: renamed from: e */
        C3487a f15925e;

        public c(Context context, c cVar, Drawable.Callback callback, Resources resources) {
            if (cVar != null) {
                this.f15921a = cVar.f15921a;
                C3915f c3915f = cVar.f15922b;
                if (c3915f != null) {
                    Drawable.ConstantState constantState = c3915f.getConstantState();
                    if (resources != null) {
                        this.f15922b = (C3915f) constantState.newDrawable(resources);
                    } else {
                        this.f15922b = (C3915f) constantState.newDrawable();
                    }
                    C3915f c3915f2 = (C3915f) this.f15922b.mutate();
                    this.f15922b = c3915f2;
                    c3915f2.setCallback(callback);
                    this.f15922b.setBounds(cVar.f15922b.getBounds());
                    this.f15922b.m17697g(false);
                }
                ArrayList arrayList = cVar.f15924d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f15924d = new ArrayList(size);
                    this.f15925e = new C3487a(size);
                    for (int i10 = 0; i10 < size; i10++) {
                        Animator animator = (Animator) cVar.f15924d.get(i10);
                        Animator animatorClone = animator.clone();
                        String str = (String) cVar.f15925e.get(animator);
                        animatorClone.setTarget(this.f15922b.m17696c(str));
                        this.f15924d.add(animatorClone);
                        this.f15925e.put(animatorClone, str);
                    }
                    m17688a();
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m17688a() {
            if (this.f15923c == null) {
                this.f15923c = new AnimatorSet();
            }
            this.f15923c.playTogether(this.f15924d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15921a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    C3912c() {
        this(null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static C3912c m17681a(Context context, int i10) {
        C3912c c3912c = new C3912c(context);
        Drawable drawableM436f = AbstractC0100k.m436f(context.getResources(), i10, context.getTheme());
        c3912c.f15927a = drawableM436f;
        drawableM436f.setCallback(c3912c.f15918n);
        c3912c.f15915e = new d(c3912c.f15927a.getConstantState());
        return c3912c;
    }

    /* JADX INFO: renamed from: c */
    private static void m17682c(AnimatedVectorDrawable animatedVectorDrawable, AbstractC3911b abstractC3911b) {
        animatedVectorDrawable.registerAnimationCallback(abstractC3911b.m17680a());
    }

    /* JADX INFO: renamed from: d */
    private void m17683d() {
        Animator.AnimatorListener animatorListener = this.f15916f;
        if (animatorListener != null) {
            this.f15912b.f15923c.removeListener(animatorListener);
            this.f15916f = null;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m17684e(String str, Animator animator) {
        animator.setTarget(this.f15912b.f15922b.m17696c(str));
        c cVar = this.f15912b;
        if (cVar.f15924d == null) {
            cVar.f15924d = new ArrayList();
            this.f15912b.f15925e = new C3487a();
        }
        this.f15912b.f15924d.add(animator);
        this.f15912b.f15925e.put(animator, str);
    }

    /* JADX INFO: renamed from: g */
    private static boolean m17685g(AnimatedVectorDrawable animatedVectorDrawable, AbstractC3911b abstractC3911b) {
        return animatedVectorDrawable.unregisterAnimationCallback(abstractC3911b.m17680a());
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1611a(drawable, theme);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m17686b(AbstractC3911b abstractC3911b) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            m17682c((AnimatedVectorDrawable) drawable, abstractC3911b);
            return;
        }
        if (abstractC3911b == null) {
            return;
        }
        if (this.f15917i == null) {
            this.f15917i = new ArrayList();
        }
        if (this.f15917i.contains(abstractC3911b)) {
            return;
        }
        this.f15917i.add(abstractC3911b);
        if (this.f15916f == null) {
            this.f15916f = new b();
        }
        this.f15912b.f15923c.addListener(this.f15916f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            return AbstractC0428a.m1612b(drawable);
        }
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
        this.f15912b.f15922b.draw(canvas);
        if (this.f15912b.f15923c.isStarted()) {
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m17687f(AbstractC3911b abstractC3911b) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            m17685g((AnimatedVectorDrawable) drawable, abstractC3911b);
        }
        ArrayList arrayList = this.f15917i;
        if (arrayList == null || abstractC3911b == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(abstractC3911b);
        if (this.f15917i.size() == 0) {
            m17683d();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f15927a;
        return drawable != null ? AbstractC0428a.m1614d(drawable) : this.f15912b.f15922b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f15912b.f15921a | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f15927a;
        return drawable != null ? AbstractC0428a.m1615e(drawable) : this.f15912b.f15922b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f15927a != null) {
            return new d(this.f15927a.getConstantState());
        }
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f15912b.f15922b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f15912b.f15922b.getIntrinsicWidth();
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
        return drawable != null ? drawable.getOpacity() : this.f15912b.f15922b.getOpacity();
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

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1617g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM467i = AbstractC0103n.m467i(resources, theme, attributeSet, AbstractC3910a.f15902e);
                    int resourceId = typedArrayM467i.getResourceId(0, 0);
                    if (resourceId != 0) {
                        C3915f c3915fM17691b = C3915f.m17691b(resources, resourceId, theme);
                        c3915fM17691b.m17697g(false);
                        c3915fM17691b.setCallback(this.f15918n);
                        C3915f c3915f = this.f15912b.f15922b;
                        if (c3915f != null) {
                            c3915f.setCallback(null);
                        }
                        this.f15912b.f15922b = c3915fM17691b;
                    }
                    typedArrayM467i.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, AbstractC3910a.f15903f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f15913c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m17684e(string, AbstractC3913d.m17689a(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f15912b.m17688a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f15927a;
        return drawable != null ? AbstractC0428a.m1618h(drawable) : this.f15912b.f15922b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f15927a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f15912b.f15923c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.isStateful() : this.f15912b.f15922b.isStateful();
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
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f15912b.f15922b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC3914e, android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.setLevel(i10) : this.f15912b.f15922b.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f15927a;
        return drawable != null ? drawable.setState(iArr) : this.f15912b.f15922b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else {
            this.f15912b.f15922b.setAlpha(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1620j(drawable, z10);
        } else {
            this.f15912b.f15922b.setAutoMirrored(z10);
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
            this.f15912b.f15922b.setTint(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1625o(drawable, colorStateList);
        } else {
            this.f15912b.f15922b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            AbstractC0428a.m1626p(drawable, mode);
        } else {
            this.f15912b.f15922b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.f15912b.f15922b.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f15912b.f15923c.isStarted()) {
                return;
            }
            this.f15912b.f15923c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f15912b.f15923c.end();
        }
    }

    private C3912c(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f15927a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f15912b.f15922b.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        private final Drawable.ConstantState f15926a;

        public d(Drawable.ConstantState constantState) {
            this.f15926a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f15926a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f15926a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C3912c c3912c = new C3912c();
            Drawable drawableNewDrawable = this.f15926a.newDrawable();
            c3912c.f15927a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c3912c.f15918n);
            return c3912c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C3912c c3912c = new C3912c();
            Drawable drawableNewDrawable = this.f15926a.newDrawable(resources);
            c3912c.f15927a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c3912c.f15918n);
            return c3912c;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C3912c c3912c = new C3912c();
            Drawable drawableNewDrawable = this.f15926a.newDrawable(resources, theme);
            c3912c.f15927a = drawableNewDrawable;
            drawableNewDrawable.setCallback(c3912c.f15918n);
            return c3912c;
        }
    }

    private C3912c(Context context, c cVar, Resources resources) {
        this.f15914d = null;
        this.f15916f = null;
        this.f15917i = null;
        a aVar = new a();
        this.f15918n = aVar;
        this.f15913c = context;
        if (cVar != null) {
            this.f15912b = cVar;
        } else {
            this.f15912b = new c(context, cVar, aVar, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
