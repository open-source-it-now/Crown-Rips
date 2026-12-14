package com.facebook.react.devsupport;

import android.content.Context;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0142c;
import p016B3.InterfaceC0143d;
import p016B3.InterfaceC0148i;
import p016B3.InterfaceC0149j;
import p555t3.InterfaceC9042h;

/* JADX INFO: renamed from: com.facebook.react.devsupport.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4588a extends AbstractC4586Y {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4588a(Context applicationContext, InterfaceC4637v0 reactInstanceManagerHelper, String str, boolean z10, InterfaceC0149j interfaceC0149j, InterfaceC0142c interfaceC0142c, int i10, Map map, InterfaceC9042h interfaceC9042h, InterfaceC0143d interfaceC0143d, InterfaceC0148i interfaceC0148i) {
        super(applicationContext, reactInstanceManagerHelper, str, z10, interfaceC0149j, interfaceC0142c, i10, map, interfaceC9042h, interfaceC0143d, interfaceC0148i);
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(reactInstanceManagerHelper, "reactInstanceManagerHelper");
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: r */
    public void mo603r() {
        UiThreadUtil.assertOnUiThread();
        mo601p();
        m20316w0().mo11445c("BridgelessDevSupportManager.handleReloadJS()");
    }

    @Override // com.facebook.react.devsupport.AbstractC4586Y
    /* JADX INFO: renamed from: y0 */
    protected String mo20318y0() {
        return "Bridgeless";
    }
}
