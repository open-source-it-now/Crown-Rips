package p344c6;

import java.util.HashMap;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: c6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C4076a extends C4077b {

    /* JADX INFO: renamed from: f */
    private String f16767f;

    public C4076a(AbstractC3224a abstractC3224a, int i10) {
        super(abstractC3224a, i10);
        this.f16767f = abstractC3224a.mo12516a().trim().toLowerCase().replace(" ", "_");
        HashMap map = new HashMap(this.f16769d.size());
        for (String str : this.f16769d.keySet()) {
            map.put(str.trim().toLowerCase().replace(" ", "_"), this.f16769d.get(str));
        }
        this.f16769d = map;
    }

    @Override // p344c6.C4077b, p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return this.f16767f;
    }
}
