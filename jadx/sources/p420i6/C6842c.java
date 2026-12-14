package p420i6;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.C5671d;
import com.optimove.android.main.sdk_configs.configs.RealtimeConfigs;
import com.optimove.android.optistream.OptistreamEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p369e6.C6168a;
import p383f6.AbstractC6483d;

/* JADX INFO: renamed from: i6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6842c {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f27102a;

    /* JADX INFO: renamed from: b */
    private final C6168a f27103b;

    /* JADX INFO: renamed from: c */
    private final RealtimeConfigs f27104c;

    /* JADX INFO: renamed from: d */
    private final C5671d f27105d = new C5671d();

    public C6842c(C6168a c6168a, RealtimeConfigs realtimeConfigs, Context context) {
        this.f27103b = c6168a;
        this.f27102a = context.getSharedPreferences("com.optimove.sdk.realtime_shared_pref", 0);
        this.f27104c = realtimeConfigs;
    }

    /* JADX INFO: renamed from: c */
    private void m29925c(final List list) {
        this.f27103b.m26456f(this.f27104c.m25084a(), new C5671d().m24335r(list)).m26461d(new C6168a.e() { // from class: i6.a
            @Override // p369e6.C6168a.e
            /* JADX INFO: renamed from: a */
            public final void mo25065a(Object obj) {
                this.f27099a.f27102a.edit().remove("failed_set_user_event_key").remove("failed_set_email_event_key").apply();
            }
        }).m26460b(new C6168a.b() { // from class: i6.b
            @Override // p369e6.C6168a.b
            /* JADX INFO: renamed from: a */
            public final void mo25066a(Exception exc) {
                this.f27100a.m29926d(exc, list);
            }
        }).m26459a("%s", "reportEvent").mo26458c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m29926d(Exception exc, List list) {
        AbstractC6483d.m27584c("Events dispatching to RT failed - %s", exc.getMessage());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OptistreamEvent optistreamEvent = (OptistreamEvent) it.next();
            if (optistreamEvent.m25129c().equals("set_user_id_event")) {
                this.f27102a.edit().putString("failed_set_user_event_key", this.f27105d.m24335r(optistreamEvent)).apply();
            }
            if (optistreamEvent.m25129c().equals("set_email_event")) {
                this.f27102a.edit().putString("failed_set_email_event_key", this.f27105d.m24335r(optistreamEvent)).apply();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m29927e(List list) {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z10 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            OptistreamEvent optistreamEvent = (OptistreamEvent) it.next();
            if (optistreamEvent.m25129c().equals("set_user_id_event")) {
                z10 = true;
            } else if (optistreamEvent.m25129c().equals("set_email_event")) {
                z11 = true;
            }
        }
        if (!z10 && (string2 = this.f27102a.getString("failed_set_user_event_key", null)) != null) {
            arrayList.add((OptistreamEvent) this.f27105d.m24327i(string2, OptistreamEvent.class));
        }
        if (!z11 && (string = this.f27102a.getString("failed_set_email_event_key", null)) != null) {
            arrayList.add((OptistreamEvent) this.f27105d.m24327i(string, OptistreamEvent.class));
        }
        arrayList.addAll(list);
        m29925c(arrayList);
    }
}
