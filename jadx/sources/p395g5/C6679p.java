package p395g5;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1794j;

/* JADX INFO: renamed from: g5.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6679p {

    /* JADX INFO: renamed from: a */
    int f26139a;

    /* JADX INFO: renamed from: b */
    private InterfaceC6667d f26140b;

    /* JADX INFO: renamed from: c */
    int[][] f26141c = new int[10][];

    /* JADX INFO: renamed from: d */
    InterfaceC6667d[] f26142d = new InterfaceC6667d[10];

    /* JADX INFO: renamed from: a */
    private void m29400a(int[] iArr, InterfaceC6667d interfaceC6667d) {
        int i10 = this.f26139a;
        if (i10 == 0 || iArr.length == 0) {
            this.f26140b = interfaceC6667d;
        }
        if (i10 >= this.f26141c.length) {
            m29403f(i10, i10 + 10);
        }
        int[][] iArr2 = this.f26141c;
        int i11 = this.f26139a;
        iArr2[i11] = iArr;
        this.f26142d[i11] = interfaceC6667d;
        this.f26139a = i11 + 1;
    }

    /* JADX INFO: renamed from: b */
    public static C6679p m29401b(Context context, TypedArray typedArray, int i10, InterfaceC6667d interfaceC6667d) {
        int next;
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId == 0) {
            return m29402c(C6675l.m29285m(typedArray, i10, interfaceC6667d));
        }
        if (!context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return m29402c(C6675l.m29285m(typedArray, i10, interfaceC6667d));
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                C6679p c6679p = new C6679p();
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
                    c6679p.m29405i(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return c6679p;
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
            return m29402c(interfaceC6667d);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C6679p m29402c(InterfaceC6667d interfaceC6667d) {
        C6679p c6679p = new C6679p();
        c6679p.m29400a(StateSet.WILD_CARD, interfaceC6667d);
        return c6679p;
    }

    /* JADX INFO: renamed from: f */
    private void m29403f(int i10, int i11) {
        int[][] iArr = new int[i11][];
        System.arraycopy(this.f26141c, 0, iArr, 0, i10);
        this.f26141c = iArr;
        InterfaceC6667d[] interfaceC6667dArr = new InterfaceC6667d[i11];
        System.arraycopy(this.f26142d, 0, interfaceC6667dArr, 0, i10);
        this.f26142d = interfaceC6667dArr;
    }

    /* JADX INFO: renamed from: g */
    private int m29404g(int[] iArr) {
        int[][] iArr2 = this.f26141c;
        for (int i10 = 0; i10 < this.f26139a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i */
    private void m29405i(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC1794j.f6404t3) : theme.obtainStyledAttributes(attributeSet, AbstractC1794j.f6404t3, 0, 0);
                InterfaceC6667d interfaceC6667dM29285m = C6675l.m29285m(typedArrayObtainAttributes, AbstractC1794j.f6446z3, new C6664a(0.0f));
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != AbstractC1785a.f5914f) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                m29400a(StateSet.trimStateSet(iArr, i10), interfaceC6667dM29285m);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC6667d m29406d(int[] iArr) {
        int iM29404g = m29404g(iArr);
        if (iM29404g < 0) {
            iM29404g = m29404g(StateSet.WILD_CARD);
        }
        return iM29404g < 0 ? this.f26140b : this.f26142d[iM29404g];
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC6667d m29407e() {
        return this.f26140b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m29408h() {
        return this.f26139a > 1;
    }
}
