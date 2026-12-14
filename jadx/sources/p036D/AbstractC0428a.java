package p036D;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: D.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0428a {

    /* JADX INFO: renamed from: D.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m1629a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        /* JADX INFO: renamed from: b */
        static boolean m1630b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        /* JADX INFO: renamed from: c */
        static ColorFilter m1631c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        /* JADX INFO: renamed from: d */
        static void m1632d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        /* JADX INFO: renamed from: e */
        static void m1633e(Drawable drawable, float f10, float f11) {
            drawable.setHotspot(f10, f11);
        }

        /* JADX INFO: renamed from: f */
        static void m1634f(Drawable drawable, int i10, int i11, int i12, int i13) {
            drawable.setHotspotBounds(i10, i11, i12, i13);
        }

        /* JADX INFO: renamed from: g */
        static void m1635g(Drawable drawable, int i10) {
            drawable.setTint(i10);
        }

        /* JADX INFO: renamed from: h */
        static void m1636h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        /* JADX INFO: renamed from: i */
        static void m1637i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    /* JADX INFO: renamed from: D.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static int m1638a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        /* JADX INFO: renamed from: b */
        static boolean m1639b(Drawable drawable, int i10) {
            return drawable.setLayoutDirection(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1611a(Drawable drawable, Resources.Theme theme) {
        a.m1629a(drawable, theme);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1612b(Drawable drawable) {
        return a.m1630b(drawable);
    }

    /* JADX INFO: renamed from: c */
    public static void m1613c(Drawable drawable) {
        drawable.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public static int m1614d(Drawable drawable) {
        return drawable.getAlpha();
    }

    /* JADX INFO: renamed from: e */
    public static ColorFilter m1615e(Drawable drawable) {
        return a.m1631c(drawable);
    }

    /* JADX INFO: renamed from: f */
    public static int m1616f(Drawable drawable) {
        return b.m1638a(drawable);
    }

    /* JADX INFO: renamed from: g */
    public static void m1617g(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        a.m1632d(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1618h(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    /* JADX INFO: renamed from: i */
    public static void m1619i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    /* JADX INFO: renamed from: j */
    public static void m1620j(Drawable drawable, boolean z10) {
        drawable.setAutoMirrored(z10);
    }

    /* JADX INFO: renamed from: k */
    public static void m1621k(Drawable drawable, float f10, float f11) {
        a.m1633e(drawable, f10, f11);
    }

    /* JADX INFO: renamed from: l */
    public static void m1622l(Drawable drawable, int i10, int i11, int i12, int i13) {
        a.m1634f(drawable, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1623m(Drawable drawable, int i10) {
        return b.m1639b(drawable, i10);
    }

    /* JADX INFO: renamed from: n */
    public static void m1624n(Drawable drawable, int i10) {
        a.m1635g(drawable, i10);
    }

    /* JADX INFO: renamed from: o */
    public static void m1625o(Drawable drawable, ColorStateList colorStateList) {
        a.m1636h(drawable, colorStateList);
    }

    /* JADX INFO: renamed from: p */
    public static void m1626p(Drawable drawable, PorterDuff.Mode mode) {
        a.m1637i(drawable, mode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public static Drawable m1627q(Drawable drawable) {
        return drawable instanceof InterfaceC0429b ? ((InterfaceC0429b) drawable).m1641b() : drawable;
    }

    /* JADX INFO: renamed from: r */
    public static Drawable m1628r(Drawable drawable) {
        return drawable;
    }
}
