package p014B1;

import android.net.Uri;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: B1.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0128i implements InterfaceC0123d {

    /* JADX INFO: renamed from: a */
    final String f495a;

    /* JADX INFO: renamed from: b */
    final boolean f496b;

    public C0128i(String str) {
        this(str, false);
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: a */
    public boolean mo514a(Uri uri) {
        return this.f495a.contains(uri.toString());
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: b */
    public boolean mo515b() {
        return this.f496b;
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: c */
    public String mo516c() {
        return this.f495a;
    }

    @Override // p014B1.InterfaceC0123d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0128i) {
            return this.f495a.equals(((C0128i) obj).f495a);
        }
        return false;
    }

    @Override // p014B1.InterfaceC0123d
    public int hashCode() {
        return this.f495a.hashCode();
    }

    public String toString() {
        return this.f495a;
    }

    public C0128i(String str, boolean z10) {
        this.f495a = (String) AbstractC0924k.m3502g(str);
        this.f496b = z10;
    }
}
