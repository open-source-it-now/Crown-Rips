package p190P9;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P9.C0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1933C0 extends CancellationException {

    /* JADX INFO: renamed from: a */
    private final transient InterfaceC1931B0 f6893a;

    public C1933C0(String str, Throwable th, InterfaceC1931B0 interfaceC1931B0) {
        super(str);
        this.f6893a = interfaceC1931B0;
        if (th != null) {
            initCause(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC1931B0 m7497a() {
        InterfaceC1931B0 interfaceC1931B0 = this.f6893a;
        return interfaceC1931B0 == null ? C1955N0.f6933b : interfaceC1931B0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1933C0)) {
            return false;
        }
        C1933C0 c1933c0 = (C1933C0) obj;
        return Intrinsics.m34617b(c1933c0.getMessage(), getMessage()) && Intrinsics.m34617b(c1933c0.m7497a(), m7497a()) && Intrinsics.m34617b(c1933c0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        Intrinsics.m34619d(message);
        int iHashCode = message.hashCode() * 31;
        InterfaceC1931B0 interfaceC1931B0M7497a = m7497a();
        int iHashCode2 = (iHashCode + (interfaceC1931B0M7497a != null ? interfaceC1931B0M7497a.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + m7497a();
    }
}
