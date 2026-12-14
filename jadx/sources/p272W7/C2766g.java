package p272W7;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p067F6.C0619b;
import p067F6.C0621d;
import p067F6.EnumC0620c;
import p067F6.InterfaceC0622e;

/* JADX INFO: renamed from: W7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2766g implements InterfaceC2760a {

    /* JADX INFO: renamed from: b */
    public static final a f9833b = new a(null);

    /* JADX INFO: renamed from: a */
    private final C0621d f9834a;

    /* JADX INFO: renamed from: W7.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2766g(File filesDirectory) {
        Intrinsics.checkNotNullParameter(filesDirectory, "filesDirectory");
        C0619b c0619b = C0619b.f2116a;
        this.f9834a = new C0621d(CollectionsKt.m34530p(c0619b.m2539a("dev.expo.updates"), c0619b.m2540b(filesDirectory, "dev.expo.updates")));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m10724e(C2766g c2766g, String str, EnumC2761b enumC2761b, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            enumC2761b = EnumC2761b.None;
        }
        c2766g.m10731c(str, enumC2761b);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m10725h(C2766g c2766g, String str, Exception exc, EnumC2761b enumC2761b, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            enumC2761b = EnumC2761b.None;
        }
        c2766g.m10733f(str, exc, enumC2761b);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m10726k(C2766g c2766g, String str, EnumC2761b enumC2761b, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            enumC2761b = EnumC2761b.None;
        }
        c2766g.m10735i(str, enumC2761b);
    }

    /* JADX INFO: renamed from: l */
    private final String m10727l(String str, EnumC2761b enumC2761b, EnumC0620c enumC0620c, Long l10, String str2, String str3) {
        return new C2762c(new Date().getTime(), str, enumC2761b.m10705b(), enumC0620c.m2542b(), l10, str2, str3, null).m10706a();
    }

    /* JADX INFO: renamed from: m */
    private final String m10728m(String str, Exception exc, EnumC2761b enumC2761b, EnumC0620c enumC0620c, Long l10, String str2, String str3) {
        long time = new Date().getTime();
        String strM10705b = enumC2761b.m10705b();
        String strM2542b = enumC0620c.m2542b();
        StackTraceElement[] stackTrace = exc.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        List listX0 = AbstractC7967j.m34509x0(stackTrace, 20);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listX0, 10));
        Iterator it = listX0.iterator();
        while (it.hasNext()) {
            String string = ((StackTraceElement) it.next()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        return new C2762c(time, str, strM10705b, strM2542b, l10, str2, str3, arrayList).m10706a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final String m10729n(C2766g c2766g, String str, long j10) {
        return c2766g.m10727l(str, EnumC2761b.None, EnumC0620c.Timer, Long.valueOf(j10), null, null);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m10730q(C2766g c2766g, String str, EnumC2761b enumC2761b, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            enumC2761b = EnumC2761b.None;
        }
        c2766g.m10737o(str, enumC2761b);
    }

    @Override // p272W7.InterfaceC2760a
    /* JADX INFO: renamed from: a */
    public InterfaceC0622e mo10703a(final String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return this.f9834a.m2551g(new Function1() { // from class: W7.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C2766g.m10729n(this.f9831a, label, ((Long) obj).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m10731c(String message, EnumC2761b code) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(code, "code");
        m10732d(message, code, null, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m10732d(String message, EnumC2761b code, String str, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(code, "code");
        this.f9834a.m2548a(m10727l(message, code, EnumC0620c.Debug, null, str, str2));
    }

    /* JADX INFO: renamed from: f */
    public final void m10733f(String message, Exception cause, EnumC2761b code) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(code, "code");
        m10734g(message, cause, code, null, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m10734g(String message, Exception cause, EnumC2761b code, String str, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(code, "code");
        C0621d.m2544c(this.f9834a, m10728m(message, cause, code, EnumC0620c.Error, null, str, str2), null, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m10735i(String message, EnumC2761b code) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(code, "code");
        m10736j(message, code, null, null);
    }

    /* JADX INFO: renamed from: j */
    public final void m10736j(String message, EnumC2761b code, String str, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(code, "code");
        this.f9834a.m2550d(m10727l(message, code, EnumC0620c.Info, null, str, str2));
    }

    /* JADX INFO: renamed from: o */
    public final void m10737o(String message, EnumC2761b code) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(code, "code");
        m10738p(message, code, null, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m10738p(String message, EnumC2761b code, String str, String str2) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(code, "code");
        C0621d.m2547i(this.f9834a, m10727l(message, code, EnumC0620c.Warn, null, str, str2), null, 2, null);
    }
}
