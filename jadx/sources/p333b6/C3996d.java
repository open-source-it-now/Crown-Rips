package p333b6;

import com.google.android.gms.common.Scopes;
import java.util.HashMap;
import java.util.Map;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: b6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3996d extends AbstractC3224a implements InterfaceC3994b {

    /* JADX INFO: renamed from: c */
    private String f16544c;

    public C3996d(String str) {
        this.f16544c = str;
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return "set_email_event";
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: b */
    public Map mo12517b() {
        HashMap map = new HashMap();
        map.put(Scopes.EMAIL, this.f16544c);
        return map;
    }
}
