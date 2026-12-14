package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8066f;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8069i;
import kotlin.reflect.InterfaceC8072l;
import kotlin.reflect.InterfaceC8073m;
import kotlin.reflect.InterfaceC8074n;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import p069F8.C0695b1;

/* JADX INFO: renamed from: kotlin.jvm.internal.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8010F {

    /* JADX INFO: renamed from: a */
    private static final C8011G f30726a;

    /* JADX INFO: renamed from: b */
    private static final InterfaceC8064d[] f30727b;

    static {
        C8011G c8011g = null;
        try {
            c8011g = (C8011G) C0695b1.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c8011g == null) {
            c8011g = new C8011G();
        }
        f30726a = c8011g;
        f30727b = new InterfaceC8064d[0];
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8067g m34598a(AbstractC8028j abstractC8028j) {
        return f30726a.mo2790a(abstractC8028j);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8064d m34599b(Class cls) {
        return f30726a.mo2791b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC8066f m34600c(Class cls) {
        return f30726a.mo2792c(cls, "");
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC8069i m34601d(AbstractC8035q abstractC8035q) {
        return f30726a.mo2793d(abstractC8035q);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC8075o m34602e(Class cls) {
        return f30726a.mo2799j(m34599b(cls), Collections.EMPTY_LIST, true);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC8075o m34603f(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        return f30726a.mo2799j(m34599b(cls), Arrays.asList(kTypeProjection, kTypeProjection2), true);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC8072l m34604g(AbstractC8039u abstractC8039u) {
        return f30726a.mo2794e(abstractC8039u);
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC8073m m34605h(AbstractC8041w abstractC8041w) {
        return f30726a.mo2795f(abstractC8041w);
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC8074n m34606i(AbstractC8043y abstractC8043y) {
        return f30726a.mo2796g(abstractC8043y);
    }

    /* JADX INFO: renamed from: j */
    public static String m34607j(InterfaceC8027i interfaceC8027i) {
        return f30726a.mo2797h(interfaceC8027i);
    }

    /* JADX INFO: renamed from: k */
    public static String m34608k(AbstractC8033o abstractC8033o) {
        return f30726a.mo2798i(abstractC8033o);
    }

    /* JADX INFO: renamed from: l */
    public static InterfaceC8075o m34609l(Class cls) {
        return f30726a.mo2799j(m34599b(cls), Collections.EMPTY_LIST, false);
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC8075o m34610m(Class cls, KTypeProjection kTypeProjection) {
        return f30726a.mo2799j(m34599b(cls), Collections.singletonList(kTypeProjection), false);
    }

    /* JADX INFO: renamed from: n */
    public static InterfaceC8075o m34611n(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        return f30726a.mo2799j(m34599b(cls), Arrays.asList(kTypeProjection, kTypeProjection2), false);
    }
}
