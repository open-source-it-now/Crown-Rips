package com.facebook.react.devsupport;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import p220S3.InterfaceC2303a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.u0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4635u0 extends C4564E0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2303a f18649a;

    /* JADX INFO: renamed from: b */
    private final C4636v f18650b;

    public C4635u0(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.f18649a = new SharedPreferencesOnSharedPreferenceChangeListenerC4634u(applicationContext, new a());
        this.f18650b = new C4636v(m20413H(), applicationContext, m20413H().mo9027i());
    }

    @Override // com.facebook.react.devsupport.C4564E0, p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: B */
    public void mo581B() {
        this.f18650b.m20437x();
    }

    /* JADX INFO: renamed from: H */
    public InterfaceC2303a m20413H() {
        return this.f18649a;
    }

    @Override // com.facebook.react.devsupport.C4564E0, p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: m */
    public void mo598m() {
        this.f18650b.m20429i();
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.u0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements SharedPreferencesOnSharedPreferenceChangeListenerC4634u.b {
        a() {
        }

        @Override // com.facebook.react.devsupport.SharedPreferencesOnSharedPreferenceChangeListenerC4634u.b
        /* JADX INFO: renamed from: a */
        public void mo20322a() {
        }
    }
}
