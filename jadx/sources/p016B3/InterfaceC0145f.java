package p016B3;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import p555t3.InterfaceC9041g;

/* JADX INFO: renamed from: B3.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0145f extends JSExceptionHandler {

    /* JADX INFO: renamed from: B3.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        void onResume();
    }

    /* JADX INFO: renamed from: G */
    static /* synthetic */ void m579G(InterfaceC0145f interfaceC0145f, String str, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openDebugger");
        }
        if ((i10 & 1) != 0) {
            str = null;
        }
        interfaceC0145f.mo610y(str);
    }

    /* JADX INFO: renamed from: A */
    InterfaceC0149j mo580A();

    /* JADX INFO: renamed from: B */
    void mo581B();

    /* JADX INFO: renamed from: C */
    boolean mo582C();

    /* JADX INFO: renamed from: D */
    InterfaceC0150k[] mo583D();

    /* JADX INFO: renamed from: E */
    void mo584E();

    /* JADX INFO: renamed from: F */
    void mo585F(ReactContext reactContext);

    /* JADX INFO: renamed from: a */
    Activity mo586a();

    /* JADX INFO: renamed from: b */
    View mo587b(String str);

    /* JADX INFO: renamed from: c */
    void mo588c(boolean z10);

    /* JADX INFO: renamed from: d */
    InterfaceC9041g mo589d(String str);

    /* JADX INFO: renamed from: e */
    void mo590e(String str, a aVar);

    /* JADX INFO: renamed from: f */
    void mo591f(View view);

    /* JADX INFO: renamed from: g */
    void mo592g(boolean z10);

    /* JADX INFO: renamed from: h */
    void mo593h();

    /* JADX INFO: renamed from: i */
    void mo594i();

    /* JADX INFO: renamed from: j */
    ReactContext mo595j();

    /* JADX INFO: renamed from: k */
    String mo596k();

    /* JADX INFO: renamed from: l */
    String mo597l();

    /* JADX INFO: renamed from: m */
    void mo598m();

    /* JADX INFO: renamed from: n */
    boolean mo599n();

    /* JADX INFO: renamed from: o */
    boolean mo600o();

    /* JADX INFO: renamed from: p */
    void mo601p();

    /* JADX INFO: renamed from: q */
    void mo602q(ReactContext reactContext);

    /* JADX INFO: renamed from: r */
    void mo603r();

    /* JADX INFO: renamed from: s */
    Pair mo604s(Pair pair);

    /* JADX INFO: renamed from: t */
    void mo605t(boolean z10);

    /* JADX INFO: renamed from: u */
    EnumC0146g mo606u();

    /* JADX INFO: renamed from: v */
    default String mo607v() {
        return null;
    }

    /* JADX INFO: renamed from: w */
    String mo608w();

    /* JADX INFO: renamed from: x */
    void mo609x(InterfaceC0147h interfaceC0147h);

    /* JADX INFO: renamed from: y */
    void mo610y(String str);

    /* JADX INFO: renamed from: z */
    void mo611z(String str, InterfaceC0144e interfaceC0144e);
}
