package io.sentry;

import io.sentry.protocol.C7546J;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.sentry.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7346b {

    /* JADX INFO: renamed from: a */
    private byte[] f28940a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6921B0 f28941b;

    /* JADX INFO: renamed from: c */
    private final Callable f28942c;

    /* JADX INFO: renamed from: d */
    private String f28943d;

    /* JADX INFO: renamed from: e */
    private final String f28944e;

    /* JADX INFO: renamed from: f */
    private final String f28945f;

    /* JADX INFO: renamed from: g */
    private final boolean f28946g;

    /* JADX INFO: renamed from: h */
    private String f28947h;

    public C7346b(byte[] bArr, String str, String str2, boolean z10) {
        this(bArr, str, str2, "event.attachment", z10);
    }

    /* JADX INFO: renamed from: a */
    public static C7346b m31886a(Callable callable, String str, String str2, boolean z10) {
        return new C7346b(callable, str, str2, "event.attachment", z10);
    }

    /* JADX INFO: renamed from: b */
    public static C7346b m31887b(byte[] bArr) {
        return new C7346b(bArr, "thread-dump.txt", "text/plain", false);
    }

    /* JADX INFO: renamed from: c */
    public static C7346b m31888c(C7546J c7546j) {
        return new C7346b((InterfaceC6921B0) c7546j, "view-hierarchy.json", "application/json", "event.view_hierarchy", false);
    }

    /* JADX INFO: renamed from: d */
    public String m31889d() {
        return this.f28947h;
    }

    /* JADX INFO: renamed from: e */
    public Callable m31890e() {
        return this.f28942c;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m31891f() {
        return this.f28940a;
    }

    /* JADX INFO: renamed from: g */
    public String m31892g() {
        return this.f28945f;
    }

    /* JADX INFO: renamed from: h */
    public String m31893h() {
        return this.f28944e;
    }

    /* JADX INFO: renamed from: i */
    public String m31894i() {
        return this.f28943d;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC6921B0 m31895j() {
        return this.f28941b;
    }

    /* JADX INFO: renamed from: k */
    boolean m31896k() {
        return this.f28946g;
    }

    public C7346b(byte[] bArr, String str, String str2, String str3, boolean z10) {
        this.f28940a = bArr;
        this.f28941b = null;
        this.f28942c = null;
        this.f28944e = str;
        this.f28945f = str2;
        this.f28947h = str3;
        this.f28946g = z10;
    }

    public C7346b(InterfaceC6921B0 interfaceC6921B0, String str, String str2, String str3, boolean z10) {
        this.f28940a = null;
        this.f28941b = interfaceC6921B0;
        this.f28942c = null;
        this.f28944e = str;
        this.f28945f = str2;
        this.f28947h = str3;
        this.f28946g = z10;
    }

    public C7346b(Callable callable, String str, String str2, String str3, boolean z10) {
        this.f28940a = null;
        this.f28941b = null;
        this.f28942c = callable;
        this.f28944e = str;
        this.f28945f = str2;
        this.f28947h = str3;
        this.f28946g = z10;
    }
}
