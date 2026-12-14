package p259V6;

import expo.modules.kotlin.exception.CodedException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V6.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2691s {

    /* JADX INFO: renamed from: V6.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m10440a(InterfaceC2691s interfaceC2691s, CodedException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            interfaceC2691s.reject(exception.getCode(), exception.getLocalizedMessage(), exception.getCause());
        }

        /* JADX INFO: renamed from: b */
        public static void m10441b(InterfaceC2691s interfaceC2691s) {
            interfaceC2691s.resolve((Object) null);
        }

        /* JADX INFO: renamed from: c */
        public static void m10442c(InterfaceC2691s interfaceC2691s, double d10) {
            interfaceC2691s.resolve(Double.valueOf(d10));
        }

        /* JADX INFO: renamed from: d */
        public static void m10443d(InterfaceC2691s interfaceC2691s, float f10) {
            interfaceC2691s.resolve(Float.valueOf(f10));
        }

        /* JADX INFO: renamed from: e */
        public static void m10444e(InterfaceC2691s interfaceC2691s, int i10) {
            interfaceC2691s.resolve(Integer.valueOf(i10));
        }

        /* JADX INFO: renamed from: f */
        public static void m10445f(InterfaceC2691s interfaceC2691s, String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            interfaceC2691s.resolve((Object) result);
        }

        /* JADX INFO: renamed from: g */
        public static void m10446g(InterfaceC2691s interfaceC2691s, Map result) {
            Intrinsics.checkNotNullParameter(result, "result");
            interfaceC2691s.resolve(result);
        }

        /* JADX INFO: renamed from: h */
        public static void m10447h(InterfaceC2691s interfaceC2691s, boolean z10) {
            interfaceC2691s.resolve(Boolean.valueOf(z10));
        }
    }

    /* JADX INFO: renamed from: b */
    void mo10386b();

    /* JADX INFO: renamed from: c */
    void mo10387c(boolean z10);

    /* JADX INFO: renamed from: d */
    void mo10388d(int i10);

    /* JADX INFO: renamed from: e */
    void mo10389e(double d10);

    /* JADX INFO: renamed from: f */
    void mo10390f(float f10);

    /* JADX INFO: renamed from: g */
    void mo10391g(CodedException codedException);

    /* JADX INFO: renamed from: h */
    void mo10392h(Map map);

    void reject(String str, String str2, Throwable th);

    void resolve(Object obj);

    void resolve(String str);
}
