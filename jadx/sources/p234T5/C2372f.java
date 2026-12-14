package p234T5;

import p222S5.C2307c;
import p222S5.EnumC2305a;
import p222S5.EnumC2306b;

/* JADX INFO: renamed from: T5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2372f {

    /* JADX INFO: renamed from: a */
    private EnumC2306b f8152a;

    /* JADX INFO: renamed from: b */
    private EnumC2305a f8153b;

    /* JADX INFO: renamed from: c */
    private C2307c f8154c;

    /* JADX INFO: renamed from: d */
    private int f8155d = -1;

    /* JADX INFO: renamed from: e */
    private C2368b f8156e;

    /* JADX INFO: renamed from: b */
    public static boolean m9298b(int i10) {
        return i10 >= 0 && i10 < 8;
    }

    /* JADX INFO: renamed from: a */
    public C2368b m9299a() {
        return this.f8156e;
    }

    /* JADX INFO: renamed from: c */
    public void m9300c(EnumC2305a enumC2305a) {
        this.f8153b = enumC2305a;
    }

    /* JADX INFO: renamed from: d */
    public void m9301d(int i10) {
        this.f8155d = i10;
    }

    /* JADX INFO: renamed from: e */
    public void m9302e(C2368b c2368b) {
        this.f8156e = c2368b;
    }

    /* JADX INFO: renamed from: f */
    public void m9303f(EnumC2306b enumC2306b) {
        this.f8152a = enumC2306b;
    }

    /* JADX INFO: renamed from: g */
    public void m9304g(C2307c c2307c) {
        this.f8154c = c2307c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f8152a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f8153b);
        sb2.append("\n version: ");
        sb2.append(this.f8154c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f8155d);
        if (this.f8156e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f8156e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
