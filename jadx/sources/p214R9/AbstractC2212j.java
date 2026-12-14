package p214R9;

import com.google.android.gms.common.api.Api;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: R9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2212j {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC2209g m8503a(int i10, EnumC2203a enumC2203a, Function1 function1) {
        if (i10 == -2) {
            return enumC2203a == EnumC2203a.SUSPEND ? new C2207e(InterfaceC2209g.f7443k.m8501a(), function1) : new C2219q(1, enumC2203a, function1);
        }
        if (i10 == -1) {
            if (enumC2203a == EnumC2203a.SUSPEND) {
                return new C2219q(1, EnumC2203a.DROP_OLDEST, function1);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return enumC2203a == EnumC2203a.SUSPEND ? new C2207e(0, function1) : new C2219q(1, enumC2203a, function1);
        }
        if (i10 != Integer.MAX_VALUE) {
            return enumC2203a == EnumC2203a.SUSPEND ? new C2207e(i10, function1) : new C2219q(i10, enumC2203a, function1);
        }
        return new C2207e(Api.BaseClientBuilder.API_PRIORITY_OTHER, function1);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2209g m8504b(int i10, EnumC2203a enumC2203a, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            enumC2203a = EnumC2203a.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        return m8503a(i10, enumC2203a, function1);
    }
}
