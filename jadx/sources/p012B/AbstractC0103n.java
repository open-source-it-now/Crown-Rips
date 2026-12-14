package p012B;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: B.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0103n {
    /* JADX INFO: renamed from: a */
    public static boolean m459a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, boolean z10) {
        return !m466h(xmlPullParser, str) ? z10 : typedArray.getBoolean(i10, z10);
    }

    /* JADX INFO: renamed from: b */
    public static int m460b(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, int i11) {
        return !m466h(xmlPullParser, str) ? i11 : typedArray.getColor(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static ColorStateList m461c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i10) {
        if (!m466h(xmlPullParser, str)) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(i10, typedValue);
        int i11 = typedValue.type;
        if (i11 != 2) {
            return (i11 < 28 || i11 > 31) ? AbstractC0092c.m384d(typedArray.getResources(), typedArray.getResourceId(i10, 0), theme) : m462d(typedValue);
        }
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + i10 + ": " + typedValue);
    }

    /* JADX INFO: renamed from: d */
    private static ColorStateList m462d(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    /* JADX INFO: renamed from: e */
    public static C0093d m463e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i10, int i11) {
        if (m466h(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i10, typedValue);
            int i12 = typedValue.type;
            if (i12 >= 28 && i12 <= 31) {
                return C0093d.m390b(typedValue.data);
            }
            C0093d c0093dM393g = C0093d.m393g(typedArray.getResources(), typedArray.getResourceId(i10, 0), theme);
            if (c0093dM393g != null) {
                return c0093dM393g;
            }
        }
        return C0093d.m390b(i11);
    }

    /* JADX INFO: renamed from: f */
    public static float m464f(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, float f10) {
        return !m466h(xmlPullParser, str) ? f10 : typedArray.getFloat(i10, f10);
    }

    /* JADX INFO: renamed from: g */
    public static int m465g(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, int i11) {
        return !m466h(xmlPullParser, str) ? i11 : typedArray.getInt(i10, i11);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m466h(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX INFO: renamed from: i */
    public static TypedArray m467i(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
