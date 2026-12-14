package p446k6;

import android.util.Log;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.optimove.android.optimobile.InAppDeepLinkHandlerInterface;
import p433j6.AbstractC7760a;

/* JADX INFO: renamed from: k6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7900b implements InterfaceC7905g {

    /* JADX INFO: renamed from: b */
    private static final String f30462b = "k6.b";

    /* JADX INFO: renamed from: a */
    private final InAppDeepLinkHandlerInterface.InAppButtonPress f30463a;

    public C7900b(InAppDeepLinkHandlerInterface.InAppButtonPress inAppButtonPress) {
        this.f30463a = inAppButtonPress;
    }

    @Override // p446k6.InterfaceC7905g
    /* JADX INFO: renamed from: a */
    public boolean mo34103a() {
        return false;
    }

    @Override // p446k6.InterfaceC7905g
    public WritableMap getData() {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("messageId", this.f30463a.getMessageId());
        try {
            writableNativeMap.putMap("deepLinkData", AbstractC7760a.m33794b(this.f30463a.getDeepLinkData()));
        } catch (Throwable th) {
            Log.e(f30462b, String.format("Couldn't parse deepLink data due to: %s", th.getMessage()));
        }
        if (this.f30463a.getMessageData() == null) {
            writableNativeMap.putNull("messageData");
            return writableNativeMap;
        }
        try {
            writableNativeMap.putMap("messageData", AbstractC7760a.m33794b(this.f30463a.getMessageData()));
        } catch (Throwable th2) {
            writableNativeMap.putNull("messageData");
            Log.e(f30462b, String.format("Couldn't parse message data due to: %s", th2.getMessage()));
        }
        return writableNativeMap;
    }

    @Override // p446k6.InterfaceC7905g
    public String getEventType() {
        return "in-app.deepLinkPressed";
    }
}
