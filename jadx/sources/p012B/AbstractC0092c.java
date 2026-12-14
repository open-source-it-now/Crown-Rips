package p012B;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p072G.AbstractC0760a;
import p614y.AbstractC9373a;
import p614y.AbstractC9375c;

/* JADX INFO: renamed from: B.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0092c {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f409a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static ColorStateList m381a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m382b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: b */
    public static ColorStateList m382b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m385e(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    /* JADX INFO: renamed from: c */
    private static TypedValue m383c() {
        ThreadLocal threadLocal = f409a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m384d(Resources resources, int i10, Resources.Theme theme) {
        try {
            return m381a(resources, resources.getXml(i10), theme);
        } catch (Exception e10) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static ColorStateList m385e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i10 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM428a = new int[20];
        int i11 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i10 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM388h = m388h(resources, theme, attributeSet, AbstractC9375c.f35166b);
                int resourceId = typedArrayM388h.getResourceId(AbstractC9375c.f35167c, -1);
                if (resourceId == -1 || m386f(resources, resourceId)) {
                    color = typedArrayM388h.getColor(AbstractC9375c.f35167c, -65281);
                } else {
                    try {
                        color = m381a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM388h.getColor(AbstractC9375c.f35167c, -65281);
                    }
                }
                float f10 = 1.0f;
                if (typedArrayM388h.hasValue(AbstractC9375c.f35168d)) {
                    f10 = typedArrayM388h.getFloat(AbstractC9375c.f35168d, 1.0f);
                } else if (typedArrayM388h.hasValue(AbstractC9375c.f35170f)) {
                    f10 = typedArrayM388h.getFloat(AbstractC9375c.f35170f, 1.0f);
                }
                float f11 = (Build.VERSION.SDK_INT < 31 || !typedArrayM388h.hasValue(AbstractC9375c.f35169e)) ? typedArrayM388h.getFloat(AbstractC9375c.f35171g, -1.0f) : typedArrayM388h.getFloat(AbstractC9375c.f35169e, -1.0f);
                typedArrayM388h.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i12 = 0;
                for (int i13 = 0; i13 < attributeCount; i13++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i13);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != AbstractC9373a.f35097a && attributeNameResource != AbstractC9373a.f35098b) {
                        int i14 = i12 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i13, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i12] = attributeNameResource;
                        i12 = i14;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i12);
                iArrM428a = AbstractC0099j.m428a(iArrM428a, i11, m387g(color, f10, f11));
                iArr = (int[][]) AbstractC0099j.m429b(iArr, i11, iArrTrimStateSet);
                i11++;
            }
            i10 = 1;
        }
        int[] iArr3 = new int[i11];
        int[][] iArr4 = new int[i11][];
        System.arraycopy(iArrM428a, 0, iArr3, 0, i11);
        System.arraycopy(iArr, 0, iArr4, 0, i11);
        return new ColorStateList(iArr4, iArr3);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m386f(Resources resources, int i10) {
        TypedValue typedValueM383c = m383c();
        resources.getValue(i10, typedValueM383c, true);
        int i11 = typedValueM383c.type;
        return i11 >= 28 && i11 <= 31;
    }

    /* JADX INFO: renamed from: g */
    private static int m387g(int i10, float f10, float f11) {
        boolean z10 = f11 >= 0.0f && f11 <= 100.0f;
        if (f10 == 1.0f && !z10) {
            return i10;
        }
        int iM2998b = AbstractC0760a.m2998b((int) ((Color.alpha(i10) * f10) + 0.5f), 0, JfifUtil.MARKER_FIRST_BYTE);
        if (z10) {
            C0090a c0090aM358c = C0090a.m358c(i10);
            i10 = C0090a.m362m(c0090aM358c.m368j(), c0090aM358c.m367i(), f11);
        }
        return (i10 & 16777215) | (iM2998b << 24);
    }

    /* JADX INFO: renamed from: h */
    private static TypedArray m388h(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
