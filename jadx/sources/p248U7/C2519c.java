package p248U7;

import android.content.Context;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p200Q7.C2079d;
import p272W7.C2766g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9154i;

/* JADX INFO: renamed from: U7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2519c implements InterfaceC2518b {

    /* JADX INFO: renamed from: h */
    public static final b f8949h = new b(null);

    /* JADX INFO: renamed from: i */
    private static final String f8950i = C2519c.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final Context f8951a;

    /* JADX INFO: renamed from: b */
    private final C2766g f8952b;

    /* JADX INFO: renamed from: c */
    private final String f8953c;

    /* JADX INFO: renamed from: d */
    private final Void f8954d;

    /* JADX INFO: renamed from: e */
    private final Void f8955e;

    /* JADX INFO: renamed from: f */
    private final Void f8956f;

    /* JADX INFO: renamed from: g */
    private final boolean f8957g;

    /* JADX INFO: renamed from: U7.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8958a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Exception f8960c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Exception exc, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8960c = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2519c.this.new a(this.f8960c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f8958a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            C2519c.this.m9786j(this.f8960c);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U7.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m9790a(File filesDir, C2766g logger) {
            Intrinsics.checkNotNullParameter(filesDir, "filesDir");
            Intrinsics.checkNotNullParameter(logger, "logger");
            try {
                File file = new File(filesDir, "expo-error.log");
                if (!file.exists()) {
                    return null;
                }
                String strI = AbstractC9154i.m39335i(file, Charsets.UTF_8);
                file.delete();
                return strI;
            } catch (Exception e10) {
                C2766g.m10725h(logger, "Failed to read error log", e10, null, 4, null);
                return null;
            }
        }

        private b() {
        }
    }

    public C2519c(Context context, C2766g logger, Exception exc, InterfaceC1956O launcherScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(launcherScope, "launcherScope");
        this.f8951a = context;
        this.f8952b = logger;
        this.f8953c = "index.android.bundle";
        this.f8957g = true;
        if (exc != null) {
            AbstractC2007k.m7755d(launcherScope, null, null, new a(exc, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m9786j(Exception exc) {
        try {
            AbstractC9154i.m39328b(new File(this.f8951a.getFilesDir(), "expo-error.log"), exc.toString(), Charsets.UTF_8);
        } catch (Exception e10) {
            C2766g.m10725h(this.f8952b, "Failed to write fatal error to log", e10, null, 4, null);
        }
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ String mo9777b() {
        return (String) m9787g();
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: c */
    public String mo9778c() {
        return this.f8953c;
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ C2079d mo9779d() {
        return (C2079d) m9788h();
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ Map mo9780e() {
        return (Map) m9789i();
    }

    @Override // p248U7.InterfaceC2518b
    /* JADX INFO: renamed from: f */
    public boolean mo9781f() {
        return this.f8957g;
    }

    /* JADX INFO: renamed from: g */
    public Void m9787g() {
        return this.f8955e;
    }

    /* JADX INFO: renamed from: h */
    public Void m9788h() {
        return this.f8954d;
    }

    /* JADX INFO: renamed from: i */
    public Void m9789i() {
        return this.f8956f;
    }
}
