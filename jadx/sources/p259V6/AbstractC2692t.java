package p259V6;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import expo.modules.kotlin.jni.JavaCallback;
import expo.modules.kotlin.jni.PromiseImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V6.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2692t {

    /* JADX INFO: renamed from: V6.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Promise {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function1 f9507a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2691s f9508b;

        a(Function1 function1, InterfaceC2691s interfaceC2691s) {
            this.f9507a = function1;
            this.f9508b = interfaceC2691s;
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2) {
            this.f9508b.reject(str, str2, null);
        }

        @Override // com.facebook.react.bridge.Promise
        public void resolve(Object obj) {
            this.f9507a.invoke(obj);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, Throwable th) {
            this.f9508b.reject(str, null, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2, Throwable th) {
            this.f9508b.reject(str, str2, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.f9508b.reject("UnknownCode", null, throwable);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(Throwable throwable, WritableMap userInfo) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.f9508b.reject("UnknownCode", null, throwable);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, WritableMap userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.f9508b.reject(str, null, null);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, Throwable th, WritableMap userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.f9508b.reject(str, null, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2, WritableMap userInfo) {
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            this.f9508b.reject(str, str2, null);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String str, String str2, Throwable th, WritableMap writableMap) {
            InterfaceC2691s interfaceC2691s = this.f9508b;
            if (str == null) {
                str = "UnknownCode";
            }
            interfaceC2691s.reject(str, str2, th);
        }

        @Override // com.facebook.react.bridge.Promise
        public void reject(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.f9508b.reject("UnknownCode", message, null);
        }
    }

    /* JADX INFO: renamed from: V6.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function1 {
        b(Object obj) {
            super(1, obj, JavaCallback.class, "invoke", "invoke(Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m10449b(Object obj) {
            ((JavaCallback) this.receiver).m26874f(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10449b(obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: V6.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class c extends AbstractC8029k implements Function1 {
        c(Object obj) {
            super(1, obj, InterfaceC2691s.class, "resolve", "resolve(Ljava/lang/Object;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m10450b(Object obj) {
            ((InterfaceC2691s) this.receiver).resolve(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10450b(obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Promise m10448a(InterfaceC2691s interfaceC2691s) {
        Intrinsics.checkNotNullParameter(interfaceC2691s, "<this>");
        return new a(interfaceC2691s instanceof PromiseImpl ? new b(((PromiseImpl) interfaceC2691s).getCallback()) : new c(interfaceC2691s), interfaceC2691s);
    }
}
