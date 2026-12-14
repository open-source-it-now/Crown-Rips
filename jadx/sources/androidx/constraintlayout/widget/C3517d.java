package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3517d {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f13214a;

    /* JADX INFO: renamed from: b */
    int f13215b = -1;

    /* JADX INFO: renamed from: c */
    int f13216c = -1;

    /* JADX INFO: renamed from: d */
    private SparseArray f13217d = new SparseArray();

    /* JADX INFO: renamed from: e */
    private SparseArray f13218e = new SparseArray();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        int f13219a;

        /* JADX INFO: renamed from: b */
        ArrayList f13220b = new ArrayList();

        /* JADX INFO: renamed from: c */
        int f13221c;

        /* JADX INFO: renamed from: d */
        C3518e f13222d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.f13221c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC3522i.f13606c7);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3522i.f13615d7) {
                    this.f13219a = typedArrayObtainStyledAttributes.getResourceId(index, this.f13219a);
                } else if (index == AbstractC3522i.f13624e7) {
                    this.f13221c = typedArrayObtainStyledAttributes.getResourceId(index, this.f13221c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f13221c);
                    context.getResources().getResourceName(this.f13221c);
                    if ("layout".equals(resourceTypeName)) {
                        C3518e c3518e = new C3518e();
                        this.f13222d = c3518e;
                        c3518e.m14308e(context, this.f13221c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: a */
        void m14294a(b bVar) {
            this.f13220b.add(bVar);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {

        /* JADX INFO: renamed from: a */
        float f13223a;

        /* JADX INFO: renamed from: b */
        float f13224b;

        /* JADX INFO: renamed from: c */
        float f13225c;

        /* JADX INFO: renamed from: d */
        float f13226d;

        /* JADX INFO: renamed from: e */
        int f13227e;

        /* JADX INFO: renamed from: f */
        C3518e f13228f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.f13223a = Float.NaN;
            this.f13224b = Float.NaN;
            this.f13225c = Float.NaN;
            this.f13226d = Float.NaN;
            this.f13227e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), AbstractC3522i.f13369A7);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3522i.f13378B7) {
                    this.f13227e = typedArrayObtainStyledAttributes.getResourceId(index, this.f13227e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f13227e);
                    context.getResources().getResourceName(this.f13227e);
                    if ("layout".equals(resourceTypeName)) {
                        C3518e c3518e = new C3518e();
                        this.f13228f = c3518e;
                        c3518e.m14308e(context, this.f13227e);
                    }
                } else if (index == AbstractC3522i.f13387C7) {
                    this.f13226d = typedArrayObtainStyledAttributes.getDimension(index, this.f13226d);
                } else if (index == AbstractC3522i.f13396D7) {
                    this.f13224b = typedArrayObtainStyledAttributes.getDimension(index, this.f13224b);
                } else if (index == AbstractC3522i.f13405E7) {
                    this.f13225c = typedArrayObtainStyledAttributes.getDimension(index, this.f13225c);
                } else if (index == AbstractC3522i.f13414F7) {
                    this.f13223a = typedArrayObtainStyledAttributes.getDimension(index, this.f13223a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    C3517d(Context context, ConstraintLayout constraintLayout, int i10) {
        this.f13214a = constraintLayout;
        m14291a(context, i10);
    }

    /* JADX INFO: renamed from: a */
    private void m14291a(Context context, int i10) {
        String str;
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                m14292b(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xml);
                                this.f13217d.put(aVar.f13219a, aVar);
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xml);
                                if (aVar != null) {
                                    aVar.m14294a(bVar);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m14292b(Context context, XmlPullParser xmlPullParser) {
        C3518e c3518e = new C3518e();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                c3518e.m14312l(context, xmlPullParser);
                this.f13218e.put(identifier, c3518e);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m14293c(AbstractC3519f abstractC3519f) {
    }
}
