package expo.modules.kotlin.jni;

import expo.modules.kotlin.exception.CodedException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p259V6.InterfaceC2691s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\t\u0010\u001bJ%\u0010\u001d\u001a\u00020\b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010#\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010 \u001a\u0004\u0018\u00010\u001a2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R$\u0010+\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m34231d2 = {"Lexpo/modules/kotlin/jni/PromiseImpl;", "LV6/s;", "Lexpo/modules/kotlin/jni/JavaCallback;", "callback", "<init>", "(Lexpo/modules/kotlin/jni/JavaCallback;)V", "", "value", "", "resolve", "(Ljava/lang/Object;)V", "b", "()V", "", "result", "d", "(I)V", "", "c", "(Z)V", "", "e", "(D)V", "", "f", "(F)V", "", "(Ljava/lang/String;)V", "", "h", "(Ljava/util/Map;)V", "code", "message", "", "cause", "reject", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Lexpo/modules/kotlin/jni/JavaCallback;", "a", "()Lexpo/modules/kotlin/jni/JavaCallback;", "Z", "i", "()Z", "wasSettled", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class PromiseImpl implements InterfaceC2691s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private boolean wasSettled;
    private final JavaCallback callback;

    public PromiseImpl(JavaCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final JavaCallback getCallback() {
        return this.callback;
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: b */
    public void mo10386b() {
        if (this.wasSettled) {
            return;
        }
        this.callback.m26870a();
        this.wasSettled = true;
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: c */
    public void mo10387c(boolean result) {
        if (this.wasSettled) {
            return;
        }
        this.callback.m26878j(result);
        this.wasSettled = true;
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: d */
    public void mo10388d(int result) {
        if (this.wasSettled) {
            return;
        }
        this.callback.m26873e(result);
        this.wasSettled = true;
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: e */
    public void mo10389e(double result) {
        if (this.wasSettled) {
            return;
        }
        this.callback.m26871b(result);
        this.wasSettled = true;
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: f */
    public void mo10390f(float result) {
        if (this.wasSettled) {
            return;
        }
        this.callback.m26872d(result);
        this.wasSettled = true;
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: g */
    public void mo10391g(CodedException codedException) {
        InterfaceC2691s.a.m10440a(this, codedException);
    }

    @Override // p259V6.InterfaceC2691s
    /* JADX INFO: renamed from: h */
    public void mo10392h(Map result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.wasSettled) {
            return;
        }
        this.callback.m26877i(result);
        this.wasSettled = true;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getWasSettled() {
        return this.wasSettled;
    }

    @Override // p259V6.InterfaceC2691s
    public void reject(String code, String message, Throwable cause) {
        if (this.wasSettled) {
            return;
        }
        JavaCallback javaCallback = this.callback;
        if (message == null) {
            message = cause != null ? cause.getMessage() : null;
            if (message == null) {
                message = "unknown";
            }
        }
        javaCallback.m26876h(code, message);
        this.wasSettled = true;
    }

    @Override // p259V6.InterfaceC2691s
    public void resolve(Object value) {
        if (this.wasSettled) {
            return;
        }
        this.callback.m26874f(value);
        this.wasSettled = true;
    }

    @Override // p259V6.InterfaceC2691s
    public void resolve(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.wasSettled) {
            return;
        }
        this.callback.m26875g(result);
        this.wasSettled = true;
    }
}
