package p449k9;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p462l8.C8206k;

/* JADX INFO: renamed from: k9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7921e {

    /* JADX INFO: renamed from: k9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30510a;

        static {
            int[] iArr = new int[EnumC7927k.values().length];
            try {
                iArr[EnumC7927k.BEGINNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7927k.AFTER_DOT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7927k.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30510a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m34171a(C7919c c7919c, Map values) {
        Object next;
        Intrinsics.checkNotNullParameter(c7919c, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : values.entrySet()) {
            C7919c c7919c2 = (C7919c) entry.getKey();
            if (Intrinsics.m34617b(c7919c, c7919c2) || m34172b(c7919c, c7919c2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = m34177g((C7919c) ((Map.Entry) next).getKey(), c7919c).m34147a().length();
                do {
                    Object next2 = it.next();
                    int length2 = m34177g((C7919c) ((Map.Entry) next2).getKey(), c7919c).m34147a().length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return entry2.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m34172b(C7919c c7919c, C7919c packageName) {
        Intrinsics.checkNotNullParameter(c7919c, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return Intrinsics.m34617b(m34176f(c7919c), packageName);
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m34173c(String str, String str2) {
        return StringsKt.m35015K(str, str2, false, 2, null) && str.charAt(str2.length()) == '.';
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m34174d(C7919c c7919c, C7919c packageName) {
        Intrinsics.checkNotNullParameter(c7919c, "<this>");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (Intrinsics.m34617b(c7919c, packageName) || packageName.m34149c()) {
            return true;
        }
        return m34173c(c7919c.m34147a(), packageName.m34147a());
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m34175e(String str) {
        if (str == null) {
            return false;
        }
        EnumC7927k enumC7927k = EnumC7927k.BEGINNING;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            int i11 = a.f30510a[enumC7927k.ordinal()];
            if (i11 == 1 || i11 == 2) {
                if (!Character.isJavaIdentifierStart(cCharAt)) {
                    return false;
                }
                enumC7927k = EnumC7927k.MIDDLE;
            } else {
                if (i11 != 3) {
                    throw new C8206k();
                }
                if (cCharAt == '.') {
                    enumC7927k = EnumC7927k.AFTER_DOT;
                } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                    return false;
                }
            }
        }
        return enumC7927k != EnumC7927k.AFTER_DOT;
    }

    /* JADX INFO: renamed from: f */
    public static final C7919c m34176f(C7919c c7919c) {
        Intrinsics.checkNotNullParameter(c7919c, "<this>");
        if (c7919c.m34149c()) {
            return null;
        }
        return c7919c.m34150d();
    }

    /* JADX INFO: renamed from: g */
    public static final C7919c m34177g(C7919c c7919c, C7919c prefix) {
        Intrinsics.checkNotNullParameter(c7919c, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!m34174d(c7919c, prefix) || prefix.m34149c()) {
            return c7919c;
        }
        if (Intrinsics.m34617b(c7919c, prefix)) {
            return C7919c.f30500d;
        }
        String strSubstring = c7919c.m34147a().substring(prefix.m34147a().length() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return new C7919c(strSubstring);
    }
}
