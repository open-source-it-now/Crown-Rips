package com.facebook.react.devsupport;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0142c;
import p016B3.InterfaceC0143d;
import p016B3.InterfaceC0145f;
import p016B3.InterfaceC0148i;
import p016B3.InterfaceC0149j;
import p555t3.InterfaceC9042h;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4632t implements InterfaceC4591b0 {
    @Override // com.facebook.react.devsupport.InterfaceC4591b0
    /* JADX INFO: renamed from: a */
    public InterfaceC0145f mo20348a(Context applicationContext, InterfaceC4637v0 reactInstanceManagerHelper, String str, boolean z10, InterfaceC0149j interfaceC0149j, InterfaceC0142c interfaceC0142c, int i10, Map map, InterfaceC9042h interfaceC9042h, InterfaceC0143d interfaceC0143d, InterfaceC0148i interfaceC0148i) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(reactInstanceManagerHelper, "reactInstanceManagerHelper");
        return !z10 ? new C4564E0() : new C4635u0(applicationContext);
    }

    @Override // com.facebook.react.devsupport.InterfaceC4591b0
    /* JADX INFO: renamed from: b */
    public InterfaceC0145f mo20349b(Context applicationContext, InterfaceC4637v0 reactInstanceManagerHelper, String str, boolean z10, InterfaceC0149j interfaceC0149j, InterfaceC0142c interfaceC0142c, int i10, Map map, InterfaceC9042h interfaceC9042h, InterfaceC0143d interfaceC0143d, InterfaceC0148i interfaceC0148i, boolean z11) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(reactInstanceManagerHelper, "reactInstanceManagerHelper");
        if (C9327a.f34965e) {
            return new C4635u0(applicationContext);
        }
        return z11 ? new C4588a(applicationContext, reactInstanceManagerHelper, str, z10, interfaceC0149j, interfaceC0142c, i10, map, interfaceC9042h, interfaceC0143d, interfaceC0148i) : new C4564E0();
    }
}
