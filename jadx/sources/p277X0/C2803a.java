package p277X0;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import p217S0.AbstractC2266b;
import p289Y0.C2902c;
import p289Y0.C2908i;
import p378f1.AbstractC6407e;

/* JADX INFO: renamed from: X0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2803a {

    /* JADX INFO: renamed from: d */
    private final AssetManager f10009d;

    /* JADX INFO: renamed from: e */
    private AbstractC2266b f10010e;

    /* JADX INFO: renamed from: a */
    private final C2908i f10006a = new C2908i();

    /* JADX INFO: renamed from: b */
    private final Map f10007b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map f10008c = new HashMap();

    /* JADX INFO: renamed from: f */
    private String f10011f = ".ttf";

    public C2803a(Drawable.Callback callback, AbstractC2266b abstractC2266b) {
        this.f10010e = abstractC2266b;
        if (callback instanceof View) {
            this.f10009d = ((View) callback).getContext().getAssets();
        } else {
            AbstractC6407e.m27306c("LottieDrawable must be inside of a view for images to work.");
            this.f10009d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private Typeface m10901a(C2902c c2902c) {
        Typeface typefaceCreateFromAsset;
        String strM11353a = c2902c.m11353a();
        Typeface typeface = (Typeface) this.f10008c.get(strM11353a);
        if (typeface != null) {
            return typeface;
        }
        String strM11355c = c2902c.m11355c();
        String strM11354b = c2902c.m11354b();
        AbstractC2266b abstractC2266b = this.f10010e;
        if (abstractC2266b != null) {
            typefaceCreateFromAsset = abstractC2266b.mo8838b(strM11353a, strM11355c, strM11354b);
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = this.f10010e.mo8837a(strM11353a);
            }
        } else {
            typefaceCreateFromAsset = null;
        }
        AbstractC2266b abstractC2266b2 = this.f10010e;
        if (abstractC2266b2 != null && typefaceCreateFromAsset == null) {
            String strM8840d = abstractC2266b2.m8840d(strM11353a, strM11355c, strM11354b);
            if (strM8840d == null) {
                strM8840d = this.f10010e.m8839c(strM11353a);
            }
            if (strM8840d != null) {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.f10009d, strM8840d);
            }
        }
        if (c2902c.m11356d() != null) {
            return c2902c.m11356d();
        }
        if (typefaceCreateFromAsset == null) {
            typefaceCreateFromAsset = Typeface.createFromAsset(this.f10009d, "fonts/" + strM11353a + this.f10011f);
        }
        this.f10008c.put(strM11353a, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* JADX INFO: renamed from: e */
    private Typeface m10902e(Typeface typeface, String str) {
        int i10;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }

    /* JADX INFO: renamed from: b */
    public Typeface m10903b(C2902c c2902c) {
        this.f10006a.m11375b(c2902c.m11353a(), c2902c.m11355c());
        Typeface typeface = (Typeface) this.f10007b.get(this.f10006a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM10902e = m10902e(m10901a(c2902c), c2902c.m11355c());
        this.f10007b.put(this.f10006a, typefaceM10902e);
        return typefaceM10902e;
    }

    /* JADX INFO: renamed from: c */
    public void m10904c(String str) {
        this.f10011f = str;
    }

    /* JADX INFO: renamed from: d */
    public void m10905d(AbstractC2266b abstractC2266b) {
        this.f10010e = abstractC2266b;
    }
}
