package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import p024C.AbstractC0225d;
import p376f.AbstractC6390a;
import p376f.AbstractC6392c;
import p376f.AbstractC6393d;
import p376f.AbstractC6394e;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3437k {

    /* JADX INFO: renamed from: b */
    private static final PorterDuff.Mode f12738b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    private static C3437k f12739c;

    /* JADX INFO: renamed from: a */
    private C3399P f12740a;

    /* JADX INFO: renamed from: androidx.appcompat.widget.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements C3399P.c {

        /* JADX INFO: renamed from: a */
        private final int[] f12741a = {AbstractC6394e.f24325R, AbstractC6394e.f24323P, AbstractC6394e.f24327a};

        /* JADX INFO: renamed from: b */
        private final int[] f12742b = {AbstractC6394e.f24341o, AbstractC6394e.f24309B, AbstractC6394e.f24346t, AbstractC6394e.f24342p, AbstractC6394e.f24343q, AbstractC6394e.f24345s, AbstractC6394e.f24344r};

        /* JADX INFO: renamed from: c */
        private final int[] f12743c = {AbstractC6394e.f24322O, AbstractC6394e.f24324Q, AbstractC6394e.f24337k, AbstractC6394e.f24318K, AbstractC6394e.f24319L, AbstractC6394e.f24320M, AbstractC6394e.f24321N};

        /* JADX INFO: renamed from: d */
        private final int[] f12744d = {AbstractC6394e.f24349w, AbstractC6394e.f24335i, AbstractC6394e.f24348v};

        /* JADX INFO: renamed from: e */
        private final int[] f12745e = {AbstractC6394e.f24317J, AbstractC6394e.f24326S};

        /* JADX INFO: renamed from: f */
        private final int[] f12746f = {AbstractC6394e.f24329c, AbstractC6394e.f24333g, AbstractC6394e.f24330d, AbstractC6394e.f24334h};

        a() {
        }

        /* JADX INFO: renamed from: f */
        private boolean m13766f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        private ColorStateList m13767g(Context context) {
            return m13768h(context, 0);
        }

        /* JADX INFO: renamed from: h */
        private ColorStateList m13768h(Context context, int i10) {
            int iM13651c = AbstractC3414V.m13651c(context, AbstractC6390a.f24287t);
            return new ColorStateList(new int[][]{AbstractC3414V.f12611b, AbstractC3414V.f12614e, AbstractC3414V.f12612c, AbstractC3414V.f12618i}, new int[]{AbstractC3414V.m13650b(context, AbstractC6390a.f24285r), AbstractC0225d.m883g(iM13651c, i10), AbstractC0225d.m883g(iM13651c, i10), i10});
        }

        /* JADX INFO: renamed from: i */
        private ColorStateList m13769i(Context context) {
            return m13768h(context, AbstractC3414V.m13651c(context, AbstractC6390a.f24284q));
        }

        /* JADX INFO: renamed from: j */
        private ColorStateList m13770j(Context context) {
            return m13768h(context, AbstractC3414V.m13651c(context, AbstractC6390a.f24285r));
        }

        /* JADX INFO: renamed from: k */
        private ColorStateList m13771k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM13653e = AbstractC3414V.m13653e(context, AbstractC6390a.f24291x);
            if (colorStateListM13653e == null || !colorStateListM13653e.isStateful()) {
                iArr[0] = AbstractC3414V.f12611b;
                iArr2[0] = AbstractC3414V.m13650b(context, AbstractC6390a.f24291x);
                iArr[1] = AbstractC3414V.f12615f;
                iArr2[1] = AbstractC3414V.m13651c(context, AbstractC6390a.f24286s);
                iArr[2] = AbstractC3414V.f12618i;
                iArr2[2] = AbstractC3414V.m13651c(context, AbstractC6390a.f24291x);
            } else {
                int[] iArr3 = AbstractC3414V.f12611b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM13653e.getColorForState(iArr3, 0);
                iArr[1] = AbstractC3414V.f12615f;
                iArr2[1] = AbstractC3414V.m13651c(context, AbstractC6390a.f24286s);
                iArr[2] = AbstractC3414V.f12618i;
                iArr2[2] = colorStateListM13653e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* JADX INFO: renamed from: l */
        private LayerDrawable m13772l(C3399P c3399p, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableM13551i = c3399p.m13551i(context, AbstractC6394e.f24313F);
            Drawable drawableM13551i2 = c3399p.m13551i(context, AbstractC6394e.f24314G);
            if ((drawableM13551i instanceof BitmapDrawable) && drawableM13551i.getIntrinsicWidth() == dimensionPixelSize && drawableM13551i.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM13551i;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM13551i.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM13551i.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM13551i2 instanceof BitmapDrawable) && drawableM13551i2.getIntrinsicWidth() == dimensionPixelSize && drawableM13551i2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM13551i2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM13551i2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM13551i2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* JADX INFO: renamed from: m */
        private void m13773m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C3437k.f12738b;
            }
            drawableMutate.setColorFilter(C3437k.m13759e(i10, mode));
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:24:0x005c  */
        /* JADX WARN: Code duplicated, block: B:26:0x0060 A[RETURN] */
        @Override // androidx.appcompat.widget.C3399P.c
        /* JADX INFO: renamed from: a */
        public boolean mo13563a(Context context, int i10, Drawable drawable) {
            int i11;
            boolean z10;
            int iRound;
            Drawable drawableMutate;
            PorterDuff.Mode mode = C3437k.f12738b;
            if (m13766f(this.f12741a, i10)) {
                i11 = AbstractC6390a.f24288u;
            } else if (m13766f(this.f12743c, i10)) {
                i11 = AbstractC6390a.f24286s;
            } else {
                if (!m13766f(this.f12744d, i10)) {
                    if (i10 == AbstractC6394e.f24347u) {
                        iRound = Math.round(40.8f);
                        i11 = 16842800;
                        z10 = true;
                    } else {
                        if (i10 != AbstractC6394e.f24338l) {
                            i11 = 0;
                            z10 = false;
                        }
                        iRound = -1;
                    }
                    if (z10) {
                        return false;
                    }
                    drawableMutate = drawable.mutate();
                    drawableMutate.setColorFilter(C3437k.m13759e(AbstractC3414V.m13651c(context, i11), mode));
                    if (iRound != -1) {
                        drawableMutate.setAlpha(iRound);
                    }
                    return true;
                }
                mode = PorterDuff.Mode.MULTIPLY;
                i11 = 16842801;
            }
            z10 = true;
            iRound = -1;
            if (z10) {
                return false;
            }
            drawableMutate = drawable.mutate();
            drawableMutate.setColorFilter(C3437k.m13759e(AbstractC3414V.m13651c(context, i11), mode));
            if (iRound != -1) {
                drawableMutate.setAlpha(iRound);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.C3399P.c
        /* JADX INFO: renamed from: b */
        public PorterDuff.Mode mo13564b(int i10) {
            if (i10 == AbstractC6394e.f24315H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C3399P.c
        /* JADX INFO: renamed from: c */
        public Drawable mo13565c(C3399P c3399p, Context context, int i10) {
            if (i10 == AbstractC6394e.f24336j) {
                return new LayerDrawable(new Drawable[]{c3399p.m13551i(context, AbstractC6394e.f24335i), c3399p.m13551i(context, AbstractC6394e.f24337k)});
            }
            if (i10 == AbstractC6394e.f24351y) {
                return m13772l(c3399p, context, AbstractC6393d.f24305c);
            }
            if (i10 == AbstractC6394e.f24350x) {
                return m13772l(c3399p, context, AbstractC6393d.f24306d);
            }
            if (i10 == AbstractC6394e.f24352z) {
                return m13772l(c3399p, context, AbstractC6393d.f24307e);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C3399P.c
        /* JADX INFO: renamed from: d */
        public ColorStateList mo13566d(Context context, int i10) {
            if (i10 == AbstractC6394e.f24339m) {
                return AbstractC6628a.m29022a(context, AbstractC6392c.f24299e);
            }
            if (i10 == AbstractC6394e.f24316I) {
                return AbstractC6628a.m29022a(context, AbstractC6392c.f24302h);
            }
            if (i10 == AbstractC6394e.f24315H) {
                return m13771k(context);
            }
            if (i10 == AbstractC6394e.f24332f) {
                return m13770j(context);
            }
            if (i10 == AbstractC6394e.f24328b) {
                return m13767g(context);
            }
            if (i10 == AbstractC6394e.f24331e) {
                return m13769i(context);
            }
            if (i10 == AbstractC6394e.f24311D || i10 == AbstractC6394e.f24312E) {
                return AbstractC6628a.m29022a(context, AbstractC6392c.f24301g);
            }
            if (m13766f(this.f12742b, i10)) {
                return AbstractC3414V.m13653e(context, AbstractC6390a.f24288u);
            }
            if (m13766f(this.f12745e, i10)) {
                return AbstractC6628a.m29022a(context, AbstractC6392c.f24298d);
            }
            if (m13766f(this.f12746f, i10)) {
                return AbstractC6628a.m29022a(context, AbstractC6392c.f24297c);
            }
            if (i10 == AbstractC6394e.f24308A) {
                return AbstractC6628a.m29022a(context, AbstractC6392c.f24300f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C3399P.c
        /* JADX INFO: renamed from: e */
        public boolean mo13567e(Context context, int i10, Drawable drawable) {
            if (i10 == AbstractC6394e.f24310C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m13773m(layerDrawable.findDrawableByLayerId(R.id.background), AbstractC3414V.m13651c(context, AbstractC6390a.f24288u), C3437k.f12738b);
                m13773m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), AbstractC3414V.m13651c(context, AbstractC6390a.f24288u), C3437k.f12738b);
                m13773m(layerDrawable.findDrawableByLayerId(R.id.progress), AbstractC3414V.m13651c(context, AbstractC6390a.f24286s), C3437k.f12738b);
                return true;
            }
            if (i10 != AbstractC6394e.f24351y && i10 != AbstractC6394e.f24350x && i10 != AbstractC6394e.f24352z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m13773m(layerDrawable2.findDrawableByLayerId(R.id.background), AbstractC3414V.m13650b(context, AbstractC6390a.f24288u), C3437k.f12738b);
            m13773m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), AbstractC3414V.m13651c(context, AbstractC6390a.f24286s), C3437k.f12738b);
            m13773m(layerDrawable2.findDrawableByLayerId(R.id.progress), AbstractC3414V.m13651c(context, AbstractC6390a.f24286s), C3437k.f12738b);
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C3437k m13758b() {
        try {
            if (f12739c == null) {
                m13760h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f12739c;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m13759e(int i10, PorterDuff.Mode mode) {
        return C3399P.m13544k(i10, mode);
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m13760h() {
        if (f12739c == null) {
            C3437k c3437k = new C3437k();
            f12739c = c3437k;
            c3437k.f12740a = C3399P.m13542g();
            f12739c.f12740a.m13557t(new a());
        }
    }

    /* JADX INFO: renamed from: i */
    static void m13761i(Drawable drawable, C3417X c3417x, int[] iArr) {
        C3399P.m13550v(drawable, c3417x, iArr);
    }

    /* JADX INFO: renamed from: c */
    public synchronized Drawable m13762c(Context context, int i10) {
        return this.f12740a.m13551i(context, i10);
    }

    /* JADX INFO: renamed from: d */
    synchronized Drawable m13763d(Context context, int i10, boolean z10) {
        return this.f12740a.m13552j(context, i10, z10);
    }

    /* JADX INFO: renamed from: f */
    synchronized ColorStateList m13764f(Context context, int i10) {
        return this.f12740a.m13553l(context, i10);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m13765g(Context context) {
        this.f12740a.m13555r(context);
    }
}
