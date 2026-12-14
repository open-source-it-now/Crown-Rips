package com.reactnativegooglesignin;

import android.util.Log;
import com.facebook.react.bridge.Promise;

/* JADX INFO: renamed from: com.reactnativegooglesignin.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5922c {

    /* JADX INFO: renamed from: a */
    private Promise f22701a;

    /* JADX INFO: renamed from: b */
    private String f22702b;

    /* JADX INFO: renamed from: c */
    private final String f22703c;

    public C5922c(String str) {
        this.f22703c = str;
    }

    /* JADX INFO: renamed from: e */
    private void m25356e(Promise promise, String str) {
        promise.reject("ASYNC_OP_IN_PROGRESS", "Warning: previous promise did not settle and was overwritten. You've called \"" + str + "\" while \"" + m25358a() + "\" was already in progress and has not completed yet.");
    }

    /* JADX INFO: renamed from: f */
    private void m25357f() {
        this.f22702b = null;
        this.f22701a = null;
    }

    /* JADX INFO: renamed from: a */
    public String m25358a() {
        return this.f22702b;
    }

    /* JADX INFO: renamed from: b */
    public void m25359b(Exception exc) {
        Promise promise = this.f22701a;
        String str = this.f22702b;
        if (promise == null) {
            Log.e(this.f22703c, "cannot reject promise because it's null");
            return;
        }
        C5920a c5920a = new C5920a(exc, str);
        m25357f();
        promise.reject(c5920a.m25353a(), c5920a.m25354b(), exc);
    }

    /* JADX INFO: renamed from: c */
    public void m25360c(String str) {
        m25361d(this.f22702b, str);
    }

    /* JADX INFO: renamed from: d */
    public void m25361d(String str, String str2) {
        Promise promise = this.f22701a;
        if (promise == null) {
            Log.e(this.f22703c, "cannot reject promise because it's null");
        } else {
            m25357f();
            promise.reject(str, str2);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m25362g(Object obj) {
        Promise promise = this.f22701a;
        if (promise == null) {
            Log.e(this.f22703c, "cannot resolve promise because it's null");
        } else {
            m25357f();
            promise.resolve(obj);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m25363h(Promise promise, String str) {
        Promise promise2 = this.f22701a;
        if (promise2 != null) {
            m25356e(promise2, str);
        }
        this.f22701a = promise;
        this.f22702b = str;
    }
}
