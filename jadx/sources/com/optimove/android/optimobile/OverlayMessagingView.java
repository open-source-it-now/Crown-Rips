package com.optimove.android.optimobile;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class OverlayMessagingView extends BaseMessageView {
    private static final String SDK_ACTION_OPEN_DEEP_LINK = "OPEN_DEEP_LINK";
    private OverlayMessagingMessage currentMessage;
    private final Listener listener;

    /* JADX INFO: renamed from: com.optimove.android.optimobile.OverlayMessagingView$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C58411 {

        /* JADX INFO: renamed from: $SwitchMap$com$optimove$android$optimobile$BaseMessageView$MessageCloseSource */
        static final /* synthetic */ int[] f22481x3f06fe52;

        static {
            int[] iArr = new int[BaseMessageView.MessageCloseSource.values().length];
            f22481x3f06fe52 = iArr;
            try {
                iArr[BaseMessageView.MessageCloseSource.CLIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22481x3f06fe52[BaseMessageView.MessageCloseSource.HARDWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface Listener {
        void onDismissed(OverlayMessagingMessage overlayMessagingMessage);

        void onEvents(OverlayMessagingMessage overlayMessagingMessage, List<OverlayMessagingRendererEvent> list);

        void onMessageClosed(OverlayMessagingMessage overlayMessagingMessage);

        void onViewError(OverlayMessagingMessage overlayMessagingMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class RendererCommand {
        final boolean close;
        final List<OverlayMessagingRendererEvent> events;
        final JSONArray sdkActions;

        private RendererCommand(boolean z10, List<OverlayMessagingRendererEvent> list, JSONArray jSONArray) {
            this.close = z10;
            this.events = list;
            this.sdkActions = jSONArray;
        }

        static RendererCommand parse(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            List<OverlayMessagingRendererEvent> all = OverlayMessagingRendererEvent.parseAll(jSONObject.optJSONArray("events"));
            return new RendererCommand(jSONObject.optBoolean("close", false), all.isEmpty() ? null : all, jSONObject.optJSONArray("executeSdkActions"));
        }
    }

    OverlayMessagingView(OverlayMessagingMessage overlayMessagingMessage, Activity activity, String str, Listener listener) {
        super(activity, false);
        this.currentMessage = overlayMessagingMessage;
        this.listener = listener;
        showWebView(activity, str);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m25116e(OverlayMessagingView overlayMessagingView, RendererCommand rendererCommand) {
        overlayMessagingView.getClass();
        List<OverlayMessagingRendererEvent> list = rendererCommand.events;
        if (list != null) {
            overlayMessagingView.listener.onEvents(overlayMessagingView.currentMessage, list);
        }
        if (rendererCommand.close) {
            overlayMessagingView.closeCurrentMessage(BaseMessageView.MessageCloseSource.CLIENT);
        }
        if (rendererCommand.sdkActions == null) {
            return;
        }
        for (int i10 = 0; i10 < rendererCommand.sdkActions.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = rendererCommand.sdkActions.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("type");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                strOptString.getClass();
                if (strOptString.equals(SDK_ACTION_OPEN_DEEP_LINK) && jSONObjectOptJSONObject2 != null) {
                    overlayMessagingView.openUrl(overlayMessagingView.currentActivity, jSONObjectOptJSONObject2.optString(ImagesContract.URL));
                }
            }
        }
    }

    private void openUrl(Activity activity, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(intent);
        }
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected JSONObject getCurrentMessageContent() {
        return this.currentMessage.getContent();
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onCommand(JSONObject jSONObject) {
        final RendererCommand rendererCommand = RendererCommand.parse(jSONObject);
        if (rendererCommand == null) {
            return;
        }
        this.currentActivity.runOnUiThread(new Runnable() { // from class: com.optimove.android.optimobile.E
            @Override // java.lang.Runnable
            public final void run() {
                OverlayMessagingView.m25116e(this.f22466a, rendererCommand);
            }
        });
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onMessageCloseRequested(BaseMessageView.MessageCloseSource messageCloseSource) {
        if (C58411.f22481x3f06fe52[messageCloseSource.ordinal()] != 2) {
            return;
        }
        this.listener.onDismissed(this.currentMessage);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.optimove.android.optimobile.BaseMessageView
    public void onMessageClosedByClient() {
        this.listener.onMessageClosed(this.currentMessage);
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onViewError() {
        this.listener.onViewError(this.currentMessage);
    }

    void showMessage(OverlayMessagingMessage overlayMessagingMessage) {
        if (this.currentMessage.getId() == overlayMessagingMessage.getId()) {
            return;
        }
        this.currentMessage = overlayMessagingMessage;
        sendCurrentMessageToClient();
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onExecuteActions(JSONObject jSONObject) {
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onMessageOpened() {
    }
}
