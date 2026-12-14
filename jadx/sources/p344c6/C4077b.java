package p344c6;

import com.optimove.android.main.sdk_configs.reused_configs.EventConfigs;
import java.util.HashMap;
import java.util.Map;
import p319a6.AbstractC3224a;
import p396g6.InterfaceC6687f;

/* JADX INFO: renamed from: c6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C4077b extends AbstractC3224a {

    /* JADX INFO: renamed from: c */
    protected AbstractC3224a f16768c;

    /* JADX INFO: renamed from: d */
    protected Map f16769d;

    /* JADX INFO: renamed from: e */
    private int f16770e;

    public C4077b(AbstractC3224a abstractC3224a, int i10) {
        super(abstractC3224a.m12519d(), abstractC3224a.m12518c());
        this.f16768c = abstractC3224a;
        this.f16770e = i10;
        m18466g();
    }

    /* JADX INFO: renamed from: e */
    private Map m18465e(EventConfigs eventConfigs) {
        int i10;
        int i11;
        int i12;
        HashMap map = new HashMap(4);
        Map mapM25087a = eventConfigs.m25087a();
        if (mapM25087a.containsKey("event_native_mobile") && (i12 = this.f16770e) > 0) {
            this.f16770e = i12 - 1;
            map.put("event_native_mobile", Boolean.TRUE);
        }
        if (mapM25087a.containsKey("event_platform") && (i11 = this.f16770e) > 0) {
            this.f16770e = i11 - 1;
            map.put("event_platform", "Android");
        }
        if (mapM25087a.containsKey("event_device_type") && (i10 = this.f16770e) > 0) {
            this.f16770e = i10 - 1;
            map.put("event_device_type", "Mobile");
        }
        if (mapM25087a.containsKey("event_os") && this.f16770e > 0) {
            map.put("event_os", InterfaceC6687f.f26178b);
        }
        return map;
    }

    /* JADX INFO: renamed from: g */
    private void m18466g() {
        this.f16769d = new HashMap();
        Map mapMo12517b = this.f16768c.mo12517b();
        if (mapMo12517b == null) {
            return;
        }
        for (String str : mapMo12517b.keySet()) {
            Object obj = mapMo12517b.get(str);
            if (obj instanceof String) {
                this.f16769d.put(str, obj.toString().trim());
            } else {
                this.f16769d.put(str, obj);
            }
        }
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return this.f16768c.mo12516a();
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: b */
    public Map mo12517b() {
        return this.f16769d;
    }

    /* JADX INFO: renamed from: f */
    public void m18467f(EventConfigs eventConfigs) {
        this.f16769d.putAll(m18465e(eventConfigs));
    }

    public C4077b(AbstractC3224a abstractC3224a, EventConfigs eventConfigs, int i10) {
        super(abstractC3224a.m12519d(), abstractC3224a.m12518c());
        this.f16768c = abstractC3224a;
        this.f16770e = i10;
        m18466g();
        m18467f(eventConfigs);
    }
}
