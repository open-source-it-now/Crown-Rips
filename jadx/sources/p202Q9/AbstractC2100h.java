package p202Q9;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: renamed from: Q9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2100h {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2099g f7236a;
    private static volatile Choreographer choreographer;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object objM35233b;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        try {
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(new C2098f(m8116a(Looper.getMainLooper(), true), objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        f7236a = (AbstractC2099g) (C8208m.m35237f(objM35233b) ? null : objM35233b);
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m8116a(Looper looper, boolean z10) throws IllegalAccessException, InvocationTargetException {
        if (!z10) {
            return new Handler(looper);
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC2099g m8117b(Handler handler, String str) {
        return new C2098f(handler, str);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AbstractC2099g m8118c(Handler handler, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return m8117b(handler, str);
    }
}
