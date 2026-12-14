package io.sentry.ndk;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class NativeScope implements InterfaceC7518a {
    public static native void nativeAddBreadcrumb(String str, String str2, String str3, String str4, String str5, String str6);

    public static native void nativeRemoveExtra(String str);

    public static native void nativeRemoveTag(String str);

    public static native void nativeRemoveUser();

    public static native void nativeSetExtra(String str, String str2);

    public static native void nativeSetTag(String str, String str2);

    public static native void nativeSetTrace(String str, String str2);

    public static native void nativeSetUser(String str, String str2, String str3, String str4);

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: a */
    public void mo32486a(String str, String str2) {
        nativeSetExtra(str, str2);
    }

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: b */
    public void mo32487b(String str) {
        nativeRemoveExtra(str);
    }

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: c */
    public void mo32488c(String str, String str2, String str3, String str4) {
        nativeSetUser(str, str2, str3, str4);
    }

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: d */
    public void mo32489d(String str, String str2) {
        nativeSetTag(str, str2);
    }

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: e */
    public void mo32490e(String str, String str2, String str3, String str4, String str5, String str6) {
        nativeAddBreadcrumb(str, str2, str3, str4, str5, str6);
    }

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: f */
    public void mo32491f(String str) {
        nativeRemoveTag(str);
    }

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: g */
    public void mo32492g() {
        nativeRemoveUser();
    }

    @Override // io.sentry.ndk.InterfaceC7518a
    /* JADX INFO: renamed from: h */
    public void mo32493h(String str, String str2) {
        nativeSetTrace(str, str2);
    }
}
