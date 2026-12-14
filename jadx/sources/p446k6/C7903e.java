package p446k6;

import com.facebook.react.bridge.WritableMap;
import com.optimove.android.optimobile.PushMessage;

/* JADX INFO: renamed from: k6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7903e extends AbstractC7902d implements InterfaceC7905g {

    /* JADX INFO: renamed from: c */
    private static final String f30465c = "k6.e";

    /* JADX INFO: renamed from: b */
    private final String f30466b;

    public C7903e(PushMessage pushMessage, String str) {
        super(pushMessage);
        this.f30466b = str;
    }

    @Override // p446k6.InterfaceC7905g
    /* JADX INFO: renamed from: a */
    public boolean mo34103a() {
        return true;
    }

    @Override // p446k6.AbstractC7902d
    /* JADX INFO: renamed from: b */
    protected String mo34104b() {
        return f30465c;
    }

    @Override // p446k6.AbstractC7902d, p446k6.InterfaceC7905g
    public WritableMap getData() {
        WritableMap data = super.getData();
        String str = this.f30466b;
        if (str != null) {
            data.putString("actionId", str);
            return data;
        }
        data.putNull("actionId");
        return data;
    }

    @Override // p446k6.InterfaceC7905g
    public String getEventType() {
        return "push.opened";
    }
}
