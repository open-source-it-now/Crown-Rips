package p306Z5;

import com.optimove.android.main.sdk_configs.reused_configs.EventConfigs;
import com.optimove.android.optistream.C5886b;
import com.optimove.android.optistream.OptistreamEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p282X5.C2826e;
import p319a6.AbstractC3224a;
import p420i6.C6842c;

/* JADX INFO: renamed from: Z5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3142a extends AbstractC3144c {

    /* JADX INFO: renamed from: b */
    private final C5886b f11194b;

    /* JADX INFO: renamed from: c */
    private final C6842c f11195c;

    /* JADX INFO: renamed from: d */
    private final Map f11196d;

    /* JADX INFO: renamed from: e */
    private final boolean f11197e;

    /* JADX INFO: renamed from: f */
    private final boolean f11198f;

    /* JADX INFO: renamed from: g */
    private final C2826e f11199g;

    public C3142a(Map map, C5886b c5886b, C6842c c6842c, C2826e c2826e, boolean z10, boolean z11) {
        this.f11196d = map;
        this.f11194b = c5886b;
        this.f11195c = c6842c;
        this.f11199g = c2826e;
        this.f11197e = z10;
        this.f11198f = z11;
    }

    @Override // p306Z5.AbstractC3144c
    /* JADX INFO: renamed from: a */
    public void mo12242a(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC3224a abstractC3224a = (AbstractC3224a) it.next();
            EventConfigs eventConfigs = (EventConfigs) this.f11196d.get(abstractC3224a.mo12516a());
            OptistreamEvent optistreamEventM11052a = this.f11199g.m11052a(abstractC3224a, this.f11198f);
            arrayList2.add(optistreamEventM11052a);
            if (eventConfigs != null && this.f11197e && eventConfigs.m25088b() && !this.f11198f) {
                arrayList.add(optistreamEventM11052a);
            }
        }
        if (!arrayList.isEmpty()) {
            this.f11195c.m29927e(arrayList);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.f11194b.m25160i(arrayList2);
    }
}
