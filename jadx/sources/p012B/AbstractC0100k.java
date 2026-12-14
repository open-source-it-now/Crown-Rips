package p012B;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p024C.AbstractC0234m;
import p144M.AbstractC1451b;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: B.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0100k {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f426a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private static final WeakHashMap f427b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    private static final Object f428c = new Object();

    /* JADX INFO: renamed from: B.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Drawable m446a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        /* JADX INFO: renamed from: b */
        static Drawable m447b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    /* JADX INFO: renamed from: B.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static int m448a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        /* JADX INFO: renamed from: b */
        static ColorStateList m449b(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    /* JADX INFO: renamed from: B.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {

        /* JADX INFO: renamed from: a */
        final ColorStateList f429a;

        /* JADX INFO: renamed from: b */
        final Configuration f430b;

        /* JADX INFO: renamed from: c */
        final int f431c;

        c(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f429a = colorStateList;
            this.f430b = configuration;
            this.f431c = theme == null ? 0 : theme.hashCode();
        }
    }

    /* JADX INFO: renamed from: B.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d {

        /* JADX INFO: renamed from: a */
        final Resources f432a;

        /* JADX INFO: renamed from: b */
        final Resources.Theme f433b;

        d(Resources resources, Resources.Theme theme) {
            this.f432a = resources;
            this.f433b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f432a.equals(dVar.f432a) && AbstractC1451b.m5365a(this.f433b, dVar.f433b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return AbstractC1451b.m5366b(this.f432a, this.f433b);
        }
    }

    /* JADX INFO: renamed from: B.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class e {
        /* JADX INFO: renamed from: e */
        public static Handler m452e(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: c */
        public final void m453c(final int i10, Handler handler) {
            m452e(handler).post(new Runnable() { // from class: B.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f436a.mo455f(i10);
                }
            });
        }

        /* JADX INFO: renamed from: d */
        public final void m454d(final Typeface typeface, Handler handler) {
            m452e(handler).post(new Runnable() { // from class: B.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.f434a.mo456g(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: f */
        public abstract void mo455f(int i10);

        /* JADX INFO: renamed from: g */
        public abstract void mo456g(Typeface typeface);
    }

    /* JADX INFO: renamed from: B.k$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f {

        /* JADX INFO: renamed from: B.k$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a {
            /* JADX INFO: renamed from: a */
            static void m458a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m457a(Resources.Theme theme) {
            a.m458a(theme);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m431a(d dVar, int i10, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f428c) {
            try {
                WeakHashMap weakHashMap = f427b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i10, new c(colorStateList, dVar.f432a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f431c == r5.hashCode()) goto L22;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ColorStateList m432b(d dVar, int i10) {
        c cVar;
        synchronized (f428c) {
            try {
                SparseArray sparseArray = (SparseArray) f427b.get(dVar);
                if (sparseArray != null && sparseArray.size() > 0 && (cVar = (c) sparseArray.get(i10)) != null) {
                    if (cVar.f430b.equals(dVar.f432a.getConfiguration())) {
                        Resources.Theme theme = dVar.f433b;
                        if (theme != null || cVar.f431c != 0) {
                            if (theme != null) {
                            }
                        }
                        return cVar.f429a;
                    }
                    sparseArray.remove(i10);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m433c(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return m444n(context, i10, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: renamed from: d */
    public static int m434d(Resources resources, int i10, Resources.Theme theme) {
        return b.m448a(resources, i10, theme);
    }

    /* JADX INFO: renamed from: e */
    public static ColorStateList m435e(Resources resources, int i10, Resources.Theme theme) {
        d dVar = new d(resources, theme);
        ColorStateList colorStateListM432b = m432b(dVar, i10);
        if (colorStateListM432b != null) {
            return colorStateListM432b;
        }
        ColorStateList colorStateListM442l = m442l(resources, i10, theme);
        if (colorStateListM442l == null) {
            return b.m449b(resources, i10, theme);
        }
        m431a(dVar, i10, colorStateListM442l, theme);
        return colorStateListM442l;
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m436f(Resources resources, int i10, Resources.Theme theme) {
        return a.m446a(resources, i10, theme);
    }

    /* JADX INFO: renamed from: g */
    public static Drawable m437g(Resources resources, int i10, int i11, Resources.Theme theme) {
        return a.m447b(resources, i10, i11, theme);
    }

    /* JADX INFO: renamed from: h */
    public static Typeface m438h(Context context, int i10) {
        if (context.isRestricted()) {
            return null;
        }
        return m444n(context, i10, new TypedValue(), 0, null, null, false, false);
    }

    /* JADX INFO: renamed from: i */
    public static Typeface m439i(Context context, int i10, TypedValue typedValue, int i11, e eVar) {
        if (context.isRestricted()) {
            return null;
        }
        return m444n(context, i10, typedValue, i11, eVar, null, true, false);
    }

    /* JADX INFO: renamed from: j */
    public static void m440j(Context context, int i10, e eVar, Handler handler) {
        AbstractC1455f.m5377g(eVar);
        if (context.isRestricted()) {
            eVar.m453c(-4, handler);
        } else {
            m444n(context, i10, new TypedValue(), 0, eVar, handler, false, false);
        }
    }

    /* JADX INFO: renamed from: k */
    private static TypedValue m441k() {
        ThreadLocal threadLocal = f426a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: l */
    private static ColorStateList m442l(Resources resources, int i10, Resources.Theme theme) {
        if (m443m(resources, i10)) {
            return null;
        }
        try {
            return AbstractC0092c.m381a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    private static boolean m443m(Resources resources, int i10) {
        TypedValue typedValueM441k = m441k();
        resources.getValue(i10, typedValueM441k, true);
        int i11 = typedValueM441k.type;
        return i11 >= 28 && i11 <= 31;
    }

    /* JADX INFO: renamed from: n */
    private static Typeface m444n(Context context, int i10, TypedValue typedValue, int i11, e eVar, Handler handler, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        Typeface typefaceM445o = m445o(context, resources, typedValue, i10, i11, eVar, handler, z10, z11);
        if (typefaceM445o != null || eVar != null || z11) {
            return typefaceM445o;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX INFO: renamed from: o */
    private static Typeface m445o(Context context, Resources resources, TypedValue typedValue, int i10, int i11, e eVar, Handler handler, boolean z10, boolean z11) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (eVar != null) {
                eVar.m453c(-3, handler);
            }
            return null;
        }
        Typeface typefaceM928g = AbstractC0234m.m928g(resources, i10, string, typedValue.assetCookie, i11);
        if (typefaceM928g != null) {
            if (eVar != null) {
                eVar.m454d(typefaceM928g, handler);
            }
            return typefaceM928g;
        }
        if (z11) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceM926e = AbstractC0234m.m926e(context, resources, i10, string, typedValue.assetCookie, i11);
                if (eVar != null) {
                    if (typefaceM926e != null) {
                        eVar.m454d(typefaceM926e, handler);
                        return typefaceM926e;
                    }
                    eVar.m453c(-3, handler);
                }
                return typefaceM926e;
            }
            AbstractC0097h.b bVarM405b = AbstractC0097h.m405b(resources.getXml(i10), resources);
            if (bVarM405b == null) {
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (eVar != null) {
                    eVar.m453c(-3, handler);
                }
                return null;
            }
            try {
                return AbstractC0234m.m925d(context, bVarM405b, resources, i10, string, typedValue.assetCookie, i11, eVar, handler, z10);
            } catch (IOException e10) {
                e = e10;
                string = string;
                Log.e("ResourcesCompat", "Failed to read xml resource " + string, e);
                if (eVar != null) {
                    eVar.m453c(-3, handler);
                }
                return null;
            } catch (XmlPullParserException e11) {
                e = e11;
                string = string;
                Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e);
                if (eVar != null) {
                    eVar.m453c(-3, handler);
                }
                return null;
            }
        } catch (IOException e12) {
            e = e12;
        } catch (XmlPullParserException e13) {
            e = e13;
        }
    }
}
