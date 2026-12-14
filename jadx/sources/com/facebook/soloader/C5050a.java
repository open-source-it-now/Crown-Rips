package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import java.io.File;

/* JADX INFO: renamed from: com.facebook.soloader.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5050a extends AbstractC5046E implements InterfaceC5072w {

    /* JADX INFO: renamed from: a */
    private final int f20133a;

    /* JADX INFO: renamed from: b */
    private C5055f f20134b;

    public C5050a(Context context, int i10) {
        this.f20133a = i10;
        this.f20134b = new C5055f(m22149f(context), i10);
    }

    /* JADX INFO: renamed from: f */
    private static File m22149f(Context context) {
        return new File(context.getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.InterfaceC5072w
    /* JADX INFO: renamed from: b */
    public AbstractC5046E mo22150b(Context context) {
        this.f20134b = new C5055f(m22149f(context), this.f20133a | 1);
        return this;
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: c */
    public String mo22082c() {
        return "ApplicationSoSource";
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: d */
    public int mo22083d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return this.f20134b.mo22083d(str, i10, threadPolicy);
    }

    @Override // com.facebook.soloader.AbstractC5046E
    /* JADX INFO: renamed from: e */
    protected void mo22084e(int i10) {
        this.f20134b.mo22084e(i10);
    }

    @Override // com.facebook.soloader.AbstractC5046E
    public String toString() {
        return mo22082c() + "[" + this.f20134b.toString() + "]";
    }
}
