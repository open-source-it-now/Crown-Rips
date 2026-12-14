package p446k6;

import com.optimove.android.optimobile.PushMessage;

/* JADX INFO: renamed from: k6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7904f extends AbstractC7902d implements InterfaceC7905g {

    /* JADX INFO: renamed from: b */
    private static final String f30467b = "k6.f";

    public C7904f(PushMessage pushMessage) {
        super(pushMessage);
    }

    @Override // p446k6.InterfaceC7905g
    /* JADX INFO: renamed from: a */
    public boolean mo34103a() {
        return false;
    }

    @Override // p446k6.AbstractC7902d
    /* JADX INFO: renamed from: b */
    protected String mo34104b() {
        return f30467b;
    }

    @Override // p446k6.InterfaceC7905g
    public String getEventType() {
        return "push.received";
    }
}
