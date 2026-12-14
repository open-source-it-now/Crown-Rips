package p429j2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import p098I1.AbstractC0922i;
import p291Y2.C2918b;
import p416i2.InterfaceC6832a;
import p416i2.InterfaceC6833b;

/* JADX INFO: renamed from: j2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7751c extends ImageView {

    /* JADX INFO: renamed from: i */
    private static boolean f30060i = false;

    /* JADX INFO: renamed from: a */
    private final AbstractC7749a.a f30061a;

    /* JADX INFO: renamed from: b */
    private float f30062b;

    /* JADX INFO: renamed from: c */
    private C7750b f30063c;

    /* JADX INFO: renamed from: d */
    private boolean f30064d;

    /* JADX INFO: renamed from: e */
    private boolean f30065e;

    /* JADX INFO: renamed from: f */
    private Object f30066f;

    public AbstractC7751c(Context context) {
        super(context);
        this.f30061a = new AbstractC7749a.a();
        this.f30062b = 0.0f;
        this.f30064d = false;
        this.f30065e = false;
        this.f30066f = null;
        m33768c(context);
    }

    /* JADX INFO: renamed from: c */
    private void m33768c(Context context) {
        boolean zM11442d;
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("DraweeView#init");
            }
            if (this.f30064d) {
                if (zM11442d) {
                    return;
                } else {
                    return;
                }
            }
            boolean z10 = true;
            this.f30064d = true;
            this.f30063c = C7750b.m33754c(null, context);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (zM11442d) {
                    return;
                } else {
                    return;
                }
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!f30060i || context.getApplicationInfo().targetSdkVersion < 24) {
                z10 = false;
            }
            this.f30065e = z10;
        } finally {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m33769d() {
        Drawable drawable;
        if (!this.f30065e || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z10) {
        f30060i = z10;
    }

    /* JADX INFO: renamed from: a */
    protected void m33770a() {
        this.f30063c.m33761j();
    }

    /* JADX INFO: renamed from: b */
    protected void m33771b() {
        this.f30063c.m33762k();
    }

    /* JADX INFO: renamed from: e */
    protected void m33772e() {
        m33770a();
    }

    /* JADX INFO: renamed from: f */
    protected void m33773f() {
        m33771b();
    }

    public float getAspectRatio() {
        return this.f30062b;
    }

    public InterfaceC6832a getController() {
        return this.f30063c.m33757e();
    }

    public Object getExtraData() {
        return this.f30066f;
    }

    public InterfaceC6833b getHierarchy() {
        return this.f30063c.m33758f();
    }

    public Drawable getTopLevelDrawable() {
        return this.f30063c.m33759h();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m33769d();
        m33772e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m33769d();
        m33773f();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        m33769d();
        m33772e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        AbstractC7749a.a aVar = this.f30061a;
        aVar.f30052a = i10;
        aVar.f30053b = i11;
        AbstractC7749a.m33751b(aVar, this.f30062b, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        AbstractC7749a.a aVar2 = this.f30061a;
        super.onMeasure(aVar2.f30052a, aVar2.f30053b);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        m33769d();
        m33773f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f30063c.m33763l(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        m33769d();
    }

    public void setAspectRatio(float f10) {
        if (f10 == this.f30062b) {
            return;
        }
        this.f30062b = f10;
        requestLayout();
    }

    public void setController(InterfaceC6832a interfaceC6832a) {
        this.f30063c.m33766o(interfaceC6832a);
        super.setImageDrawable(this.f30063c.m33759h());
    }

    public void setExtraData(Object obj) {
        this.f30066f = obj;
    }

    public void setHierarchy(InterfaceC6833b interfaceC6833b) {
        this.f30063c.m33767p(interfaceC6833b);
        super.setImageDrawable(this.f30063c.m33759h());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        m33768c(getContext());
        this.f30063c.m33765n();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        m33768c(getContext());
        this.f30063c.m33765n();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i10) {
        m33768c(getContext());
        this.f30063c.m33765n();
        super.setImageResource(i10);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        m33768c(getContext());
        this.f30063c.m33765n();
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z10) {
        this.f30065e = z10;
    }

    @Override // android.view.View
    public String toString() {
        AbstractC0922i.a aVarM3490b = AbstractC0922i.m3490b(this);
        C7750b c7750b = this.f30063c;
        return aVarM3490b.m3494b("holder", c7750b != null ? c7750b.toString() : "<no holder set>").toString();
    }
}
