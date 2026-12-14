package p250U9;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import p190P9.AbstractC1952M;
import p462l8.AbstractC8196a;

/* JADX INFO: renamed from: U9.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2609x {
    /* JADX INFO: renamed from: a */
    public static final void m10136a(Function1 function1, Object obj, CoroutineContext coroutineContext) {
        C2585T c2585tM10137b = m10137b(function1, obj, null);
        if (c2585tM10137b != null) {
            AbstractC1952M.m7650a(coroutineContext, c2585tM10137b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C2585T m10137b(Function1 function1, Object obj, C2585T c2585t) {
        try {
            function1.invoke(obj);
            return c2585t;
        } catch (Throwable th) {
            if (c2585t != null && c2585t.getCause() != th) {
                AbstractC8196a.m35223a(c2585t, th);
                return c2585t;
            }
            return new C2585T("Exception in undelivered element handler for " + obj, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ C2585T m10138c(Function1 function1, Object obj, C2585T c2585t, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            c2585t = null;
        }
        return m10137b(function1, obj, c2585t);
    }
}
