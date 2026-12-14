package p014B1;

import android.net.Uri;
import java.util.List;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: B1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0125f implements InterfaceC0123d {

    /* JADX INFO: renamed from: a */
    final List f492a;

    public C0125f(List list) {
        this.f492a = (List) AbstractC0924k.m3502g(list);
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: a */
    public boolean mo514a(Uri uri) {
        for (int i10 = 0; i10 < this.f492a.size(); i10++) {
            if (((InterfaceC0123d) this.f492a.get(i10)).mo514a(uri)) {
                return true;
            }
        }
        return false;
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: b */
    public boolean mo515b() {
        return false;
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: c */
    public String mo516c() {
        return ((InterfaceC0123d) this.f492a.get(0)).mo516c();
    }

    /* JADX INFO: renamed from: d */
    public List m520d() {
        return this.f492a;
    }

    @Override // p014B1.InterfaceC0123d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0125f) {
            return this.f492a.equals(((C0125f) obj).f492a);
        }
        return false;
    }

    @Override // p014B1.InterfaceC0123d
    public int hashCode() {
        return this.f492a.hashCode();
    }

    public String toString() {
        return "MultiCacheKey:" + this.f492a.toString();
    }
}
