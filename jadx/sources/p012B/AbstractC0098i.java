package p012B;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p614y.AbstractC9375c;

/* JADX INFO: renamed from: B.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0098i {
    /* JADX INFO: renamed from: a */
    private static a m424a(a aVar, int i10, int i11, boolean z10, int i12) {
        if (aVar != null) {
            return aVar;
        }
        return z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    /* JADX INFO: renamed from: b */
    static Shader m425b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM467i = AbstractC0103n.m467i(resources, theme, attributeSet, AbstractC9375c.f35149F);
        float fM464f = AbstractC0103n.m464f(typedArrayM467i, xmlPullParser, "startX", AbstractC9375c.f35158O, 0.0f);
        float fM464f2 = AbstractC0103n.m464f(typedArrayM467i, xmlPullParser, "startY", AbstractC9375c.f35159P, 0.0f);
        float fM464f3 = AbstractC0103n.m464f(typedArrayM467i, xmlPullParser, "endX", AbstractC9375c.f35160Q, 0.0f);
        float fM464f4 = AbstractC0103n.m464f(typedArrayM467i, xmlPullParser, "endY", AbstractC9375c.f35161R, 0.0f);
        float fM464f5 = AbstractC0103n.m464f(typedArrayM467i, xmlPullParser, "centerX", AbstractC9375c.f35153J, 0.0f);
        float fM464f6 = AbstractC0103n.m464f(typedArrayM467i, xmlPullParser, "centerY", AbstractC9375c.f35154K, 0.0f);
        int iM465g = AbstractC0103n.m465g(typedArrayM467i, xmlPullParser, "type", AbstractC9375c.f35152I, 0);
        int iM460b = AbstractC0103n.m460b(typedArrayM467i, xmlPullParser, "startColor", AbstractC9375c.f35150G, 0);
        boolean zM466h = AbstractC0103n.m466h(xmlPullParser, "centerColor");
        int iM460b2 = AbstractC0103n.m460b(typedArrayM467i, xmlPullParser, "centerColor", AbstractC9375c.f35157N, 0);
        int iM460b3 = AbstractC0103n.m460b(typedArrayM467i, xmlPullParser, "endColor", AbstractC9375c.f35151H, 0);
        int iM465g2 = AbstractC0103n.m465g(typedArrayM467i, xmlPullParser, "tileMode", AbstractC9375c.f35156M, 0);
        float fM464f7 = AbstractC0103n.m464f(typedArrayM467i, xmlPullParser, "gradientRadius", AbstractC9375c.f35155L, 0.0f);
        typedArrayM467i.recycle();
        a aVarM424a = m424a(m426c(resources, xmlPullParser, attributeSet, theme), iM460b, iM460b3, zM466h, iM460b2);
        if (iM465g != 1) {
            return iM465g != 2 ? new LinearGradient(fM464f, fM464f2, fM464f3, fM464f4, aVarM424a.f424a, aVarM424a.f425b, m427d(iM465g2)) : new SweepGradient(fM464f5, fM464f6, aVarM424a.f424a, aVarM424a.f425b);
        }
        if (fM464f7 > 0.0f) {
            return new RadialGradient(fM464f5, fM464f6, fM464f7, aVarM424a.f424a, aVarM424a.f425b, m427d(iM465g2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX INFO: renamed from: c */
    private static a m426c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM467i = AbstractC0103n.m467i(resources, theme, attributeSet, AbstractC9375c.f35162S);
                boolean zHasValue = typedArrayM467i.hasValue(AbstractC9375c.f35163T);
                boolean zHasValue2 = typedArrayM467i.hasValue(AbstractC9375c.f35164U);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayM467i.getColor(AbstractC9375c.f35163T, 0);
                float f10 = typedArrayM467i.getFloat(AbstractC9375c.f35164U, 0.0f);
                typedArrayM467i.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static Shader.TileMode m427d(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: renamed from: B.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        final int[] f424a;

        /* JADX INFO: renamed from: b */
        final float[] f425b;

        a(List list, List list2) {
            int size = list.size();
            this.f424a = new int[size];
            this.f425b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f424a[i10] = ((Integer) list.get(i10)).intValue();
                this.f425b[i10] = ((Float) list2.get(i10)).floatValue();
            }
        }

        a(int i10, int i11) {
            this.f424a = new int[]{i10, i11};
            this.f425b = new float[]{0.0f, 1.0f};
        }

        a(int i10, int i11, int i12) {
            this.f424a = new int[]{i10, i11, i12};
            this.f425b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
