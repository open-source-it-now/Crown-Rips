package p104I7;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: I7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0966d implements InterfaceC0979q {

    /* JADX INFO: renamed from: a */
    private final Map f3029a;

    private C0966d(Map map) {
        this.f3029a = Collections.unmodifiableMap(AbstractC0980r.m3677b(map));
    }

    /* JADX INFO: renamed from: f */
    public static C0966d m3608f(Map map) {
        return new C0966d(map);
    }

    @Override // p104I7.InterfaceC0979q
    /* JADX INFO: renamed from: c */
    public StringBuilder mo3598c(StringBuilder sb2) {
        String str = "";
        for (Map.Entry entry : this.f3029a.entrySet()) {
            sb2.append(str);
            String str2 = (String) entry.getKey();
            InterfaceC0970h interfaceC0970h = (InterfaceC0970h) entry.getValue();
            sb2.append(str2);
            if (Boolean.TRUE.equals(interfaceC0970h.get())) {
                interfaceC0970h.mo3596a().m3634o(sb2);
            } else {
                sb2.append("=");
                interfaceC0970h.mo3598c(sb2);
            }
            str = ", ";
        }
        return sb2;
    }

    @Override // p144M.InterfaceC1457h
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Map get() {
        return this.f3029a;
    }

    /* JADX INFO: renamed from: e */
    public String m3610e() {
        return mo3598c(new StringBuilder()).toString();
    }
}
