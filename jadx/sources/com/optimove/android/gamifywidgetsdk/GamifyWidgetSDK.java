package com.optimove.android.gamifywidgetsdk;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class GamifyWidgetSDK {

    /* JADX INFO: renamed from: c */
    private static GamifyWidgetSDK f22415c;

    /* JADX INFO: renamed from: a */
    private String f22416a;

    /* JADX INFO: renamed from: b */
    private C5807i f22417b;

    public static GamifyWidgetSDK getInstance() {
        GamifyWidgetSDK gamifyWidgetSDK = f22415c;
        if (gamifyWidgetSDK != null) {
            return gamifyWidgetSDK;
        }
        throw new IllegalStateException("GamifyWidgetSDK is not initialized");
    }

    public static void initialize(String str) {
        GamifyWidgetSDK gamifyWidgetSDK = new GamifyWidgetSDK();
        f22415c = gamifyWidgetSDK;
        gamifyWidgetSDK.f22416a = str;
    }

    public void open(Activity activity) {
        open(activity, null, null);
    }

    public void open(Activity activity, String str, String str2) {
        if (this.f22417b != null) {
            return;
        }
        C5807i c5807i = new C5807i(activity, this.f22416a, str, str2, new Runnable() { // from class: W5.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f9797a.f22417b = null;
            }
        });
        this.f22417b = c5807i;
        c5807i.m25032o();
    }
}
