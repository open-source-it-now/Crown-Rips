package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p610x8.InterfaceC9337a;
import p610x8.InterfaceC9338b;
import p610x8.InterfaceC9339c;
import p610x8.InterfaceC9340d;
import p610x8.InterfaceC9341e;
import p610x8.InterfaceC9342f;
import p610x8.InterfaceC9343g;
import p610x8.InterfaceC9344h;
import p610x8.InterfaceC9345i;
import p610x8.InterfaceC9346j;
import p610x8.InterfaceC9347k;
import p610x8.InterfaceC9348l;
import p610x8.InterfaceC9349m;
import p610x8.InterfaceC9350n;
import p610x8.InterfaceC9351o;
import p610x8.InterfaceC9352p;
import p610x8.InterfaceC9353q;
import p610x8.InterfaceC9354r;
import p610x8.InterfaceC9355s;
import p610x8.InterfaceC9356t;
import p623y8.InterfaceC9409a;
import p623y8.InterfaceC9410b;
import p623y8.InterfaceC9411c;
import p623y8.InterfaceC9412d;
import p623y8.InterfaceC9413e;
import p623y8.InterfaceC9414f;

/* JADX INFO: renamed from: kotlin.jvm.internal.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8015K {
    /* JADX INFO: renamed from: a */
    public static Collection m34636a(Object obj) {
        if ((obj instanceof InterfaceC9409a) && !(obj instanceof InterfaceC9410b)) {
            m34652q(obj, "kotlin.collections.MutableCollection");
        }
        return m34642g(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Iterable m34637b(Object obj) {
        if ((obj instanceof InterfaceC9409a) && !(obj instanceof InterfaceC9411c)) {
            m34652q(obj, "kotlin.collections.MutableIterable");
        }
        return m34643h(obj);
    }

    /* JADX INFO: renamed from: c */
    public static List m34638c(Object obj) {
        if ((obj instanceof InterfaceC9409a) && !(obj instanceof InterfaceC9412d)) {
            m34652q(obj, "kotlin.collections.MutableList");
        }
        return m34644i(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Map m34639d(Object obj) {
        if ((obj instanceof InterfaceC9409a) && !(obj instanceof InterfaceC9413e)) {
            m34652q(obj, "kotlin.collections.MutableMap");
        }
        return m34645j(obj);
    }

    /* JADX INFO: renamed from: e */
    public static Set m34640e(Object obj) {
        if ((obj instanceof InterfaceC9409a) && !(obj instanceof InterfaceC9414f)) {
            m34652q(obj, "kotlin.collections.MutableSet");
        }
        return m34646k(obj);
    }

    /* JADX INFO: renamed from: f */
    public static Object m34641f(Object obj, int i10) {
        if (obj != null && !m34648m(obj, i10)) {
            m34652q(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static Collection m34642g(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw m34651p(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Iterable m34643h(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw m34651p(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static List m34644i(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw m34651p(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static Map m34645j(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw m34651p(e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public static Set m34646k(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            throw m34651p(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m34647l(Object obj) {
        if (obj instanceof InterfaceC8027i) {
            return ((InterfaceC8027i) obj).getArity();
        }
        if (obj instanceof Function0) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof InterfaceC9350n) {
            return 3;
        }
        if (obj instanceof InterfaceC9351o) {
            return 4;
        }
        if (obj instanceof InterfaceC9352p) {
            return 5;
        }
        if (obj instanceof InterfaceC9353q) {
            return 6;
        }
        if (obj instanceof InterfaceC9354r) {
            return 7;
        }
        if (obj instanceof InterfaceC9355s) {
            return 8;
        }
        if (obj instanceof InterfaceC9356t) {
            return 9;
        }
        if (obj instanceof InterfaceC9337a) {
            return 10;
        }
        if (obj instanceof InterfaceC9338b) {
            return 11;
        }
        if (obj instanceof InterfaceC9339c) {
            return 12;
        }
        if (obj instanceof InterfaceC9340d) {
            return 13;
        }
        if (obj instanceof InterfaceC9341e) {
            return 14;
        }
        if (obj instanceof InterfaceC9342f) {
            return 15;
        }
        if (obj instanceof InterfaceC9343g) {
            return 16;
        }
        if (obj instanceof InterfaceC9344h) {
            return 17;
        }
        if (obj instanceof InterfaceC9345i) {
            return 18;
        }
        if (obj instanceof InterfaceC9346j) {
            return 19;
        }
        if (obj instanceof InterfaceC9347k) {
            return 20;
        }
        if (obj instanceof InterfaceC9348l) {
            return 21;
        }
        return obj instanceof InterfaceC9349m ? 22 : -1;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m34648m(Object obj, int i10) {
        return (obj instanceof Function) && m34647l(obj) == i10;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m34649n(Object obj) {
        if (obj instanceof Map) {
            return !(obj instanceof InterfaceC9409a) || (obj instanceof InterfaceC9413e);
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    private static Throwable m34650o(Throwable th) {
        return Intrinsics.m34627l(th, C8015K.class.getName());
    }

    /* JADX INFO: renamed from: p */
    public static ClassCastException m34651p(ClassCastException classCastException) {
        throw ((ClassCastException) m34650o(classCastException));
    }

    /* JADX INFO: renamed from: q */
    public static void m34652q(Object obj, String str) {
        m34653r((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* JADX INFO: renamed from: r */
    public static void m34653r(String str) {
        throw m34651p(new ClassCastException(str));
    }
}
