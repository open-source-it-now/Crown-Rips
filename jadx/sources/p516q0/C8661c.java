package p516q0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;

/* JADX INFO: renamed from: q0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8661c {

    /* JADX INFO: renamed from: m */
    public static final a f32518m = new a(null);

    /* JADX INFO: renamed from: a */
    public InterfaceC9094h f32519a;

    /* JADX INFO: renamed from: b */
    private final Handler f32520b;

    /* JADX INFO: renamed from: c */
    private Runnable f32521c;

    /* JADX INFO: renamed from: d */
    private final Object f32522d;

    /* JADX INFO: renamed from: e */
    private long f32523e;

    /* JADX INFO: renamed from: f */
    private final Executor f32524f;

    /* JADX INFO: renamed from: g */
    private int f32525g;

    /* JADX INFO: renamed from: h */
    private long f32526h;

    /* JADX INFO: renamed from: i */
    private InterfaceC9093g f32527i;

    /* JADX INFO: renamed from: j */
    private boolean f32528j;

    /* JADX INFO: renamed from: k */
    private final Runnable f32529k;

    /* JADX INFO: renamed from: l */
    private final Runnable f32530l;

    /* JADX INFO: renamed from: q0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8661c(long j10, TimeUnit autoCloseTimeUnit, Executor autoCloseExecutor) {
        Intrinsics.checkNotNullParameter(autoCloseTimeUnit, "autoCloseTimeUnit");
        Intrinsics.checkNotNullParameter(autoCloseExecutor, "autoCloseExecutor");
        this.f32520b = new Handler(Looper.getMainLooper());
        this.f32522d = new Object();
        this.f32523e = autoCloseTimeUnit.toMillis(j10);
        this.f32524f = autoCloseExecutor;
        this.f32526h = SystemClock.uptimeMillis();
        this.f32529k = new Runnable() { // from class: q0.a
            @Override // java.lang.Runnable
            public final void run() {
                C8661c.m37235f(this.f32516a);
            }
        };
        this.f32530l = new Runnable() { // from class: q0.b
            @Override // java.lang.Runnable
            public final void run() {
                C8661c.m37234c(this.f32517a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m37234c(C8661c this$0) {
        Unit unit;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.f32522d) {
            try {
                if (SystemClock.uptimeMillis() - this$0.f32526h < this$0.f32523e) {
                    return;
                }
                if (this$0.f32525g != 0) {
                    return;
                }
                Runnable runnable = this$0.f32521c;
                if (runnable != null) {
                    runnable.run();
                    unit = Unit.f30640a;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                InterfaceC9093g interfaceC9093g = this$0.f32527i;
                if (interfaceC9093g != null && interfaceC9093g.isOpen()) {
                    interfaceC9093g.close();
                }
                this$0.f32527i = null;
                Unit unit2 = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m37235f(C8661c this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f32524f.execute(this$0.f32530l);
    }

    /* JADX INFO: renamed from: d */
    public final void m37236d() {
        synchronized (this.f32522d) {
            try {
                this.f32528j = true;
                InterfaceC9093g interfaceC9093g = this.f32527i;
                if (interfaceC9093g != null) {
                    interfaceC9093g.close();
                }
                this.f32527i = null;
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m37237e() {
        synchronized (this.f32522d) {
            try {
                int i10 = this.f32525g;
                if (i10 <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i11 = i10 - 1;
                this.f32525g = i11;
                if (i11 == 0) {
                    if (this.f32527i == null) {
                        return;
                    } else {
                        this.f32520b.postDelayed(this.f32529k, this.f32523e);
                    }
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final Object m37238g(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(m37241j());
        } finally {
            m37237e();
        }
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC9093g m37239h() {
        return this.f32527i;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC9094h m37240i() {
        InterfaceC9094h interfaceC9094h = this.f32519a;
        if (interfaceC9094h != null) {
            return interfaceC9094h;
        }
        Intrinsics.m34635t("delegateOpenHelper");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC9093g m37241j() {
        synchronized (this.f32522d) {
            this.f32520b.removeCallbacks(this.f32529k);
            this.f32525g++;
            if (this.f32528j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            InterfaceC9093g interfaceC9093g = this.f32527i;
            if (interfaceC9093g != null && interfaceC9093g.isOpen()) {
                return interfaceC9093g;
            }
            InterfaceC9093g interfaceC9093gMo37245D0 = m37240i().mo37245D0();
            this.f32527i = interfaceC9093gMo37245D0;
            return interfaceC9093gMo37245D0;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m37242k(InterfaceC9094h delegateOpenHelper) {
        Intrinsics.checkNotNullParameter(delegateOpenHelper, "delegateOpenHelper");
        m37244m(delegateOpenHelper);
    }

    /* JADX INFO: renamed from: l */
    public final void m37243l(Runnable onAutoClose) {
        Intrinsics.checkNotNullParameter(onAutoClose, "onAutoClose");
        this.f32521c = onAutoClose;
    }

    /* JADX INFO: renamed from: m */
    public final void m37244m(InterfaceC9094h interfaceC9094h) {
        Intrinsics.checkNotNullParameter(interfaceC9094h, "<set-?>");
        this.f32519a = interfaceC9094h;
    }
}
