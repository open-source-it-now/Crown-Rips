package p333b6;

import java.util.HashMap;
import java.util.Map;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: b6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3998f extends AbstractC3224a implements InterfaceC3994b {

    /* JADX INFO: renamed from: c */
    private String f16548c;

    /* JADX INFO: renamed from: d */
    private String f16549d;

    /* JADX INFO: renamed from: e */
    private String f16550e;

    public C3998f(String str, String str2, String str3) {
        this.f16548c = str;
        this.f16549d = str2;
        this.f16550e = str3;
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return "set_user_id_event";
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: b */
    public Map mo12517b() {
        HashMap map = new HashMap();
        map.put("originalVisitorId", this.f16548c);
        map.put("userId", this.f16549d);
        map.put("updatedVisitorId", this.f16550e);
        return map;
    }
}
