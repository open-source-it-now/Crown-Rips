package p371e8;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.browser.customtabs.AbstractC3477c;
import androidx.browser.customtabs.AbstractServiceConnectionC3479e;
import androidx.browser.customtabs.C3480f;
import kotlin.jvm.internal.Intrinsics;
import p043D6.InterfaceC0446c;

/* JADX INFO: renamed from: e8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6193f extends AbstractServiceConnectionC3479e {

    /* JADX INFO: renamed from: b */
    private final Context f23586b;

    /* JADX INFO: renamed from: c */
    private String f23587c;

    /* JADX INFO: renamed from: d */
    private final C6194g f23588d;

    /* JADX INFO: renamed from: e */
    private final C6194g f23589e;

    public C6193f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23586b = context;
        this.f23588d = new C6194g();
        this.f23589e = new C6194g();
    }

    /* JADX INFO: renamed from: f */
    private final void m26512f() {
        if (this.f23587c != null) {
            this.f23586b.unbindService(this);
        }
        this.f23587c = null;
        this.f23588d.m26525b();
        this.f23589e.m26525b();
    }

    /* JADX INFO: renamed from: i */
    private final void m26513i(String str) {
        String str2 = this.f23587c;
        if (str2 != null && !Intrinsics.m34617b(str2, str)) {
            m26512f();
        }
        if (m26516l(str)) {
            return;
        }
        AbstractC3477c.m14052a(this.f23586b, str, this);
        this.f23587c = str;
    }

    /* JADX INFO: renamed from: j */
    private final void m26514j() {
        if (this.f23589e.m26527e()) {
            return;
        }
        this.f23588d.m26526c(new InterfaceC0446c() { // from class: e8.e
            @Override // p043D6.InterfaceC0446c
            public final void apply(Object obj) {
                C6193f.m26515k(this.f23585a, (AbstractC3477c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m26515k(C6193f c6193f, AbstractC3477c client) {
        Intrinsics.checkNotNullParameter(client, "client");
        c6193f.f23589e.m26528f(client.m14058f(null));
    }

    /* JADX INFO: renamed from: l */
    private final boolean m26516l(String str) {
        return Intrinsics.m34617b(str, this.f23587c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m26517n(Uri uri, C3480f c3480f) {
        if (c3480f != null) {
            c3480f.m14084f(uri, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m26518p(AbstractC3477c client) {
        Intrinsics.checkNotNullParameter(client, "client");
        client.m14059h(0L);
    }

    @Override // androidx.browser.customtabs.AbstractServiceConnectionC3479e
    /* JADX INFO: renamed from: a */
    public void mo14060a(ComponentName componentName, AbstractC3477c client) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(client, "client");
        String packageName = componentName.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        if (m26516l(packageName)) {
            this.f23588d.m26528f(client);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m26519g(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!m26516l(packageName)) {
            return false;
        }
        m26512f();
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final void m26520h() {
        m26512f();
    }

    /* JADX INFO: renamed from: m */
    public final void m26521m(String packageName, final Uri uri) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f23589e.m26526c(new InterfaceC0446c() { // from class: e8.d
            @Override // p043D6.InterfaceC0446c
            public final void apply(Object obj) {
                C6193f.m26517n(uri, (C3480f) obj);
            }
        });
        m26513i(packageName);
        m26514j();
    }

    /* JADX INFO: renamed from: o */
    public final void m26522o(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.f23588d.m26526c(new InterfaceC0446c() { // from class: e8.c
            @Override // p043D6.InterfaceC0446c
            public final void apply(Object obj) {
                C6193f.m26518p((AbstractC3477c) obj);
            }
        });
        m26513i(packageName);
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        String packageName = componentName.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        if (m26516l(packageName)) {
            m26512f();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        String packageName = componentName.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        if (m26516l(packageName)) {
            m26512f();
        }
    }
}
