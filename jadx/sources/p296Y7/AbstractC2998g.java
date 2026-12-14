package p296Y7;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.InterfaceC4799u;
import com.facebook.react.InterfaceC5016x;
import com.facebook.react.common.LifecycleState;
import expo.modules.updates.C6373f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Y7.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2998g {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC5016x m11566a(Context context) {
        InterfaceC5016x interfaceC5016xMo18935a;
        Intrinsics.checkNotNullParameter(context, "context");
        Object applicationContext = context.getApplicationContext();
        InterfaceC4799u interfaceC4799u = applicationContext instanceof InterfaceC4799u ? (InterfaceC4799u) applicationContext : null;
        return (interfaceC4799u == null || (interfaceC5016xMo18935a = interfaceC4799u.mo18935a()) == null) ? (InterfaceC5016x) C6373f.m27255a().mo27083a().get() : interfaceC5016xMo18935a;
    }

    /* JADX INFO: renamed from: b */
    public static final void m11567b(InterfaceC5016x interfaceC5016x, Activity activity, String reason) {
        Intrinsics.checkNotNullParameter(interfaceC5016x, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (interfaceC5016x.mo20872i() != LifecycleState.RESUMED && activity != null) {
            interfaceC5016x.mo20878n(activity);
        }
        interfaceC5016x.mo20866c(reason);
    }
}
