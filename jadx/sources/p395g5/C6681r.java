package p395g5;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1794j;

/* JADX INFO: renamed from: g5.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6681r {

    /* JADX INFO: renamed from: a */
    int f26159a;

    /* JADX INFO: renamed from: b */
    private a f26160b;

    /* JADX INFO: renamed from: c */
    int[][] f26161c = new int[10][];

    /* JADX INFO: renamed from: d */
    a[] f26162d = new a[10];

    /* JADX INFO: renamed from: g5.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public b f26163a;

        a(b bVar) {
            this.f26163a = bVar;
        }
    }

    /* JADX INFO: renamed from: g5.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        c f26164a;

        /* JADX INFO: renamed from: b */
        float f26165b;

        b(c cVar, float f10) {
            this.f26164a = cVar;
            this.f26165b = f10;
        }

        /* JADX INFO: renamed from: a */
        public int m29440a(int i10) {
            float f10;
            c cVar = this.f26164a;
            if (cVar == c.PERCENT) {
                f10 = this.f26165b * i10;
            } else {
                if (cVar != c.PIXELS) {
                    return 0;
                }
                f10 = this.f26165b;
            }
            return (int) f10;
        }
    }

    /* JADX INFO: renamed from: g5.r$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        PERCENT,
        PIXELS
    }

    /* JADX INFO: renamed from: a */
    private void m29432a(int[] iArr, a aVar) {
        int i10 = this.f26159a;
        if (i10 == 0 || iArr.length == 0) {
            this.f26160b = aVar;
        }
        if (i10 >= this.f26161c.length) {
            m29435f(i10, i10 + 10);
        }
        int[][] iArr2 = this.f26161c;
        int i11 = this.f26159a;
        iArr2[i11] = iArr;
        this.f26162d[i11] = aVar;
        this.f26159a = i11 + 1;
    }

    /* JADX INFO: renamed from: b */
    public static C6681r m29433b(Context context, TypedArray typedArray, int i10) {
        int next;
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId == 0 || !context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return null;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                C6681r c6681r = new C6681r();
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    c6681r.m29437h(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return c6681r;
            } catch (Throwable th) {
                if (xml != null) {
                    try {
                        xml.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private b m29434d(TypedArray typedArray, int i10, b bVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i10);
        if (typedValuePeekValue != null) {
            int i11 = typedValuePeekValue.type;
            if (i11 == 5) {
                return new b(c.PIXELS, TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i11 == 6) {
                return new b(c.PERCENT, typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: f */
    private void m29435f(int i10, int i11) {
        int[][] iArr = new int[i11][];
        System.arraycopy(this.f26161c, 0, iArr, 0, i10);
        this.f26161c = iArr;
        a[] aVarArr = new a[i11];
        System.arraycopy(this.f26162d, 0, aVarArr, 0, i10);
        this.f26162d = aVarArr;
    }

    /* JADX INFO: renamed from: g */
    private int m29436g(int[] iArr) {
        int[][] iArr2 = this.f26161c;
        for (int i10 = 0; i10 < this.f26159a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    private void m29437h(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC1794j.f6259Y3) : theme.obtainStyledAttributes(attributeSet, AbstractC1794j.f6259Y3, 0, 0);
                b bVarM29434d = m29434d(typedArrayObtainAttributes, AbstractC1794j.f6265Z3, null);
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != AbstractC1785a.f5908L) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                m29432a(StateSet.trimStateSet(iArr, i10), new a(bVarM29434d));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public int m29438c(int i10) {
        float fMax;
        int i11 = -i10;
        for (int i12 = 0; i12 < this.f26159a; i12++) {
            b bVar = this.f26162d[i12].f26163a;
            c cVar = bVar.f26164a;
            if (cVar == c.PIXELS) {
                fMax = Math.max(i11, bVar.f26165b);
            } else {
                if (cVar == c.PERCENT) {
                    fMax = Math.max(i11, i10 * bVar.f26165b);
                }
            }
            i11 = (int) fMax;
        }
        return i11;
    }

    /* JADX INFO: renamed from: e */
    public a m29439e(int[] iArr) {
        int iM29436g = m29436g(iArr);
        if (iM29436g < 0) {
            iM29436g = m29436g(StateSet.WILD_CARD);
        }
        return iM29436g < 0 ? this.f26160b : this.f26162d[iM29436g];
    }
}
