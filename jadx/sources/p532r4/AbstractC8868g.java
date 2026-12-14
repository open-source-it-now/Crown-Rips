package p532r4;

import android.os.Bundle;
import com.facebook.C5106z;
import com.facebook.InterfaceC5078v;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6130a;

/* JADX INFO: renamed from: r4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8868g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5078v f33199a;

    public AbstractC8868g(InterfaceC5078v interfaceC5078v) {
        this.f33199a = interfaceC5078v;
    }

    /* JADX INFO: renamed from: a */
    public void mo37901a(C6130a appCall) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        InterfaceC5078v interfaceC5078v = this.f33199a;
        if (interfaceC5078v != null) {
            interfaceC5078v.onCancel();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo37902b(C6130a appCall, C5106z error) {
        Intrinsics.checkNotNullParameter(appCall, "appCall");
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC5078v interfaceC5078v = this.f33199a;
        if (interfaceC5078v != null) {
            interfaceC5078v.mo22012a(error);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo37903c(C6130a c6130a, Bundle bundle);
}
