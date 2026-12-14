package p024C;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.List;
import p012B.AbstractC0097h;
import p108J.AbstractC1020j;

/* JADX INFO: renamed from: C.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0235n extends AbstractC0237p {
    /* JADX INFO: renamed from: e */
    private Font m934e(FontFamily fontFamily, int i10) {
        FontStyle fontStyle = new FontStyle((i10 & 1) != 0 ? 700 : 400, (i10 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM937j = m937j(fontStyle, font.getStyle());
        for (int i11 = 1; i11 < fontFamily.getSize(); i11++) {
            Font font2 = fontFamily.getFont(i11);
            int iM937j2 = m937j(fontStyle, font2.getStyle());
            if (iM937j2 < iM937j) {
                font = font2;
                iM937j = iM937j2;
            }
        }
        return font;
    }

    /* JADX INFO: renamed from: f */
    private Font m935f(CancellationSignal cancellationSignal, AbstractC1020j.b bVar, ContentResolver contentResolver) {
        return bVar.m3924i() ? mo943i(bVar) : m936h(cancellationSignal, bVar, contentResolver);
    }

    /* JADX INFO: renamed from: h */
    private Font m936h(CancellationSignal cancellationSignal, AbstractC1020j.b bVar, ContentResolver contentResolver) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.m3920e(), "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            try {
                Font.Builder ttcIndex = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(bVar.m3922g()).setSlant(bVar.m3923h() ? 1 : 0).setTtcIndex(bVar.m3919d());
                if (!TextUtils.isEmpty(bVar.m3921f())) {
                    ttcIndex.setFontVariationSettings(bVar.m3921f());
                }
                Font fontBuild = ttcIndex.build();
                parcelFileDescriptorOpenFileDescriptor.close();
                return fontBuild;
            } catch (Throwable th) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private static int m937j(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p024C.AbstractC0237p
    /* JADX INFO: renamed from: a */
    public Typeface mo938a(Context context, AbstractC0097h.c cVar, Resources resources, int i10) {
        try {
            FontFamily.Builder builder = null;
            for (AbstractC0097h.d dVar : cVar.m414a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, dVar.m415a()).setWeight(dVar.m418d()).setSlant(dVar.m419e() ? 1 : 0).setTtcIndex(dVar.m416b()).setFontVariationSettings(dVar.m417c()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m934e(fontFamilyBuild, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // p024C.AbstractC0237p
    /* JADX INFO: renamed from: b */
    public Typeface mo939b(Context context, CancellationSignal cancellationSignal, AbstractC1020j.b[] bVarArr, int i10) {
        try {
            FontFamily fontFamilyM942g = m942g(cancellationSignal, bVarArr, context.getContentResolver());
            if (fontFamilyM942g == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(fontFamilyM942g).setStyle(m934e(fontFamilyM942g, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // p024C.AbstractC0237p
    /* JADX INFO: renamed from: c */
    public Typeface mo940c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily fontFamilyM942g = m942g(cancellationSignal, (AbstractC1020j.b[]) list.get(0), contentResolver);
            if (fontFamilyM942g == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyM942g);
            for (int i11 = 1; i11 < list.size(); i11++) {
                FontFamily fontFamilyM942g2 = m942g(cancellationSignal, (AbstractC1020j.b[]) list.get(i11), contentResolver);
                if (fontFamilyM942g2 != null) {
                    customFallbackBuilder.addCustomFallback(fontFamilyM942g2);
                }
            }
            return customFallbackBuilder.setStyle(m934e(fontFamilyM942g, i10).getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    @Override // p024C.AbstractC0237p
    /* JADX INFO: renamed from: d */
    public Typeface mo941d(Context context, Resources resources, int i10, String str, int i11) {
        try {
            Font fontBuild = new Font.Builder(resources, i10).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e10) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    protected FontFamily m942g(CancellationSignal cancellationSignal, AbstractC1020j.b[] bVarArr, ContentResolver contentResolver) {
        FontFamily.Builder builder = null;
        for (AbstractC1020j.b bVar : bVarArr) {
            Font fontM935f = m935f(cancellationSignal, bVar, contentResolver);
            if (fontM935f != null) {
                if (builder == null) {
                    builder = new FontFamily.Builder(fontM935f);
                } else {
                    builder.addFont(fontM935f);
                }
            }
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: i */
    protected Font mo943i(AbstractC1020j.b bVar) {
        throw new UnsupportedOperationException("Getting font from Typeface is not supported before API31");
    }
}
