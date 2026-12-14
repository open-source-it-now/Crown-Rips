package p446k6;

import android.net.Uri;
import android.util.Log;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import com.optimove.android.optimobile.PushMessage;
import p433j6.AbstractC7760a;

/* JADX INFO: renamed from: k6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7902d implements InterfaceC7905g {

    /* JADX INFO: renamed from: a */
    private final PushMessage f30464a;

    protected AbstractC7902d(PushMessage pushMessage) {
        this.f30464a = pushMessage;
    }

    /* JADX INFO: renamed from: b */
    protected abstract String mo34104b();

    @Override // p446k6.InterfaceC7905g
    public WritableMap getData() {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        Uri url = this.f30464a.getUrl();
        writableNativeMap.putInt("id", this.f30464a.getId());
        writableNativeMap.putString("title", this.f30464a.getTitle());
        writableNativeMap.putString("message", this.f30464a.getMessage());
        try {
            writableNativeMap.putMap(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, AbstractC7760a.m33794b(this.f30464a.getData()));
        } catch (Throwable th) {
            writableNativeMap.putNull(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            Log.e(mo34104b(), String.format("Couldn't parse push data due to: %s", th.getMessage()));
        }
        writableNativeMap.putString(ImagesContract.URL, url != null ? url.toString() : null);
        return writableNativeMap;
    }
}
