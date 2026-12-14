package p104I7;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: I7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0967e implements InterfaceC0970h, InterfaceC0974l {

    /* JADX INFO: renamed from: a */
    private final List f3030a;

    /* JADX INFO: renamed from: b */
    private final C0973k f3031b;

    private C0967e(List list, C0973k c0973k) {
        Objects.requireNonNull(list, "value must not be null");
        this.f3030a = list;
        Objects.requireNonNull(c0973k, "params must not be null");
        this.f3031b = c0973k;
    }

    /* JADX INFO: renamed from: e */
    public static C0967e m3611e(List list) {
        return new C0967e(list, C0973k.f3035b);
    }

    @Override // p104I7.InterfaceC0974l
    /* JADX INFO: renamed from: a */
    public C0973k mo3596a() {
        return this.f3031b;
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        sb2.append('(');
        String str = "";
        for (InterfaceC0969g interfaceC0969g : this.f3030a) {
            sb2.append(str);
            interfaceC0969g.mo3598c(sb2);
            str = " ";
        }
        sb2.append(')');
        this.f3031b.m3634o(sb2);
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public List get() {
        return this.f3030a;
    }

    /* JADX INFO: renamed from: f */
    public C0967e m3613f(C0973k c0973k) {
        Objects.requireNonNull(c0973k, "params must not be null");
        return c0973k.isEmpty() ? this : new C0967e(this.f3030a, c0973k);
    }
}
