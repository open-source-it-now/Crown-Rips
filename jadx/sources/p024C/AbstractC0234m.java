package p024C;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.C3497k;
import java.io.IOException;
import java.util.List;
import p012B.AbstractC0097h;
import p012B.AbstractC0100k;
import p108J.AbstractC1020j;
import p108J.C1016f;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: C.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0234m {

    /* JADX INFO: renamed from: a */
    private static final AbstractC0237p f895a;

    /* JADX INFO: renamed from: b */
    private static final C3497k f896b;

    /* JADX INFO: renamed from: c */
    private static Paint f897c;

    /* JADX INFO: renamed from: C.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends AbstractC1020j.c {

        /* JADX INFO: renamed from: a */
        private AbstractC0100k.e f898a;

        public a(AbstractC0100k.e eVar) {
            this.f898a = eVar;
        }

        @Override // p108J.AbstractC1020j.c
        /* JADX INFO: renamed from: a */
        public void mo932a(int i10) {
            AbstractC0100k.e eVar = this.f898a;
            if (eVar != null) {
                eVar.mo455f(i10);
            }
        }

        @Override // p108J.AbstractC1020j.c
        /* JADX INFO: renamed from: b */
        public void mo933b(Typeface typeface) {
            AbstractC0100k.e eVar = this.f898a;
            if (eVar != null) {
                eVar.mo456g(typeface);
            }
        }
    }

    static {
        AbstractC9476a.m40298b("TypefaceCompat static init");
        if (Build.VERSION.SDK_INT >= 31) {
            f895a = new C0236o();
        } else {
            f895a = new C0235n();
        }
        f896b = new C3497k(16);
        f897c = null;
        AbstractC9476a.m40300d();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m922a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m923b(Context context, CancellationSignal cancellationSignal, AbstractC1020j.b[] bVarArr, int i10) {
        AbstractC9476a.m40298b("TypefaceCompat.createFromFontInfo");
        try {
            return f895a.mo939b(context, cancellationSignal, bVarArr, i10);
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m924c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        AbstractC9476a.m40298b("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f895a.mo940c(context, cancellationSignal, list, i10);
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: d */
    public static Typeface m925d(Context context, AbstractC0097h.b bVar, Resources resources, int i10, String str, int i11, int i12, AbstractC0100k.e eVar, Handler handler, boolean z10) {
        Typeface typefaceMo938a;
        if (bVar instanceof AbstractC0097h.e) {
            AbstractC0097h.e eVar2 = (AbstractC0097h.e) bVar;
            Typeface typefaceM930i = m930i(eVar2);
            if (typefaceM930i != null) {
                if (eVar != null) {
                    eVar.m454d(typefaceM930i, handler);
                }
                f896b.put(m927f(resources, i10, str, i11, i12), typefaceM930i);
                return typefaceM930i;
            }
            typefaceMo938a = AbstractC1020j.m3909c(context, eVar2.m421b(), i12, !z10 ? eVar != null : eVar2.m420a() != 0, z10 ? eVar2.m423d() : -1, AbstractC0100k.e.m452e(handler), new a(eVar));
        } else {
            typefaceMo938a = f895a.mo938a(context, (AbstractC0097h.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceMo938a != null) {
                    eVar.m454d(typefaceMo938a, handler);
                } else {
                    eVar.m453c(-3, handler);
                }
            }
        }
        if (typefaceMo938a != null) {
            f896b.put(m927f(resources, i10, str, i11, i12), typefaceMo938a);
        }
        return typefaceMo938a;
    }

    /* JADX INFO: renamed from: e */
    public static Typeface m926e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceMo941d = f895a.mo941d(context, resources, i10, str, i12);
        if (typefaceMo941d != null) {
            f896b.put(m927f(resources, i10, str, i11, i12), typefaceMo941d);
        }
        return typefaceMo941d;
    }

    /* JADX INFO: renamed from: f */
    private static String m927f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    /* JADX INFO: renamed from: g */
    public static Typeface m928g(Resources resources, int i10, String str, int i11, int i12) {
        return (Typeface) f896b.get(m927f(resources, i10, str, i11, i12));
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m929h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static Typeface m930i(AbstractC0097h.e eVar) {
        FontFamily fontFamilyBuild;
        Typeface typefaceM929h;
        String strM422c = eVar.m422c();
        if (!TextUtils.isEmpty(strM422c) && (typefaceM929h = m929h(strM422c)) != null) {
            return typefaceM929h;
        }
        List listM421b = eVar.m421b();
        if (listM421b.size() == 1) {
            return m929h(((C1016f) listM421b.get(0)).m3893h());
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        for (int i10 = 0; i10 < listM421b.size(); i10++) {
            if (m929h(((C1016f) listM421b.get(i10)).m3893h()) == null) {
                return null;
            }
        }
        Typeface.CustomFallbackBuilder customFallbackBuilder = null;
        for (int i11 = 0; i11 < listM421b.size(); i11++) {
            C1016f c1016f = (C1016f) listM421b.get(i11);
            if (i11 == listM421b.size() - 1 && TextUtils.isEmpty(c1016f.m3894i())) {
                customFallbackBuilder.setSystemFallback(c1016f.m3893h());
                break;
            }
            Font fontM931j = m931j(m929h(c1016f.m3893h()));
            if (fontM931j == null) {
                Log.w("TypefaceCompat", "Unable identify the primary font for " + c1016f.m3893h() + ". Falling back to provider font.");
                return null;
            }
            if (TextUtils.isEmpty(c1016f.m3894i())) {
                try {
                    AbstractC0233l.m921a();
                    fontFamilyBuild = new FontFamily.Builder(AbstractC0232k.m920a(fontM931j).setFontVariationSettings(c1016f.m3894i()).build()).build();
                } catch (IOException unused) {
                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                    return null;
                }
            } else {
                fontFamilyBuild = new FontFamily.Builder(fontM931j).build();
            }
            if (customFallbackBuilder == null) {
                customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
            } else {
                customFallbackBuilder.addCustomFallback(fontFamilyBuild);
            }
        }
        return customFallbackBuilder.build();
    }

    /* JADX INFO: renamed from: j */
    public static Font m931j(Typeface typeface) {
        if (f897c == null) {
            f897c = new Paint();
        }
        f897c.setTextSize(10.0f);
        f897c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f897c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
