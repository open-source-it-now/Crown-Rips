package kotlin.jvm.internal;

import java.util.List;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8066f;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8069i;
import kotlin.reflect.InterfaceC8072l;
import kotlin.reflect.InterfaceC8073m;
import kotlin.reflect.InterfaceC8074n;
import kotlin.reflect.InterfaceC8075o;

/* JADX INFO: renamed from: kotlin.jvm.internal.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8011G {
    /* JADX INFO: renamed from: b */
    public InterfaceC8064d mo2791b(Class cls) {
        return new C8024f(cls);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC8066f mo2792c(Class cls, String str) {
        return new C8038t(cls, str);
    }

    /* JADX INFO: renamed from: h */
    public String mo2797h(InterfaceC8027i interfaceC8027i) {
        String string = interfaceC8027i.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: i */
    public String mo2798i(AbstractC8033o abstractC8033o) {
        return mo2797h(abstractC8033o);
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC8075o mo2799j(InterfaceC8065e interfaceC8065e, List list, boolean z10) {
        return new C8018N(interfaceC8065e, list, z10);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC8067g mo2790a(AbstractC8028j abstractC8028j) {
        return abstractC8028j;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC8069i mo2793d(AbstractC8035q abstractC8035q) {
        return abstractC8035q;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC8072l mo2794e(AbstractC8039u abstractC8039u) {
        return abstractC8039u;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC8073m mo2795f(AbstractC8041w abstractC8041w) {
        return abstractC8041w;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC8074n mo2796g(AbstractC8043y abstractC8043y) {
        return abstractC8043y;
    }
}
