package com.optimove.android.optimobile;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.firebase.messaging.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class PushMessage implements Parcelable {
    public static final Parcelable.Creator<PushMessage> CREATOR = new Parcelable.Creator<PushMessage>() { // from class: com.optimove.android.optimobile.PushMessage.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushMessage createFromParcel(Parcel parcel) {
            return new PushMessage(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PushMessage[] newArray(int i10) {
            return new PushMessage[i10];
        }
    };
    private static final int DEEP_LINK_TYPE_IN_APP = 1;
    private static final int DEEP_LINK_TYPE_OVERLAY_MESSAGE = 2;
    public static final String EXTRAS_KEY = "com.optimove.push.message";
    public static final String TAG = "com.optimove.android.optimobile.PushMessage";
    private JSONArray buttons;
    private final String channel;
    private final String collapseKey;
    private JSONObject data;

    /* JADX INFO: renamed from: id */
    private final int f22482id;
    private final boolean isOverlayMessagingTrigger;
    private final String message;
    private final String pictureUrl;
    private final boolean runBackgroundHandler;
    private final String sound;
    private final int tickleId;
    private final long timeSent;
    private final String title;
    private Uri url;

    private String getChannel(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("k.channel");
        String strOptString2 = jSONObject.optString("k.notificationType");
        if (TextUtils.isEmpty(strOptString)) {
            return (TextUtils.isEmpty(strOptString2) || !strOptString2.equals("important")) ? "optimobile_ch_general" : "optimobile_ch_important";
        }
        return strOptString;
    }

    private Integer getTickleId(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("k.deepLink");
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.optInt("type", -1) != 1) {
            return -1;
        }
        try {
            return Integer.valueOf(jSONObjectOptJSONObject.getJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).getInt("id"));
        } catch (JSONException e10) {
            Optimobile.log(TAG, e10.toString());
            return -1;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public JSONArray getButtons() {
        return this.buttons;
    }

    public String getCollapseKey() {
        return this.collapseKey;
    }

    public JSONObject getData() {
        return this.data;
    }

    public int getId() {
        return this.f22482id;
    }

    public String getMessage() {
        return this.message;
    }

    public String getPictureUrl() {
        return this.pictureUrl;
    }

    public String getSound() {
        return this.sound;
    }

    public long getTimeSent() {
        return this.timeSent;
    }

    public String getTitle() {
        return this.title;
    }

    public Uri getUrl() {
        return this.url;
    }

    public boolean hasTitleAndMessage() {
        return (TextUtils.isEmpty(this.title) || TextUtils.isEmpty(this.message)) ? false : true;
    }

    boolean isOverlayMessagingTrigger(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("k.deepLink");
        return jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("type", -1) == 2;
    }

    public boolean runBackgroundHandler() {
        return this.runBackgroundHandler;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        JSONObject jSONObject = this.data;
        String string = jSONObject != null ? jSONObject.toString() : null;
        Uri uri = this.url;
        String string2 = uri != null ? uri.toString() : null;
        JSONArray jSONArray = this.buttons;
        String string3 = jSONArray != null ? jSONArray.toString() : null;
        parcel.writeInt(this.f22482id);
        parcel.writeString(this.title);
        parcel.writeString(this.message);
        parcel.writeLong(this.timeSent);
        parcel.writeInt(this.runBackgroundHandler ? 1 : 0);
        parcel.writeString(string);
        parcel.writeString(string2);
        parcel.writeInt(this.tickleId);
        parcel.writeInt(this.isOverlayMessagingTrigger ? 1 : 0);
        parcel.writeString(this.pictureUrl);
        parcel.writeString(string3);
        parcel.writeString(this.sound);
        parcel.writeString(this.collapseKey);
        parcel.writeString(this.channel);
    }

    PushMessage(int i10, String str, String str2, JSONObject jSONObject, long j10, Uri uri, boolean z10, String str3, JSONArray jSONArray, String str4, String str5) {
        this.f22482id = i10;
        this.title = str;
        this.message = str2;
        this.data = jSONObject;
        this.tickleId = getTickleId(jSONObject).intValue();
        this.isOverlayMessagingTrigger = isOverlayMessagingTrigger(jSONObject);
        this.timeSent = j10;
        this.url = uri;
        this.runBackgroundHandler = z10;
        this.pictureUrl = str3;
        this.buttons = jSONArray;
        this.sound = str4;
        this.collapseKey = str5;
        this.channel = getChannel(jSONObject);
    }

    boolean isOverlayMessagingTrigger() {
        return this.isOverlayMessagingTrigger;
    }

    int getTickleId() {
        return this.tickleId;
    }

    public String getChannel() {
        return this.channel;
    }

    private PushMessage(Parcel parcel) {
        this.f22482id = parcel.readInt();
        this.title = parcel.readString();
        this.message = parcel.readString();
        this.timeSent = parcel.readLong();
        this.runBackgroundHandler = parcel.readInt() == 1;
        String string = parcel.readString();
        if (string != null) {
            try {
                this.data = new JSONObject(string);
            } catch (JSONException unused) {
                this.data = null;
            }
        }
        String string2 = parcel.readString();
        if (string2 != null) {
            this.url = Uri.parse(string2);
        }
        this.tickleId = parcel.readInt();
        this.isOverlayMessagingTrigger = parcel.readInt() == 1;
        this.pictureUrl = parcel.readString();
        String string3 = parcel.readString();
        if (string3 != null) {
            try {
                this.buttons = new JSONArray(string3);
            } catch (JSONException unused2) {
                this.buttons = null;
            }
        }
        this.sound = parcel.readString();
        this.collapseKey = parcel.readString();
        this.channel = parcel.readString();
    }
}
