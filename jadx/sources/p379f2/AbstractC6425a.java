package p379f2;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: f2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6425a extends Drawable implements Drawable.Callback, InterfaceC6422D, InterfaceC6421C {

    /* JADX INFO: renamed from: a */
    private InterfaceC6422D f24754a;

    /* JADX INFO: renamed from: c */
    private final Drawable[] f24756c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6427c[] f24757d;

    /* JADX INFO: renamed from: b */
    private final C6428d f24755b = new C6428d();

    /* JADX INFO: renamed from: e */
    private final Rect f24758e = new Rect();

    /* JADX INFO: renamed from: f */
    private boolean f24759f = false;

    /* JADX INFO: renamed from: i */
    private boolean f24760i = false;

    /* JADX INFO: renamed from: n */
    private boolean f24761n = false;

    /* JADX INFO: renamed from: f2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC6427c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24762a;

        a(int i10) {
            this.f24762a = i10;
        }

        @Override // p379f2.InterfaceC6427c
        /* JADX INFO: renamed from: l */
        public Drawable mo27399l(Drawable drawable) {
            return AbstractC6425a.this.m27398f(this.f24762a, drawable);
        }

        @Override // p379f2.InterfaceC6427c
        /* JADX INFO: renamed from: s */
        public Drawable mo27400s() {
            return AbstractC6425a.this.m27395b(this.f24762a);
        }
    }

    public AbstractC6425a(Drawable[] drawableArr) {
        int i10 = 0;
        AbstractC0924k.m3502g(drawableArr);
        this.f24756c = drawableArr;
        while (true) {
            Drawable[] drawableArr2 = this.f24756c;
            if (i10 >= drawableArr2.length) {
                this.f24757d = new InterfaceC6427c[drawableArr2.length];
                return;
            } else {
                C6429e.m27411d(drawableArr2[i10], this, this);
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC6427c m27394a(int i10) {
        return new a(i10);
    }

    /* JADX INFO: renamed from: b */
    public Drawable m27395b(int i10) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i10 < this.f24756c.length));
        return this.f24756c[i10];
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC6427c m27396c(int i10) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i10 < this.f24757d.length));
        InterfaceC6427c[] interfaceC6427cArr = this.f24757d;
        if (interfaceC6427cArr[i10] == null) {
            interfaceC6427cArr[i10] = m27394a(i10);
        }
        return this.f24757d[i10];
    }

    @Override // p379f2.InterfaceC6421C
    /* JADX INFO: renamed from: d */
    public void mo27390d(InterfaceC6422D interfaceC6422D) {
        this.f24754a = interfaceC6422D;
    }

    /* JADX INFO: renamed from: e */
    public int m27397e() {
        return this.f24756c.length;
    }

    /* JADX INFO: renamed from: f */
    public Drawable m27398f(int i10, Drawable drawable) {
        AbstractC0924k.m3497b(Boolean.valueOf(i10 >= 0));
        AbstractC0924k.m3497b(Boolean.valueOf(i10 < this.f24756c.length));
        Drawable drawable2 = this.f24756c[i10];
        if (drawable != drawable2) {
            if (drawable != null && this.f24761n) {
                drawable.mutate();
            }
            C6429e.m27411d(this.f24756c[i10], null, null);
            C6429e.m27411d(drawable, null, null);
            C6429e.m27412e(drawable, this.f24755b);
            C6429e.m27408a(drawable, this);
            C6429e.m27411d(drawable, this, this);
            this.f24760i = false;
            this.f24756c[i10] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // p379f2.InterfaceC6422D
    /* JADX INFO: renamed from: g */
    public void mo27391g(Matrix matrix) {
        InterfaceC6422D interfaceC6422D = this.f24754a;
        if (interfaceC6422D != null) {
            interfaceC6422D.mo27391g(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i10 = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i10++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (this.f24756c.length == 0) {
            return -2;
        }
        int i10 = 1;
        int iResolveOpacity = -1;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return iResolveOpacity;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int i10 = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        Rect rect2 = this.f24758e;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.f24760i) {
            this.f24759f = false;
            int i10 = 0;
            while (true) {
                Drawable[] drawableArr = this.f24756c;
                boolean z10 = true;
                if (i10 >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i10];
                boolean z11 = this.f24759f;
                if (drawable == null || !drawable.isStateful()) {
                    z10 = false;
                }
                this.f24759f = z11 | z10;
                i10++;
            }
            this.f24760i = true;
        }
        return this.f24759f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                this.f24761n = true;
                return this;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.mutate();
            }
            i10++;
        }
    }

    @Override // p379f2.InterfaceC6422D
    /* JADX INFO: renamed from: n */
    public void mo27392n(RectF rectF) {
        InterfaceC6422D interfaceC6422D = this.f24754a;
        if (interfaceC6422D != null) {
            interfaceC6422D.mo27392n(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        int i11 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i11 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i11];
            if (drawable != null && drawable.setLevel(i10)) {
                z10 = true;
            }
            i11++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return z10;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null && drawable.setState(iArr)) {
                z10 = true;
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f24755b.m27405c(colorFilter);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f24755b.m27406d(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setDither(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f24755b.m27407e(z10);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setFilterBitmap(z10);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setHotspot(f10, f11);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        int i10 = 0;
        while (true) {
            Drawable[] drawableArr = this.f24756c;
            if (i10 >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i10];
            if (drawable != null) {
                drawable.setVisible(z10, z11);
            }
            i10++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
