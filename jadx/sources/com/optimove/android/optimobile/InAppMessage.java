package com.optimove.android.optimobile;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppMessage {
    private JSONObject badgeConfig;
    private final JSONObject content;
    private JSONObject data;
    private Date dismissedAt;
    private Date expiresAt;
    private final int inAppId;
    private final JSONObject inbox;
    private Date inboxDeletedAt;
    private String presentedWhen;
    private Date readAt;
    private Date sentAt;
    private Date updatedAt;

    InAppMessage(JSONObject jSONObject) {
        this.dismissedAt = null;
        this.expiresAt = null;
        this.inAppId = jSONObject.getInt("id");
        this.presentedWhen = jSONObject.getString("presentedWhen");
        this.data = jSONObject.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
        this.badgeConfig = jSONObject.optJSONObject("badge");
        this.content = jSONObject.getJSONObject(FirebaseAnalytics.Param.CONTENT);
        this.inbox = jSONObject.optJSONObject("inbox");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.updatedAt = simpleDateFormat.parse(jSONObject.getString("updatedAt"));
        if (!jSONObject.isNull("openedAt")) {
            this.dismissedAt = simpleDateFormat.parse(jSONObject.getString("openedAt"));
        }
        if (!jSONObject.isNull("expiresAt")) {
            this.expiresAt = simpleDateFormat.parse(jSONObject.getString("expiresAt"));
        }
        if (!jSONObject.isNull("inboxDeletedAt")) {
            this.inboxDeletedAt = simpleDateFormat.parse(jSONObject.getString("inboxDeletedAt"));
        }
        if (!jSONObject.isNull("readAt")) {
            this.readAt = simpleDateFormat.parse(jSONObject.getString("readAt"));
        }
        if (jSONObject.isNull("sentAt")) {
            return;
        }
        this.sentAt = simpleDateFormat.parse(jSONObject.getString("sentAt"));
    }

    JSONObject getBadgeConfig() {
        return this.badgeConfig;
    }

    JSONObject getContent() {
        return this.content;
    }

    JSONObject getData() {
        return this.data;
    }

    Date getDismissedAt() {
        return this.dismissedAt;
    }

    Date getExpiresAt() {
        return this.expiresAt;
    }

    int getInAppId() {
        return this.inAppId;
    }

    JSONObject getInbox() {
        return this.inbox;
    }

    Date getInboxDeletedAt() {
        return this.inboxDeletedAt;
    }

    String getPresentedWhen() {
        return this.presentedWhen;
    }

    Date getReadAt() {
        return this.readAt;
    }

    Date getSentAt() {
        return this.sentAt;
    }

    Date getUpdatedAt() {
        return this.updatedAt;
    }

    void setDismissedAt(Date date) {
        this.dismissedAt = date;
    }

    InAppMessage(int i10, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Date date) {
        this.dismissedAt = null;
        this.expiresAt = null;
        this.inAppId = i10;
        this.presentedWhen = str;
        this.content = jSONObject;
        this.data = jSONObject2;
        this.inbox = jSONObject3;
        this.readAt = date;
    }

    InAppMessage(int i10, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, Date date) {
        this.dismissedAt = null;
        this.expiresAt = null;
        this.inAppId = i10;
        this.content = jSONObject;
        this.data = jSONObject2;
        this.inbox = jSONObject3;
        this.readAt = date;
    }
}
