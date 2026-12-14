package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3598U {

    /* JADX INFO: renamed from: c */
    private static final C3598U f14120c = new C3598U();

    /* JADX INFO: renamed from: d */
    static boolean f14121d = false;

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f14123b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final InterfaceC3603Z f14122a = new C3580B();

    private C3598U() {
    }

    /* JADX INFO: renamed from: a */
    public static C3598U m14928a() {
        return f14120c;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC3602Y m14929b(Class cls, InterfaceC3602Y interfaceC3602Y) {
        AbstractC3636u.m15581b(cls, "messageType");
        AbstractC3636u.m15581b(interfaceC3602Y, "schema");
        return (InterfaceC3602Y) this.f14123b.putIfAbsent(cls, interfaceC3602Y);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC3602Y m14930c(Class cls) {
        InterfaceC3602Y interfaceC3602YM14929b;
        AbstractC3636u.m15581b(cls, "messageType");
        InterfaceC3602Y interfaceC3602YMo14805a = (InterfaceC3602Y) this.f14123b.get(cls);
        return (interfaceC3602YMo14805a != null || (interfaceC3602YM14929b = m14929b(cls, (interfaceC3602YMo14805a = this.f14122a.mo14805a(cls)))) == null) ? interfaceC3602YMo14805a : interfaceC3602YM14929b;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3602Y m14931d(Object obj) {
        return m14930c(obj.getClass());
    }
}
