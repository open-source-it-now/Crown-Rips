package p359d9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d9.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6052F {

    /* JADX INFO: renamed from: a */
    public static final C6052F f22910a = new C6052F();

    private C6052F() {
    }

    /* JADX INFO: renamed from: c */
    private final String m25634c(String str) {
        if (str.length() <= 1) {
            return str;
        }
        return 'L' + str + ';';
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final CharSequence m25635l(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f22910a.m25634c(it);
    }

    /* JADX INFO: renamed from: b */
    public final String[] m25636b(String... signatures) {
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        ArrayList arrayList = new ArrayList(signatures.length);
        for (String str : signatures) {
            arrayList.add("<init>(" + str + ")V");
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: d */
    public final Set m25637d(String internalName, String... signatures) {
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : signatures) {
            linkedHashSet.add(internalName + '.' + str);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public final Set m25638e(String name, String... signatures) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        return m25637d(m25641h(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: f */
    public final Set m25639f(String name, String... signatures) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signatures, "signatures");
        return m25637d(m25642i(name), (String[]) Arrays.copyOf(signatures, signatures.length));
    }

    /* JADX INFO: renamed from: g */
    public final String m25640g(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/util/function/" + name;
    }

    /* JADX INFO: renamed from: h */
    public final String m25641h(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/lang/" + name;
    }

    /* JADX INFO: renamed from: i */
    public final String m25642i(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/util/" + name;
    }

    /* JADX INFO: renamed from: j */
    public final String m25643j(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return "java/util/concurrent/atomic/" + name;
    }

    /* JADX INFO: renamed from: k */
    public final String m25644k(String name, List parameters, String ret) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(ret, "ret");
        return name + '(' + CollectionsKt.m34297s0(parameters, "", null, null, 0, null, C6051E.f22909a, 30, null) + ')' + m25634c(ret);
    }

    /* JADX INFO: renamed from: m */
    public final String m25645m(String internalName, String jvmDescriptor) {
        Intrinsics.checkNotNullParameter(internalName, "internalName");
        Intrinsics.checkNotNullParameter(jvmDescriptor, "jvmDescriptor");
        return internalName + '.' + jvmDescriptor;
    }
}
