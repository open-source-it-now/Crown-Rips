package za;

import java.security.Permission;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import va.C9277b;
import va.InterfaceC9276a;

/* JADX INFO: renamed from: za.b */
/* JADX INFO: loaded from: classes3.dex */
class C9511b implements InterfaceC9276a {

    /* JADX INFO: renamed from: e */
    private static Permission f35519e = new C9277b("BC", "threadLocalEcImplicitlyCa");

    /* JADX INFO: renamed from: f */
    private static Permission f35520f = new C9277b("BC", "ecImplicitlyCa");

    /* JADX INFO: renamed from: g */
    private static Permission f35521g = new C9277b("BC", "threadLocalDhDefaultParams");

    /* JADX INFO: renamed from: h */
    private static Permission f35522h = new C9277b("BC", "DhDefaultParams");

    /* JADX INFO: renamed from: i */
    private static Permission f35523i = new C9277b("BC", "acceptableEcCurves");

    /* JADX INFO: renamed from: j */
    private static Permission f35524j = new C9277b("BC", "additionalEcParameters");

    /* JADX INFO: renamed from: a */
    private ThreadLocal f35525a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private ThreadLocal f35526b = new ThreadLocal();

    /* JADX INFO: renamed from: c */
    private volatile Set f35527c = new HashSet();

    /* JADX INFO: renamed from: d */
    private volatile Map f35528d = new HashMap();

    C9511b() {
    }
}
