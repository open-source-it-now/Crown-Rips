package com.facebook.imagepipeline.producers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p098I1.C0921h;
import p135L2.EnumC1305e;
import p147M2.InterfaceC1512v;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4415e implements InterfaceC4410b0 {

    /* JADX INFO: renamed from: t */
    public static final Set f17858t = C0921h.m3488a("id", "uri_source");

    /* JADX INFO: renamed from: u */
    public static final Object f17859u = new Object();

    /* JADX INFO: renamed from: a */
    private final C2807b f17860a;

    /* JADX INFO: renamed from: b */
    private final String f17861b;

    /* JADX INFO: renamed from: c */
    private final String f17862c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4414d0 f17863d;

    /* JADX INFO: renamed from: e */
    private final Object f17864e;

    /* JADX INFO: renamed from: f */
    private final C2807b.c f17865f;

    /* JADX INFO: renamed from: i */
    private final Map f17866i;

    /* JADX INFO: renamed from: n */
    private boolean f17867n;

    /* JADX INFO: renamed from: o */
    private EnumC1305e f17868o;

    /* JADX INFO: renamed from: p */
    private boolean f17869p;

    /* JADX INFO: renamed from: q */
    private boolean f17870q;

    /* JADX INFO: renamed from: r */
    private final List f17871r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC1512v f17872s;

    public C4415e(C2807b c2807b, String str, InterfaceC4414d0 interfaceC4414d0, Object obj, C2807b.c cVar, boolean z10, boolean z11, EnumC1305e enumC1305e, InterfaceC1512v interfaceC1512v) {
        this(c2807b, str, null, null, interfaceC4414d0, obj, cVar, z10, z11, enumC1305e, interfaceC1512v);
    }

    /* JADX INFO: renamed from: a */
    public static void m19669a(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC4412c0) it.next()).mo3534a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19670b(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC4412c0) it.next()).mo19588b();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m19671d(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC4412c0) it.next()).mo19590d();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m19672e(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC4412c0) it.next()).mo19589c();
        }
    }

    @Override // p567u2.InterfaceC9114a
    /* JADX INFO: renamed from: A */
    public Object mo19673A(String str) {
        return this.f17866i.get(str);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: B */
    public String mo19647B() {
        return this.f17862c;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: C0 */
    public synchronized boolean mo19648C0() {
        return this.f17869p;
    }

    @Override // p567u2.InterfaceC9114a
    /* JADX INFO: renamed from: F */
    public void mo8164F(String str, Object obj) {
        if (f17858t.contains(str)) {
            return;
        }
        this.f17866i.put(str, obj);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: U */
    public void mo19649U(String str) {
        mo19656o(str, "default");
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: Y0 */
    public C2807b.c mo19650Y0() {
        return this.f17865f;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: c */
    public Object mo19651c() {
        return this.f17864e;
    }

    /* JADX INFO: renamed from: f */
    public void m19674f() {
        m19669a(m19675k());
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: g */
    public synchronized EnumC1305e mo19652g() {
        return this.f17868o;
    }

    @Override // p567u2.InterfaceC9114a
    public Map getExtras() {
        return this.f17866i;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    public String getId() {
        return this.f17861b;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: h */
    public C2807b mo19653h() {
        return this.f17860a;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: i */
    public void mo19654i(InterfaceC4412c0 interfaceC4412c0) {
        boolean z10;
        synchronized (this) {
            this.f17871r.add(interfaceC4412c0);
            z10 = this.f17870q;
        }
        if (z10) {
            interfaceC4412c0.mo3534a();
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: j */
    public InterfaceC1512v mo19655j() {
        return this.f17872s;
    }

    /* JADX INFO: renamed from: k */
    public synchronized List m19675k() {
        if (this.f17870q) {
            return null;
        }
        this.f17870q = true;
        return new ArrayList(this.f17871r);
    }

    /* JADX INFO: renamed from: l */
    public synchronized List m19676l(boolean z10) {
        if (z10 == this.f17869p) {
            return null;
        }
        this.f17869p = z10;
        return new ArrayList(this.f17871r);
    }

    /* JADX INFO: renamed from: m */
    public synchronized List m19677m(boolean z10) {
        if (z10 == this.f17867n) {
            return null;
        }
        this.f17867n = z10;
        return new ArrayList(this.f17871r);
    }

    /* JADX INFO: renamed from: n */
    public synchronized List m19678n(EnumC1305e enumC1305e) {
        if (enumC1305e == this.f17868o) {
            return null;
        }
        this.f17868o = enumC1305e;
        return new ArrayList(this.f17871r);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: o */
    public void mo19656o(String str, String str2) {
        this.f17866i.put("origin", str);
        this.f17866i.put("origin_sub", str2);
    }

    @Override // p567u2.InterfaceC9114a
    /* JADX INFO: renamed from: p */
    public void mo8167p(Map map) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            mo8164F((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: v */
    public synchronized boolean mo19657v() {
        return this.f17867n;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4410b0
    /* JADX INFO: renamed from: x0 */
    public InterfaceC4414d0 mo19658x0() {
        return this.f17863d;
    }

    public C4415e(C2807b c2807b, String str, String str2, Map map, InterfaceC4414d0 interfaceC4414d0, Object obj, C2807b.c cVar, boolean z10, boolean z11, EnumC1305e enumC1305e, InterfaceC1512v interfaceC1512v) {
        this.f17860a = c2807b;
        this.f17861b = str;
        HashMap map2 = new HashMap();
        this.f17866i = map2;
        map2.put("id", str);
        map2.put("uri_source", c2807b == null ? "null-request" : c2807b.m10936v());
        mo8167p(map);
        this.f17862c = str2;
        this.f17863d = interfaceC4414d0;
        this.f17864e = obj == null ? f17859u : obj;
        this.f17865f = cVar;
        this.f17867n = z10;
        this.f17868o = enumC1305e;
        this.f17869p = z11;
        this.f17870q = false;
        this.f17871r = new ArrayList();
        this.f17872s = interfaceC1512v;
    }
}
