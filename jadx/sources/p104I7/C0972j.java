package p104I7;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: I7.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0972j implements InterfaceC0979q {

    /* JADX INFO: renamed from: a */
    private final List f3034a;

    private C0972j(List list) {
        Objects.requireNonNull(list, "value must not be null");
        this.f3034a = list;
    }

    /* JADX INFO: renamed from: f */
    public static C0972j m3617f(List list) {
        return new C0972j(list);
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        String str = "";
        for (InterfaceC0970h interfaceC0970h : this.f3034a) {
            sb2.append(str);
            interfaceC0970h.mo3598c(sb2);
            str = ", ";
        }
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public List get() {
        return this.f3034a;
    }

    /* JADX INFO: renamed from: e */
    public String m3619e() {
        return mo3598c(new StringBuilder()).toString();
    }
}
