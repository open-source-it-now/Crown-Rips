package p082G9;

import java.util.ArrayList;

/* JADX INFO: renamed from: G9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0822a extends ArrayList implements InterfaceC0833l {
    public C0822a(int i10) {
        super(i10);
    }

    /* JADX INFO: renamed from: a */
    public /* bridge */ boolean m3274a(InterfaceC0834m interfaceC0834m) {
        return super.contains(interfaceC0834m);
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ int m3275b() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC0834m) {
            return m3274a((InterfaceC0834m) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ int m3276d(InterfaceC0834m interfaceC0834m) {
        return super.indexOf(interfaceC0834m);
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ int m3277e(InterfaceC0834m interfaceC0834m) {
        return super.lastIndexOf(interfaceC0834m);
    }

    /* JADX INFO: renamed from: f */
    public /* bridge */ boolean m3278f(InterfaceC0834m interfaceC0834m) {
        return super.remove(interfaceC0834m);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof InterfaceC0834m) {
            return m3276d((InterfaceC0834m) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof InterfaceC0834m) {
            return m3277e((InterfaceC0834m) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof InterfaceC0834m) {
            return m3278f((InterfaceC0834m) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m3275b();
    }
}
