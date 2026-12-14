package com.facebook.react.devsupport;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p220S3.InterfaceC2303a;
import p280X3.C2815f;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.devsupport.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC4634u implements InterfaceC2303a, SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: e */
    public static final a f18644e = new a(null);

    /* JADX INFO: renamed from: a */
    private final b f18645a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f18646b;

    /* JADX INFO: renamed from: c */
    private final C2815f f18647c;

    /* JADX INFO: renamed from: d */
    private boolean f18648d;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo20322a();
    }

    public SharedPreferencesOnSharedPreferenceChangeListenerC4634u(Context applicationContext, b bVar) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        this.f18645a = bVar;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        this.f18646b = defaultSharedPreferences;
        this.f18647c = new C2815f(applicationContext);
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        this.f18648d = C9327a.f34962b;
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: a */
    public boolean mo9019a() {
        return this.f18646b.getBoolean("inspector_debug", false);
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: b */
    public void mo9020b(boolean z10) {
        this.f18646b.edit().putBoolean("inspector_debug", z10).apply();
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: c */
    public void mo9021c(boolean z10) {
        this.f18646b.edit().putBoolean("hot_module_replacement", z10).apply();
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: d */
    public boolean mo9022d() {
        return this.f18646b.getBoolean("js_minify_debug", false);
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: e */
    public boolean mo9023e() {
        return this.f18646b.getBoolean("fps_debug", false);
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: f */
    public boolean mo9024f() {
        return this.f18646b.getBoolean("js_dev_mode_debug", true);
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: g */
    public void mo9025g(boolean z10) {
        this.f18646b.edit().putBoolean("fps_debug", z10).apply();
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: h */
    public boolean mo9026h() {
        return this.f18646b.getBoolean("hot_module_replacement", true);
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: i */
    public C2815f mo9027i() {
        return this.f18647c;
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: j */
    public boolean mo9028j() {
        return this.f18648d;
    }

    @Override // p220S3.InterfaceC2303a
    /* JADX INFO: renamed from: k */
    public void mo9029k(boolean z10) {
        this.f18646b.edit().putBoolean("js_dev_mode_debug", z10).apply();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        if (this.f18645a != null) {
            if (Intrinsics.m34617b("fps_debug", str) || Intrinsics.m34617b("js_dev_mode_debug", str) || Intrinsics.m34617b("js_minify_debug", str)) {
                this.f18645a.mo20322a();
            }
        }
    }
}
