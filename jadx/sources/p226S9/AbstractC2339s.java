package p226S9;

import com.google.android.gms.common.api.Api;
import kotlin.coroutines.CoroutineContext;
import p214R9.EnumC2203a;
import p238T9.C2388h;
import p250U9.C2571E;

/* JADX INFO: renamed from: S9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2339s {

    /* JADX INFO: renamed from: a */
    public static final C2571E f8042a = new C2571E("NO_VALUE");

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2333m m9177a(int i10, int i11, EnumC2203a enumC2203a) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i10).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i11).toString());
        }
        if (i10 > 0 || i11 > 0 || enumC2203a == EnumC2203a.SUSPEND) {
            int i12 = i11 + i10;
            if (i12 < 0) {
                i12 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            }
            return new C2338r(i10, i12, enumC2203a);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC2203a).toString());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2333m m9178b(int i10, int i11, EnumC2203a enumC2203a, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            enumC2203a = EnumC2203a.SUSPEND;
        }
        return m9177a(i10, i11, enumC2203a);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC2322b m9181e(InterfaceC2337q interfaceC2337q, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        return ((i10 == 0 || i10 == -3) && enumC2203a == EnumC2203a.SUSPEND) ? interfaceC2337q : new C2388h(interfaceC2337q, coroutineContext, i10, enumC2203a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Object m9182f(Object[] objArr, long j10) {
        return objArr[((int) j10) & (objArr.length - 1)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m9183g(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }
}
