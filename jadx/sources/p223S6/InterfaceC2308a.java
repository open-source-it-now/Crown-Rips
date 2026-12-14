package p223S6;

import p007A6.InterfaceC0032d;
import p259V6.InterfaceC2691s;

/* JADX INFO: renamed from: S6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2308a {

    /* JADX INFO: renamed from: S6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0032d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f7921a;

        a(InterfaceC2691s interfaceC2691s) {
            this.f7921a = interfaceC2691s;
        }

        @Override // p007A6.InterfaceC0032d
        public void reject(String str, String str2, Throwable th) {
            this.f7921a.reject(str, str2, th);
        }

        @Override // p007A6.InterfaceC0032d
        public void resolve(Object obj) {
            this.f7921a.resolve(obj);
        }
    }

    /* JADX INFO: renamed from: S6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC0032d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f7922a;

        b(InterfaceC2691s interfaceC2691s) {
            this.f7922a = interfaceC2691s;
        }

        @Override // p007A6.InterfaceC0032d
        public void reject(String str, String str2, Throwable th) {
            this.f7922a.reject(str, str2, th);
        }

        @Override // p007A6.InterfaceC0032d
        public void resolve(Object obj) {
            this.f7922a.resolve(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m9046a(InterfaceC2308a interfaceC2308a, InterfaceC2691s interfaceC2691s, String... strArr) {
        m9047b(interfaceC2308a, new b(interfaceC2691s), strArr);
    }

    /* JADX INFO: renamed from: b */
    static void m9047b(InterfaceC2308a interfaceC2308a, InterfaceC0032d interfaceC0032d, String... strArr) {
        if (interfaceC2308a == null) {
            interfaceC0032d.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?");
        } else {
            interfaceC2308a.mo9051e(interfaceC0032d, strArr);
        }
    }

    /* JADX INFO: renamed from: f */
    static void m9048f(InterfaceC2308a interfaceC2308a, InterfaceC2691s interfaceC2691s, String... strArr) {
        m9049g(interfaceC2308a, new a(interfaceC2691s), strArr);
    }

    /* JADX INFO: renamed from: g */
    static void m9049g(InterfaceC2308a interfaceC2308a, InterfaceC0032d interfaceC0032d, String... strArr) {
        if (interfaceC2308a == null) {
            interfaceC0032d.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?");
        } else {
            interfaceC2308a.mo9050d(interfaceC0032d, strArr);
        }
    }

    /* JADX INFO: renamed from: d */
    void mo9050d(InterfaceC0032d interfaceC0032d, String... strArr);

    /* JADX INFO: renamed from: e */
    void mo9051e(InterfaceC0032d interfaceC0032d, String... strArr);
}
