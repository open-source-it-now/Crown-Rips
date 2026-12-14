package p333b6;

import java.util.HashMap;
import java.util.Map;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: b6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3997e extends AbstractC3224a implements InterfaceC3994b {

    /* JADX INFO: renamed from: c */
    private String f16545c = "/";

    /* JADX INFO: renamed from: d */
    private String f16546d;

    /* JADX INFO: renamed from: e */
    private String f16547e;

    public C3997e(String str, String str2) {
        this.f16546d = str;
        this.f16547e = str2;
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return "set_page_visit";
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: b */
    public Map mo12517b() {
        HashMap map = new HashMap();
        map.put("customURL", this.f16545c);
        map.put("pageTitle", this.f16546d);
        map.put("category", this.f16547e);
        return map;
    }
}
