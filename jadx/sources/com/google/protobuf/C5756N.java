package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: com.google.protobuf.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5756N {

    /* JADX INFO: renamed from: c */
    private static final C5756N f22231c = new C5756N();

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f22233b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final InterfaceC5761T f22232a = new C5794v();

    private C5756N() {
    }

    /* JADX INFO: renamed from: a */
    public static C5756N m24564a() {
        return f22231c;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC5760S m24565b(Class cls, InterfaceC5760S interfaceC5760S) {
        AbstractC5789q.m24955b(cls, "messageType");
        AbstractC5789q.m24955b(interfaceC5760S, "schema");
        return (InterfaceC5760S) this.f22233b.putIfAbsent(cls, interfaceC5760S);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC5760S m24566c(Class cls) {
        InterfaceC5760S interfaceC5760SM24565b;
        AbstractC5789q.m24955b(cls, "messageType");
        InterfaceC5760S interfaceC5760SMo24616a = (InterfaceC5760S) this.f22233b.get(cls);
        return (interfaceC5760SMo24616a != null || (interfaceC5760SM24565b = m24565b(cls, (interfaceC5760SMo24616a = this.f22232a.mo24616a(cls)))) == null) ? interfaceC5760SMo24616a : interfaceC5760SM24565b;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC5760S m24567d(Object obj) {
        return m24566c(obj.getClass());
    }
}
