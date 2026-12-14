package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import java.util.Arrays;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzis {
    private final WebView zza;
    private final InterfaceC1956O zzb;

    public zzis(WebView webView, InterfaceC1956O interfaceC1956O) {
        this.zza = webView;
        this.zzb = interfaceC1956O;
    }

    public final void zzb(String str, String... strArr) {
        AbstractC2007k.m7755d(this.zzb, null, null, new zzir((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3, null);
    }
}
