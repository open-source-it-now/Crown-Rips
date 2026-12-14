package com.optimove.android.optimobile;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class OverlayMessagingMessage {
    private final JSONObject content;
    private final JSONObject data;

    /* JADX INFO: renamed from: id */
    private final long f22480id;
    private final MessageType type;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum MessageType {
        SESSION,
        IMMEDIATE
    }

    OverlayMessagingMessage(long j10, JSONObject jSONObject, JSONObject jSONObject2, MessageType messageType) {
        this.f22480id = j10;
        this.content = jSONObject;
        this.data = jSONObject2;
        this.type = messageType;
    }

    public JSONObject getContent() {
        return this.content;
    }

    public JSONObject getData() {
        return this.data;
    }

    public long getId() {
        return this.f22480id;
    }

    public MessageType getType() {
        return this.type;
    }
}
