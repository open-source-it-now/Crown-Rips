package p436j9;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.text.StringsKt;
import p410h9.InterfaceC6769d;
import p423i9.AbstractC6878a;
import p462l8.C8206k;

/* JADX INFO: renamed from: j9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7800f implements InterfaceC6769d {

    /* JADX INFO: renamed from: d */
    public static final a f30160d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final String f30161e;

    /* JADX INFO: renamed from: f */
    private static final List f30162f;

    /* JADX INFO: renamed from: g */
    private static final Map f30163g;

    /* JADX INFO: renamed from: a */
    private final String[] f30164a;

    /* JADX INFO: renamed from: b */
    private final Set f30165b;

    /* JADX INFO: renamed from: c */
    private final List f30166c;

    /* JADX INFO: renamed from: j9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: j9.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30167a;

        static {
            int[] iArr = new int[AbstractC6878a.e.c.EnumC9615c.values().length];
            try {
                iArr[AbstractC6878a.e.c.EnumC9615c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC6878a.e.c.EnumC9615c.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC6878a.e.c.EnumC9615c.DESC_TO_CLASS_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30167a = iArr;
        }
    }

    static {
        String strS0 = CollectionsKt.m34297s0(CollectionsKt.m34530p('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        f30161e = strS0;
        List listP = CollectionsKt.m34530p(strS0 + "/Any", strS0 + "/Nothing", strS0 + "/Unit", strS0 + "/Throwable", strS0 + "/Number", strS0 + "/Byte", strS0 + "/Double", strS0 + "/Float", strS0 + "/Int", strS0 + "/Long", strS0 + "/Short", strS0 + "/Boolean", strS0 + "/Char", strS0 + "/CharSequence", strS0 + "/String", strS0 + "/Comparable", strS0 + "/Enum", strS0 + "/Array", strS0 + "/ByteArray", strS0 + "/DoubleArray", strS0 + "/FloatArray", strS0 + "/IntArray", strS0 + "/LongArray", strS0 + "/ShortArray", strS0 + "/BooleanArray", strS0 + "/CharArray", strS0 + "/Cloneable", strS0 + "/Annotation", strS0 + "/collections/Iterable", strS0 + "/collections/MutableIterable", strS0 + "/collections/Collection", strS0 + "/collections/MutableCollection", strS0 + "/collections/List", strS0 + "/collections/MutableList", strS0 + "/collections/Set", strS0 + "/collections/MutableSet", strS0 + "/collections/Map", strS0 + "/collections/MutableMap", strS0 + "/collections/Map.Entry", strS0 + "/collections/MutableMap.MutableEntry", strS0 + "/collections/Iterator", strS0 + "/collections/MutableIterator", strS0 + "/collections/ListIterator", strS0 + "/collections/MutableListIterator");
        f30162f = listP;
        Iterable<IndexedValue> iterableB1 = CollectionsKt.m34278b1(listP);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(iterableB1, 10)), 16));
        for (IndexedValue indexedValue : iterableB1) {
            linkedHashMap.put((String) indexedValue.m34323d(), Integer.valueOf(indexedValue.m34322c()));
        }
        f30163g = linkedHashMap;
    }

    public AbstractC7800f(String[] strings, Set localNameIndices, List records) {
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(localNameIndices, "localNameIndices");
        Intrinsics.checkNotNullParameter(records, "records");
        this.f30164a = strings;
        this.f30165b = localNameIndices;
        this.f30166c = records;
    }

    @Override // p410h9.InterfaceC6769d
    /* JADX INFO: renamed from: a */
    public String mo29643a(int i10) {
        return getString(i10);
    }

    @Override // p410h9.InterfaceC6769d
    /* JADX INFO: renamed from: b */
    public boolean mo29644b(int i10) {
        return this.f30165b.contains(Integer.valueOf(i10));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    @Override // p410h9.InterfaceC6769d
    public String getString(int i10) {
        String strSubstring;
        AbstractC6878a.e.c cVar = (AbstractC6878a.e.c) this.f30166c.get(i10);
        if (cVar.m30118Q()) {
            strSubstring = cVar.m30111J();
        } else if (cVar.m30116O()) {
            List list = f30162f;
            int size = list.size();
            int iM30107F = cVar.m30107F();
            if (iM30107F < 0 || iM30107F >= size) {
                strSubstring = this.f30164a[i10];
            } else {
                strSubstring = (String) list.get(cVar.m30107F());
            }
        } else {
            strSubstring = this.f30164a[i10];
        }
        if (cVar.m30113L() >= 2) {
            List listM30114M = cVar.m30114M();
            Intrinsics.m34619d(listM30114M);
            Integer num = (Integer) listM30114M.get(0);
            Integer num2 = (Integer) listM30114M.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strSubstring.length()) {
                Intrinsics.m34619d(strSubstring);
                Intrinsics.m34619d(num);
                int iIntValue = num.intValue();
                Intrinsics.m34619d(num2);
                strSubstring = strSubstring.substring(iIntValue, num2.intValue());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
        }
        String strD = strSubstring;
        if (cVar.m30109H() >= 2) {
            List listM30110I = cVar.m30110I();
            Intrinsics.m34619d(listM30110I);
            Integer num3 = (Integer) listM30110I.get(0);
            Integer num4 = (Integer) listM30110I.get(1);
            Intrinsics.m34619d(strD);
            strD = StringsKt.m35008D(strD, (char) num3.intValue(), (char) num4.intValue(), false, 4, null);
        }
        String strD2 = strD;
        AbstractC6878a.e.c.EnumC9615c enumC9615cM30106E = cVar.m30106E();
        if (enumC9615cM30106E == null) {
            enumC9615cM30106E = AbstractC6878a.e.c.EnumC9615c.NONE;
        }
        int i11 = b.f30167a[enumC9615cM30106E.ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                Intrinsics.m34619d(strD2);
                strD2 = StringsKt.m35008D(strD2, '$', '.', false, 4, null);
            } else {
                if (i11 != 3) {
                    throw new C8206k();
                }
                if (strD2.length() >= 2) {
                    Intrinsics.m34619d(strD2);
                    strD2 = strD2.substring(1, strD2.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strD2, "substring(...)");
                }
                String str = strD2;
                Intrinsics.m34619d(str);
                strD2 = StringsKt.m35008D(str, '$', '.', false, 4, null);
            }
        }
        Intrinsics.m34619d(strD2);
        return strD2;
    }
}
