package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p073G0.C0769i;

/* JADX INFO: renamed from: androidx.work.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3964x {
    protected AbstractC3964x() {
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC3964x m18001g(Context context) {
        return C0769i.m3042o(context);
    }

    /* JADX INFO: renamed from: h */
    public static void m18002h(Context context, C3923b c3923b) {
        C0769i.m3040h(context, c3923b);
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC3956p mo3046a(String str);

    /* JADX INFO: renamed from: b */
    public final InterfaceC3956p m18003b(AbstractC3965y abstractC3965y) {
        return mo3047c(Collections.singletonList(abstractC3965y));
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC3956p mo3047c(List list);

    /* JADX INFO: renamed from: d */
    public abstract InterfaceC3956p mo3048d(String str, EnumC3927f enumC3927f, C3958r c3958r);

    /* JADX INFO: renamed from: e */
    public InterfaceC3956p m18004e(String str, EnumC3928g enumC3928g, C3955o c3955o) {
        return mo3049f(str, enumC3928g, Collections.singletonList(c3955o));
    }

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC3956p mo3049f(String str, EnumC3928g enumC3928g, List list);
}
