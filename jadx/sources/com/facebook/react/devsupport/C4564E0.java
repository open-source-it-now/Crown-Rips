package com.facebook.react.devsupport;

import android.app.Activity;
import android.util.Pair;
import android.view.View;
import com.facebook.react.bridge.DefaultJSExceptionHandler;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import kotlin.jvm.internal.Intrinsics;
import p016B3.EnumC0146g;
import p016B3.InterfaceC0144e;
import p016B3.InterfaceC0145f;
import p016B3.InterfaceC0147h;
import p016B3.InterfaceC0149j;
import p016B3.InterfaceC0150k;
import p555t3.InterfaceC9041g;

/* JADX INFO: renamed from: com.facebook.react.devsupport.E0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4564E0 implements InterfaceC0145f {
    private final JSExceptionHandler defaultJSExceptionHandler = new DefaultJSExceptionHandler();

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: A */
    public InterfaceC0149j mo580A() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: C */
    public boolean mo582C() {
        return false;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: D */
    public InterfaceC0150k[] mo583D() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: F */
    public void mo585F(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: a */
    public Activity mo586a() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: b */
    public View mo587b(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: d */
    public InterfaceC9041g mo589d(String moduleName) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: e */
    public void mo590e(String message, InterfaceC0145f.a listener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.facebook.react.bridge.JSExceptionHandler
    public void handleException(Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        this.defaultJSExceptionHandler.handleException(e10);
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: j */
    public ReactContext mo595j() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: k */
    public String mo596k() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: l */
    public String mo597l() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: n */
    public boolean mo599n() {
        return false;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: o */
    public boolean mo600o() {
        return false;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: q */
    public void mo602q(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: s */
    public Pair mo604s(Pair errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        return errorInfo;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: u */
    public EnumC0146g mo606u() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: w */
    public String mo608w() {
        return null;
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: x */
    public void mo609x(InterfaceC0147h callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.mo613a(false);
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: z */
    public void mo611z(String optionName, InterfaceC0144e optionHandler) {
        Intrinsics.checkNotNullParameter(optionName, "optionName");
        Intrinsics.checkNotNullParameter(optionHandler, "optionHandler");
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: c */
    public void mo588c(boolean z10) {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: f */
    public void mo591f(View view) {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: g */
    public void mo592g(boolean z10) {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: t */
    public void mo605t(boolean z10) {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: y */
    public void mo610y(String str) {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: B */
    public void mo581B() {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: E */
    public void mo584E() {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: h */
    public void mo593h() {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: i */
    public void mo594i() {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: m */
    public void mo598m() {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: p */
    public void mo601p() {
    }

    @Override // p016B3.InterfaceC0145f
    /* JADX INFO: renamed from: r */
    public void mo603r() {
    }
}
