package p366e3;

import android.content.Intent;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: e3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6130a {

    /* JADX INFO: renamed from: d */
    public static final a f23225d = new a(null);

    /* JADX INFO: renamed from: e */
    private static C6130a f23226e;

    /* JADX INFO: renamed from: a */
    private int f23227a;

    /* JADX INFO: renamed from: b */
    private final UUID f23228b;

    /* JADX INFO: renamed from: c */
    private Intent f23229c;

    /* JADX INFO: renamed from: e3.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final synchronized boolean m26208d(C6130a c6130a) {
            C6130a c6130aM26210c;
            c6130aM26210c = m26210c();
            C6130a.m26201b(c6130a);
            return c6130aM26210c != null;
        }

        /* JADX INFO: renamed from: b */
        public final synchronized C6130a m26209b(UUID callId, int i10) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            C6130a c6130aM26210c = m26210c();
            if (c6130aM26210c != null && Intrinsics.m34617b(c6130aM26210c.m26202c(), callId) && c6130aM26210c.m26203d() == i10) {
                m26208d(null);
                return c6130aM26210c;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final C6130a m26210c() {
            return C6130a.m26200a();
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6130a(int i10) {
        this(i10, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C6130a m26200a() {
        if (C7754a.m33777c(C6130a.class)) {
            return null;
        }
        try {
            return f23226e;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6130a.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ void m26201b(C6130a c6130a) {
        if (C7754a.m33777c(C6130a.class)) {
            return;
        }
        try {
            f23226e = c6130a;
        } catch (Throwable th) {
            C7754a.m33776b(th, C6130a.class);
        }
    }

    /* JADX INFO: renamed from: c */
    public final UUID m26202c() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f23228b;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m26203d() {
        if (C7754a.m33777c(this)) {
            return 0;
        }
        try {
            return this.f23227a;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Intent m26204e() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return this.f23229c;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m26205f() {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            return f23225d.m26208d(this);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m26206g(Intent intent) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            this.f23229c = intent;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    public C6130a(int i10, UUID callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        this.f23227a = i10;
        this.f23228b = callId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C6130a(int i10, UUID uuid, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 2) != 0) {
            uuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID()");
        }
        this(i10, uuid);
    }
}
