package p516q0;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: q0.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8682x {

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f32672a;

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f32673b;

    /* JADX INFO: renamed from: c */
    private final Lazy f32674c;

    /* JADX INFO: renamed from: q0.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC9097k invoke() {
            return AbstractC8682x.this.m37365d();
        }
    }

    public AbstractC8682x(AbstractC8675q database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f32672a = database;
        this.f32673b = new AtomicBoolean(false);
        this.f32674c = AbstractC8202g.m35228a(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final InterfaceC9097k m37365d() {
        return this.f32672a.m37304f(mo6490e());
    }

    /* JADX INFO: renamed from: f */
    private final InterfaceC9097k m37366f() {
        return (InterfaceC9097k) this.f32674c.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final InterfaceC9097k m37367g(boolean z10) {
        return z10 ? m37366f() : m37365d();
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC9097k m37368b() {
        m37369c();
        return m37367g(this.f32673b.compareAndSet(false, true));
    }

    /* JADX INFO: renamed from: c */
    protected void m37369c() {
        this.f32672a.m37301c();
    }

    /* JADX INFO: renamed from: e */
    protected abstract String mo6490e();

    /* JADX INFO: renamed from: h */
    public void m37370h(InterfaceC9097k statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == m37366f()) {
            this.f32673b.set(false);
        }
    }
}
