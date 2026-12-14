package com.optimove.android.optimobile;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppMessageView extends BaseMessageView {
    private static final String BUTTON_ACTION_CLOSE_MESSAGE = "closeMessage";
    private static final String BUTTON_ACTION_DEEP_LINK = "deepLink";
    private static final String BUTTON_ACTION_OPEN_URL = "openUrl";
    private static final String BUTTON_ACTION_PUSH_REGISTER = "promptPushPermission";
    private static final String BUTTON_ACTION_REQUEST_APP_STORE_RATING = "requestAppStoreRating";
    private static final String BUTTON_ACTION_TRACK_CONVERSION_EVENT = "trackConversionEvent";
    private static final String TAG = "com.optimove.android.optimobile.InAppMessageView";
    private InAppMessage currentMessage;
    private final InAppMessagePresenter presenter;
    private final String region;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class ExecutableAction {
        String channelUuid;
        JSONObject conversionEventData;
        JSONObject deepLink;
        String eventType;
        String type;
        String url;

        private ExecutableAction() {
        }

        String getChannelUuid() {
            return this.channelUuid;
        }

        JSONObject getConversionEventData() {
            return this.conversionEventData;
        }

        JSONObject getDeepLink() {
            return this.deepLink;
        }

        String getEventType() {
            return this.eventType;
        }

        String getType() {
            return this.type;
        }

        String getUrl() {
            return this.url;
        }

        void setChannelUuid(String str) {
            this.channelUuid = str;
        }

        void setConversionEventData(JSONObject jSONObject) {
            this.conversionEventData = jSONObject;
        }

        void setDeepLink(JSONObject jSONObject) {
            this.deepLink = jSONObject;
        }

        void setEventType(String str) {
            this.eventType = str;
        }

        void setType(String str) {
            this.type = str;
        }

        void setUrl(String str) {
            this.url = str;
        }
    }

    InAppMessageView(InAppMessagePresenter inAppMessagePresenter, InAppMessage inAppMessage, Activity activity, String str, String str2) {
        super(activity, true);
        this.presenter = inAppMessagePresenter;
        this.currentMessage = inAppMessage;
        this.region = str2;
        showWebView(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeActions(Activity activity, List<ExecutableAction> list) {
        for (ExecutableAction executableAction : list) {
            String type = executableAction.getType();
            type.getClass();
            if (type.equals(BUTTON_ACTION_CLOSE_MESSAGE)) {
                closeCurrentMessage(BaseMessageView.MessageCloseSource.CLIENT);
            } else if (type.equals(BUTTON_ACTION_TRACK_CONVERSION_EVENT)) {
                Optimobile.trackEventImmediately(activity, executableAction.getEventType(), executableAction.getConversionEventData());
            }
        }
        for (ExecutableAction executableAction2 : list) {
            String type2 = executableAction2.getType();
            type2.getClass();
            switch (type2) {
                case "requestAppStoreRating":
                    this.presenter.cancelCurrentPresentationQueue();
                    openPlayStore(activity);
                    return;
                case "openUrl":
                    this.presenter.cancelCurrentPresentationQueue();
                    openUrl(activity, executableAction2.getUrl());
                    return;
                case "promptPushPermission":
                    this.presenter.cancelCurrentPresentationQueue();
                    Optimobile.pushRequestDeviceToken(activity);
                    return;
                case "deepLink":
                    if (OptimoveInApp.getInstance().inAppDeepLinkHandler != null) {
                        this.presenter.cancelCurrentPresentationQueue();
                        OptimoveInApp.getInstance().inAppDeepLinkHandler.handle(activity.getApplicationContext(), new InAppDeepLinkHandlerInterface.InAppButtonPress(executableAction2.getDeepLink(), this.currentMessage.getInAppId(), this.currentMessage.getData()));
                        return;
                    }
                    return;
                default:
                    break;
            }
        }
    }

    private void openPlayStore(Activity activity) {
        String packageName = activity.getPackageName();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName));
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(intent);
            return;
        }
        intent.setData(Uri.parse("https://play.google.com/store/apps/details?" + packageName));
        activity.startActivity(intent);
    }

    private void openUrl(Activity activity, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(intent);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private List<ExecutableAction> parseButtonActionData(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                String strOptString = jSONObjectOptJSONObject.optString("type");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                ExecutableAction executableAction = new ExecutableAction();
                executableAction.setType(strOptString);
                strOptString.getClass();
                switch (strOptString) {
                    case "openUrl":
                        if (jSONObjectOptJSONObject2 == null) {
                            break;
                        } else {
                            executableAction.setUrl(jSONObjectOptJSONObject2.optString(ImagesContract.URL));
                            arrayList.add(executableAction);
                            break;
                        }
                        break;
                    case "deepLink":
                        if (jSONObjectOptJSONObject2 == null) {
                            break;
                        } else {
                            executableAction.setDeepLink(jSONObjectOptJSONObject2.optJSONObject(BUTTON_ACTION_DEEP_LINK));
                            arrayList.add(executableAction);
                            break;
                        }
                        break;
                    case "trackConversionEvent":
                        if (jSONObjectOptJSONObject2 == null) {
                            break;
                        } else {
                            String strOptString2 = jSONObjectOptJSONObject2.optString("eventType");
                            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                            executableAction.setEventType(strOptString2);
                            executableAction.setConversionEventData(jSONObjectOptJSONObject3);
                            arrayList.add(executableAction);
                            break;
                        }
                        break;
                    default:
                        arrayList.add(executableAction);
                        break;
                }
            }
        }
        return arrayList;
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected JSONObject getCurrentMessageContent() {
        JSONObject content = this.currentMessage.getContent();
        String str = this.region;
        if (str != null) {
            try {
                content.put("region", str);
                return content;
            } catch (JSONException unused) {
                Log.w(TAG, "Could not pass region to In-App renderer");
            }
        }
        return content;
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onExecuteActions(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        final List<ExecutableAction> buttonActionData = parseButtonActionData(jSONObject);
        this.currentActivity.runOnUiThread(new Runnable() { // from class: com.optimove.android.optimobile.s
            @Override // java.lang.Runnable
            public final void run() {
                InAppMessageView inAppMessageView = this.f22514a;
                inAppMessageView.executeActions(inAppMessageView.currentActivity, buttonActionData);
            }
        });
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onMessageCloseRequested(BaseMessageView.MessageCloseSource messageCloseSource) {
        InAppMessageService.handleMessageClosed(this.currentActivity, this.currentMessage);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.optimove.android.optimobile.BaseMessageView
    public void onMessageClosedByClient() {
        this.presenter.messageClosed();
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onMessageOpened() {
        InAppMessageService.handleMessageOpened(this.currentActivity, this.currentMessage);
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onViewError() {
        this.presenter.onViewError();
    }

    void showMessage(InAppMessage inAppMessage) {
        if (this.currentMessage.getInAppId() == inAppMessage.getInAppId()) {
            return;
        }
        this.currentMessage = inAppMessage;
        sendCurrentMessageToClient();
    }

    @Override // com.optimove.android.optimobile.BaseMessageView
    protected void onCommand(JSONObject jSONObject) {
    }
}
