package p395g5;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1794j;

/* JADX INFO: renamed from: g5.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6680q {

    /* JADX INFO: renamed from: a */
    final int f26143a;

    /* JADX INFO: renamed from: b */
    final C6675l f26144b;

    /* JADX INFO: renamed from: c */
    final int[][] f26145c;

    /* JADX INFO: renamed from: d */
    final C6675l[] f26146d;

    /* JADX INFO: renamed from: e */
    final C6679p f26147e;

    /* JADX INFO: renamed from: f */
    final C6679p f26148f;

    /* JADX INFO: renamed from: g */
    final C6679p f26149g;

    /* JADX INFO: renamed from: h */
    final C6679p f26150h;

    /* JADX INFO: renamed from: g5.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f26151a;

        /* JADX INFO: renamed from: b */
        private C6675l f26152b;

        /* JADX INFO: renamed from: c */
        private int[][] f26153c;

        /* JADX INFO: renamed from: d */
        private C6675l[] f26154d;

        /* JADX INFO: renamed from: e */
        private C6679p f26155e;

        /* JADX INFO: renamed from: f */
        private C6679p f26156f;

        /* JADX INFO: renamed from: g */
        private C6679p f26157g;

        /* JADX INFO: renamed from: h */
        private C6679p f26158h;

        /* JADX INFO: renamed from: k */
        private boolean m29426k(int i10, int i11) {
            return (i10 | i11) == i10;
        }

        /* JADX INFO: renamed from: l */
        private void m29427l(int i10, int i11) {
            int[][] iArr = new int[i11][];
            System.arraycopy(this.f26153c, 0, iArr, 0, i10);
            this.f26153c = iArr;
            C6675l[] c6675lArr = new C6675l[i11];
            System.arraycopy(this.f26154d, 0, c6675lArr, 0, i10);
            this.f26154d = c6675lArr;
        }

        /* JADX INFO: renamed from: m */
        private void m29428m() {
            this.f26152b = new C6675l();
            this.f26153c = new int[10][];
            this.f26154d = new C6675l[10];
        }

        /* JADX INFO: renamed from: i */
        public b m29429i(int[] iArr, C6675l c6675l) {
            int i10 = this.f26151a;
            if (i10 == 0 || iArr.length == 0) {
                this.f26152b = c6675l;
            }
            if (i10 >= this.f26153c.length) {
                m29427l(i10, i10 + 10);
            }
            int[][] iArr2 = this.f26153c;
            int i11 = this.f26151a;
            iArr2[i11] = iArr;
            this.f26154d[i11] = c6675l;
            this.f26151a = i11 + 1;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public C6680q m29430j() {
            if (this.f26151a == 0) {
                return null;
            }
            return new C6680q(this);
        }

        /* JADX INFO: renamed from: n */
        public b m29431n(C6679p c6679p, int i10) {
            if (m29426k(i10, 1)) {
                this.f26155e = c6679p;
            }
            if (m29426k(i10, 2)) {
                this.f26156f = c6679p;
            }
            if (m29426k(i10, 4)) {
                this.f26157g = c6679p;
            }
            if (m29426k(i10, 8)) {
                this.f26158h = c6679p;
            }
            return this;
        }

        public b(C6680q c6680q) {
            int i10 = c6680q.f26143a;
            this.f26151a = i10;
            this.f26152b = c6680q.f26144b;
            int[][] iArr = c6680q.f26145c;
            int[][] iArr2 = new int[iArr.length][];
            this.f26153c = iArr2;
            this.f26154d = new C6675l[c6680q.f26146d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(c6680q.f26146d, 0, this.f26154d, 0, this.f26151a);
            this.f26155e = c6680q.f26147e;
            this.f26156f = c6680q.f26148f;
            this.f26157g = c6680q.f26149g;
            this.f26158h = c6680q.f26150h;
        }

        public b(C6675l c6675l) {
            m29428m();
            m29429i(StateSet.WILD_CARD, c6675l);
        }

        private b(Context context, int i10) {
            int next;
            m29428m();
            try {
                XmlResourceParser xml = context.getResources().getXml(i10);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            C6680q.m29412g(this, context, xml, attributeSetAsAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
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
                m29428m();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C6680q m29410b(Context context, TypedArray typedArray, int i10) {
        int resourceId = typedArray.getResourceId(i10, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new b(context, resourceId).m29430j();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private int m29411e(int[] iArr) {
        int[][] iArr2 = this.f26145c;
        for (int i10 = 0; i10 < this.f26143a; i10++) {
            if (StateSet.stateSetMatches(iArr2[i10], iArr)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m29412g(b bVar, Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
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
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, AbstractC1794j.f6168J2) : theme.obtainStyledAttributes(attributeSet, AbstractC1794j.f6168J2, 0, 0);
                C6675l c6675lM29325m = C6675l.m29279b(context, typedArrayObtainAttributes.getResourceId(AbstractC1794j.f6174K2, 0), typedArrayObtainAttributes.getResourceId(AbstractC1794j.f6180L2, 0)).m29325m();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i10 = 0;
                for (int i11 = 0; i11 < attributeCount; i11++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i11);
                    if (attributeNameResource != AbstractC1785a.f5901E && attributeNameResource != AbstractC1785a.f5902F) {
                        int i12 = i10 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i11, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i10] = attributeNameResource;
                        i10 = i12;
                    }
                }
                bVar.m29429i(StateSet.trimStateSet(iArr, i10), c6675lM29325m);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m29413h(int i10) {
        int i11 = i10 & 5;
        return ((i10 & 10) >> 1) | (i11 << 1);
    }

    /* JADX INFO: renamed from: c */
    public C6675l m29414c(boolean z10) {
        if (!z10 || (this.f26147e == null && this.f26148f == null && this.f26149g == null && this.f26150h == null)) {
            return this.f26144b;
        }
        C6675l.b bVarM29300w = this.f26144b.m29300w();
        C6679p c6679p = this.f26147e;
        if (c6679p != null) {
            bVarM29300w.m29320D(c6679p.m29407e());
        }
        C6679p c6679p2 = this.f26148f;
        if (c6679p2 != null) {
            bVarM29300w.m29324H(c6679p2.m29407e());
        }
        C6679p c6679p3 = this.f26149g;
        if (c6679p3 != null) {
            bVarM29300w.m29333v(c6679p3.m29407e());
        }
        C6679p c6679p4 = this.f26150h;
        if (c6679p4 != null) {
            bVarM29300w.m29337z(c6679p4.m29407e());
        }
        return bVarM29300w.m29325m();
    }

    /* JADX INFO: renamed from: d */
    protected C6675l m29415d(int[] iArr) {
        int iM29411e = m29411e(iArr);
        if (iM29411e < 0) {
            iM29411e = m29411e(StateSet.WILD_CARD);
        }
        if (this.f26147e == null && this.f26148f == null && this.f26149g == null && this.f26150h == null) {
            return this.f26146d[iM29411e];
        }
        C6675l.b bVarM29300w = this.f26146d[iM29411e].m29300w();
        C6679p c6679p = this.f26147e;
        if (c6679p != null) {
            bVarM29300w.m29320D(c6679p.m29406d(iArr));
        }
        C6679p c6679p2 = this.f26148f;
        if (c6679p2 != null) {
            bVarM29300w.m29324H(c6679p2.m29406d(iArr));
        }
        C6679p c6679p3 = this.f26149g;
        if (c6679p3 != null) {
            bVarM29300w.m29333v(c6679p3.m29406d(iArr));
        }
        C6679p c6679p4 = this.f26150h;
        if (c6679p4 != null) {
            bVarM29300w.m29337z(c6679p4.m29406d(iArr));
        }
        return bVarM29300w.m29325m();
    }

    /* JADX INFO: renamed from: f */
    public boolean m29416f() {
        C6679p c6679p;
        C6679p c6679p2;
        C6679p c6679p3;
        C6679p c6679p4;
        return this.f26143a > 1 || ((c6679p = this.f26147e) != null && c6679p.m29408h()) || (((c6679p2 = this.f26148f) != null && c6679p2.m29408h()) || (((c6679p3 = this.f26149g) != null && c6679p3.m29408h()) || ((c6679p4 = this.f26150h) != null && c6679p4.m29408h())));
    }

    /* JADX INFO: renamed from: i */
    public b m29417i() {
        return new b(this);
    }

    private C6680q(b bVar) {
        this.f26143a = bVar.f26151a;
        this.f26144b = bVar.f26152b;
        this.f26145c = bVar.f26153c;
        this.f26146d = bVar.f26154d;
        this.f26147e = bVar.f26155e;
        this.f26148f = bVar.f26156f;
        this.f26149g = bVar.f26157g;
        this.f26150h = bVar.f26158h;
    }
}
