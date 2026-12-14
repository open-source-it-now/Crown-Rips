package p436j9;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p536r8.AbstractC8891c;

/* JADX INFO: renamed from: j9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7796b {

    /* JADX INFO: renamed from: a */
    public static final C7796b f30148a = new C7796b();

    /* JADX INFO: renamed from: b */
    private static final String f30149b = CollectionsKt.m34297s0(CollectionsKt.m34530p('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);

    /* JADX INFO: renamed from: c */
    private static final Map f30150c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listP = CollectionsKt.m34530p("Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D");
        int iM38021c = AbstractC8891c.m38021c(0, listP.size() - 1, 2);
        if (iM38021c >= 0) {
            int i10 = 0;
            while (true) {
                StringBuilder sb2 = new StringBuilder();
                String str = f30149b;
                sb2.append(str);
                sb2.append('/');
                sb2.append((String) listP.get(i10));
                int i11 = i10 + 1;
                linkedHashMap.put(sb2.toString(), listP.get(i11));
                linkedHashMap.put(str + '/' + ((String) listP.get(i10)) + "Array", '[' + ((String) listP.get(i11)));
                if (i10 == iM38021c) {
                    break;
                } else {
                    i10 += 2;
                }
            }
        }
        linkedHashMap.put(f30149b + "/Unit", "V");
        m33905a(linkedHashMap, "Any", "java/lang/Object");
        m33905a(linkedHashMap, "Nothing", "java/lang/Void");
        m33905a(linkedHashMap, "Annotation", "java/lang/annotation/Annotation");
        for (String str2 : CollectionsKt.m34530p("String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum")) {
            m33905a(linkedHashMap, str2, "java/lang/" + str2);
        }
        for (String str3 : CollectionsKt.m34530p("Iterator", "Collection", "List", "Set", "Map", "ListIterator")) {
            m33905a(linkedHashMap, "collections/" + str3, "java/util/" + str3);
            m33905a(linkedHashMap, "collections/Mutable" + str3, "java/util/" + str3);
        }
        m33905a(linkedHashMap, "collections/Iterable", "java/lang/Iterable");
        m33905a(linkedHashMap, "collections/MutableIterable", "java/lang/Iterable");
        m33905a(linkedHashMap, "collections/Map.Entry", "java/util/Map$Entry");
        m33905a(linkedHashMap, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");
        for (int i12 = 0; i12 < 23; i12++) {
            StringBuilder sb3 = new StringBuilder();
            String str4 = f30149b;
            sb3.append(str4);
            sb3.append("/jvm/functions/Function");
            sb3.append(i12);
            m33905a(linkedHashMap, "Function" + i12, sb3.toString());
            m33905a(linkedHashMap, "reflect/KFunction" + i12, str4 + "/reflect/KFunction");
        }
        for (String str5 : CollectionsKt.m34530p("Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum")) {
            m33905a(linkedHashMap, str5 + ".Companion", f30149b + "/jvm/internal/" + str5 + "CompanionObject");
        }
        f30150c = linkedHashMap;
    }

    private C7796b() {
    }

    /* JADX INFO: renamed from: a */
    private static final void m33905a(Map map, String str, String str2) {
        map.put(f30149b + '/' + str, 'L' + str2 + ';');
    }

    /* JADX INFO: renamed from: b */
    public static final String m33906b(String classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        String str = (String) f30150c.get(classId);
        if (str != null) {
            return str;
        }
        return 'L' + StringsKt.m35008D(classId, '.', '$', false, 4, null) + ';';
    }
}
