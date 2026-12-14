package p026C1;

import java.util.Collection;
import p002A1.InterfaceC0002a;
import p014B1.InterfaceC0129j;

/* JADX INFO: renamed from: C1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0276f {

    /* JADX INFO: renamed from: C1.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: c */
        long mo1019c();

        /* JADX INFO: renamed from: d */
        long mo1020d();

        String getId();
    }

    /* JADX INFO: renamed from: C1.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: f */
        boolean mo1025f();

        /* JADX INFO: renamed from: g */
        InterfaceC0002a mo1026g(Object obj);

        /* JADX INFO: renamed from: h */
        void mo1027h(InterfaceC0129j interfaceC0129j, Object obj);
    }

    /* JADX INFO: renamed from: a */
    void mo1004a();

    /* JADX INFO: renamed from: b */
    void mo1005b();

    /* JADX INFO: renamed from: c */
    b mo1006c(String str, Object obj);

    /* JADX INFO: renamed from: d */
    boolean mo1007d(String str, Object obj);

    /* JADX INFO: renamed from: e */
    boolean mo1008e(String str, Object obj);

    /* JADX INFO: renamed from: f */
    InterfaceC0002a mo1009f(String str, Object obj);

    /* JADX INFO: renamed from: g */
    Collection mo1010g();

    /* JADX INFO: renamed from: h */
    long mo1011h(a aVar);

    boolean isExternal();

    long remove(String str);
}
