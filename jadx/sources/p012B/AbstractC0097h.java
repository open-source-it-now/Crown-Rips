package p012B;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import com.google.firebase.messaging.ServiceStarter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p108J.C1016f;
import p614y.AbstractC9375c;

/* JADX INFO: renamed from: B.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0097h {

    /* JADX INFO: renamed from: B.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static int m413a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: renamed from: B.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
    }

    /* JADX INFO: renamed from: B.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements b {

        /* JADX INFO: renamed from: a */
        private final d[] f413a;

        public c(d[] dVarArr) {
            this.f413a = dVarArr;
        }

        /* JADX INFO: renamed from: a */
        public d[] m414a() {
            return this.f413a;
        }
    }

    /* JADX INFO: renamed from: B.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final String f414a;

        /* JADX INFO: renamed from: b */
        private final int f415b;

        /* JADX INFO: renamed from: c */
        private final boolean f416c;

        /* JADX INFO: renamed from: d */
        private final String f417d;

        /* JADX INFO: renamed from: e */
        private final int f418e;

        /* JADX INFO: renamed from: f */
        private final int f419f;

        public d(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.f414a = str;
            this.f415b = i10;
            this.f416c = z10;
            this.f417d = str2;
            this.f418e = i11;
            this.f419f = i12;
        }

        /* JADX INFO: renamed from: a */
        public int m415a() {
            return this.f419f;
        }

        /* JADX INFO: renamed from: b */
        public int m416b() {
            return this.f418e;
        }

        /* JADX INFO: renamed from: c */
        public String m417c() {
            return this.f417d;
        }

        /* JADX INFO: renamed from: d */
        public int m418d() {
            return this.f415b;
        }

        /* JADX INFO: renamed from: e */
        public boolean m419e() {
            return this.f416c;
        }
    }

    /* JADX INFO: renamed from: B.h$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements b {

        /* JADX INFO: renamed from: a */
        private final List f420a;

        /* JADX INFO: renamed from: b */
        private final int f421b;

        /* JADX INFO: renamed from: c */
        private final int f422c;

        /* JADX INFO: renamed from: d */
        private final String f423d;

        public e(List list, int i10, int i11, String str) {
            this.f420a = list;
            this.f422c = i10;
            this.f421b = i11;
            this.f423d = str;
        }

        /* JADX INFO: renamed from: a */
        public int m420a() {
            return this.f422c;
        }

        /* JADX INFO: renamed from: b */
        public List m421b() {
            return this.f420a;
        }

        /* JADX INFO: renamed from: c */
        public String m422c() {
            return this.f423d;
        }

        /* JADX INFO: renamed from: d */
        public int m423d() {
            return this.f421b;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m404a(TypedArray typedArray, int i10) {
        return a.m413a(typedArray, i10);
    }

    /* JADX INFO: renamed from: b */
    public static b m405b(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m408e(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: c */
    public static List m406c(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (m404a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(m412i(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(m412i(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    private static C1016f m407d(XmlPullParser xmlPullParser, Resources resources, String str, String str2, List list) throws Exception {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC9375c.f35145B);
        try {
            String string = typedArrayObtainAttributes.getString(AbstractC9375c.f35146C);
            String string2 = typedArrayObtainAttributes.getString(AbstractC9375c.f35147D);
            String string3 = typedArrayObtainAttributes.getString(AbstractC9375c.f35148E);
            if (string == null) {
                throw new XmlPullParserException("query attribute must be set in fallback element");
            }
            while (xmlPullParser.next() != 3) {
                m411h(xmlPullParser);
            }
            C1016f c1016f = new C1016f(str, str2, string, list, string2, string3);
            AbstractC0094e.m401a(typedArrayObtainAttributes);
            return c1016f;
        } catch (Throwable th) {
            if (typedArrayObtainAttributes == null) {
                throw th;
            }
            try {
                AbstractC0094e.m401a(typedArrayObtainAttributes);
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static b m408e(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return m409f(xmlPullParser, resources);
        }
        m411h(xmlPullParser);
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static b m409f(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC9375c.f35172h);
        String string = typedArrayObtainAttributes.getString(AbstractC9375c.f35173i);
        String string2 = typedArrayObtainAttributes.getString(AbstractC9375c.f35178n);
        String string3 = typedArrayObtainAttributes.getString(AbstractC9375c.f35179o);
        String string4 = typedArrayObtainAttributes.getString(AbstractC9375c.f35175k);
        int resourceId = typedArrayObtainAttributes.getResourceId(AbstractC9375c.f35174j, 0);
        int integer = typedArrayObtainAttributes.getInteger(AbstractC9375c.f35176l, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(AbstractC9375c.f35177m, ServiceStarter.ERROR_UNKNOWN);
        String string5 = typedArrayObtainAttributes.getString(AbstractC9375c.f35180p);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(m410g(xmlPullParser, resources));
                    } else {
                        m411h(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new c((d[]) arrayList.toArray(new d[0]));
        }
        List listM406c = m406c(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("fallback")) {
                    arrayList2.add(m407d(xmlPullParser, resources, string, string2, listM406c));
                } else {
                    m411h(xmlPullParser);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return new e(arrayList2, integer, integer2, string5);
        }
        if (string3 == null) {
            throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
        }
        arrayList2.add(new C1016f(string, string2, string3, listM406c, null, null));
        if (string4 != null) {
            arrayList2.add(new C1016f(string, string2, string4, listM406c, null, null));
        }
        return new e(arrayList2, integer, integer2, string5);
    }

    /* JADX INFO: renamed from: g */
    private static d m410g(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC9375c.f35181q);
        int i10 = typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(AbstractC9375c.f35190z) ? AbstractC9375c.f35190z : AbstractC9375c.f35183s, 400);
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(typedArrayObtainAttributes.hasValue(AbstractC9375c.f35188x) ? AbstractC9375c.f35188x : AbstractC9375c.f35184t, 0);
        int i11 = typedArrayObtainAttributes.hasValue(AbstractC9375c.f35144A) ? AbstractC9375c.f35144A : AbstractC9375c.f35185u;
        String string = typedArrayObtainAttributes.getString(typedArrayObtainAttributes.hasValue(AbstractC9375c.f35189y) ? AbstractC9375c.f35189y : AbstractC9375c.f35186v);
        int i12 = typedArrayObtainAttributes.getInt(i11, 0);
        int i13 = typedArrayObtainAttributes.hasValue(AbstractC9375c.f35187w) ? AbstractC9375c.f35187w : AbstractC9375c.f35182r;
        int resourceId = typedArrayObtainAttributes.getResourceId(i13, 0);
        String string2 = typedArrayObtainAttributes.getString(i13);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            m411h(xmlPullParser);
        }
        return new d(string2, i10, z10, string, i12, resourceId);
    }

    /* JADX INFO: renamed from: h */
    private static void m411h(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static List m412i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }
}
