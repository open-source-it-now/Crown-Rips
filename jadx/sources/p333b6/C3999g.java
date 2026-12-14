package p333b6;

import com.facebook.imageutils.JfifUtil;
import java.util.HashMap;
import java.util.Map;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: b6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3999g extends AbstractC3224a implements InterfaceC3994b {

    /* JADX INFO: renamed from: c */
    private String f16551c;

    public C3999g(String str) {
        this.f16551c = str;
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return "user_agent_header_event";
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: b */
    public Map mo12517b() {
        HashMap map = new HashMap();
        if (this.f16551c.length() <= 255) {
            map.put("user_agent_header1", this.f16551c);
            return map;
        }
        map.put("user_agent_header1", this.f16551c.substring(0, JfifUtil.MARKER_FIRST_BYTE));
        map.put("user_agent_header2", this.f16551c.substring(JfifUtil.MARKER_FIRST_BYTE));
        return map;
    }
}
