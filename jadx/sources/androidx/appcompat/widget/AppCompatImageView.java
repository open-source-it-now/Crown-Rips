package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    private final C3428e f12329a;

    /* JADX INFO: renamed from: b */
    private final C3443q f12330b;

    /* JADX INFO: renamed from: c */
    private boolean f12331c;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3428e c3428e = this.f12329a;
        if (c3428e != null) {
            c3428e.m13726b();
        }
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            c3443q.m13794c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3428e c3428e = this.f12329a;
        if (c3428e != null) {
            return c3428e.m13727c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3428e c3428e = this.f12329a;
        if (c3428e != null) {
            return c3428e.m13728d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            return c3443q.m13795d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            return c3443q.m13796e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f12330b.m13797f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3428e c3428e = this.f12329a;
        if (c3428e != null) {
            c3428e.m13730f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3428e c3428e = this.f12329a;
        if (c3428e != null) {
            c3428e.m13731g(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            c3443q.m13794c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C3443q c3443q = this.f12330b;
        if (c3443q != null && drawable != null && !this.f12331c) {
            c3443q.m13799h(drawable);
        }
        super.setImageDrawable(drawable);
        C3443q c3443q2 = this.f12330b;
        if (c3443q2 != null) {
            c3443q2.m13794c();
            if (this.f12331c) {
                return;
            }
            this.f12330b.m13793b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i10) {
        super.setImageLevel(i10);
        this.f12331c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            c3443q.m13800i(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            c3443q.m13794c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3428e c3428e = this.f12329a;
        if (c3428e != null) {
            c3428e.m13733i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3428e c3428e = this.f12329a;
        if (c3428e != null) {
            c3428e.m13734j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            c3443q.m13801j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C3443q c3443q = this.f12330b;
        if (c3443q != null) {
            c3443q.m13802k(mode);
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i10) {
        super(C3416W.m13657b(context), attributeSet, i10);
        this.f12331c = false;
        AbstractC3414V.m13649a(this, getContext());
        C3428e c3428e = new C3428e(this);
        this.f12329a = c3428e;
        c3428e.m13729e(attributeSet, i10);
        C3443q c3443q = new C3443q(this);
        this.f12330b = c3443q;
        c3443q.m13798g(attributeSet, i10);
    }
}
