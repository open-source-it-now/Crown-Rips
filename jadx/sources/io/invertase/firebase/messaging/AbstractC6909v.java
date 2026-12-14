package io.invertase.firebase.messaging;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import p435j8.C7780c;

/* JADX INFO: renamed from: io.invertase.firebase.messaging.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6909v {
    /* JADX INFO: renamed from: a */
    static RemoteMessage m30215a(ReadableMap readableMap) {
        RemoteMessage.Builder builder = new RemoteMessage.Builder(readableMap.getString("to"));
        if (readableMap.hasKey("ttl")) {
            builder.setTtl(readableMap.getInt("ttl"));
        }
        if (readableMap.hasKey("messageId")) {
            builder.setMessageId(readableMap.getString("messageId"));
        }
        if (readableMap.hasKey("messageType")) {
            builder.setMessageType(readableMap.getString("messageType"));
        }
        if (readableMap.hasKey("collapseKey")) {
            builder.setCollapseKey(readableMap.getString("collapseKey"));
        }
        if (readableMap.hasKey(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
            ReadableMap map = readableMap.getMap(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                builder.addData(strNextKey, map.getString(strNextKey));
            }
        }
        return builder.build();
    }

    /* JADX INFO: renamed from: b */
    public static C7780c m30216b(WritableMap writableMap, Boolean bool) {
        return new C7780c(bool.booleanValue() ? "messaging_notification_opened" : "messaging_message_received", writableMap);
    }

    /* JADX INFO: renamed from: c */
    static WritableMap m30217c(RemoteMessage.Notification notification) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (notification.getTitle() != null) {
            writableMapCreateMap.putString("title", notification.getTitle());
        }
        if (notification.getTitleLocalizationKey() != null) {
            writableMapCreateMap.putString("titleLocKey", notification.getTitleLocalizationKey());
        }
        if (notification.getTitleLocalizationArgs() != null) {
            writableMapCreateMap.putArray("titleLocArgs", Arguments.fromJavaArgs((Object[]) notification.getTitleLocalizationArgs()));
        }
        if (notification.getBody() != null) {
            writableMapCreateMap.putString("body", notification.getBody());
        }
        if (notification.getBodyLocalizationKey() != null) {
            writableMapCreateMap.putString("bodyLocKey", notification.getBodyLocalizationKey());
        }
        if (notification.getBodyLocalizationArgs() != null) {
            writableMapCreateMap.putArray("bodyLocArgs", Arguments.fromJavaArgs((Object[]) notification.getBodyLocalizationArgs()));
        }
        if (notification.getChannelId() != null) {
            writableMapCreateMap2.putString("channelId", notification.getChannelId());
        }
        if (notification.getClickAction() != null) {
            writableMapCreateMap2.putString("clickAction", notification.getClickAction());
        }
        if (notification.getColor() != null) {
            writableMapCreateMap2.putString("color", notification.getColor());
        }
        if (notification.getIcon() != null) {
            writableMapCreateMap2.putString("smallIcon", notification.getIcon());
        }
        if (notification.getImageUrl() != null) {
            writableMapCreateMap2.putString("imageUrl", notification.getImageUrl().toString());
        }
        if (notification.getLink() != null) {
            writableMapCreateMap2.putString("link", notification.getLink().toString());
        }
        if (notification.getNotificationCount() != null) {
            writableMapCreateMap2.putInt("count", notification.getNotificationCount().intValue());
        }
        if (notification.getNotificationPriority() != null) {
            writableMapCreateMap2.putInt("priority", notification.getNotificationPriority().intValue());
        }
        if (notification.getSound() != null) {
            writableMapCreateMap2.putString("sound", notification.getSound());
        }
        if (notification.getTicker() != null) {
            writableMapCreateMap2.putString("ticker", notification.getTicker());
        }
        if (notification.getVisibility() != null) {
            writableMapCreateMap2.putInt("visibility", notification.getVisibility().intValue());
        }
        writableMapCreateMap.putMap("android", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: d */
    public static C7780c m30218d(RemoteMessage remoteMessage, Boolean bool) {
        return new C7780c(bool.booleanValue() ? "messaging_notification_opened" : "messaging_message_received", m30219e(remoteMessage));
    }

    /* JADX INFO: renamed from: e */
    static WritableMap m30219e(RemoteMessage remoteMessage) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (remoteMessage.getCollapseKey() != null) {
            writableMapCreateMap.putString("collapseKey", remoteMessage.getCollapseKey());
        }
        if (remoteMessage.getFrom() != null) {
            writableMapCreateMap.putString(Constants.MessagePayloadKeys.FROM, remoteMessage.getFrom());
        }
        if (remoteMessage.getTo() != null) {
            writableMapCreateMap.putString("to", remoteMessage.getTo());
        }
        if (remoteMessage.getMessageId() != null) {
            writableMapCreateMap.putString("messageId", remoteMessage.getMessageId());
        }
        if (remoteMessage.getMessageType() != null) {
            writableMapCreateMap.putString("messageType", remoteMessage.getMessageType());
        }
        if (remoteMessage.getData().size() > 0) {
            for (Map.Entry<String, String> entry : remoteMessage.getData().entrySet()) {
                writableMapCreateMap2.putString(entry.getKey(), entry.getValue());
            }
        }
        writableMapCreateMap.putMap(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, writableMapCreateMap2);
        writableMapCreateMap.putDouble("ttl", remoteMessage.getTtl());
        writableMapCreateMap.putDouble("sentTime", remoteMessage.getSentTime());
        writableMapCreateMap.putInt("priority", remoteMessage.getPriority());
        writableMapCreateMap.putInt("originalPriority", remoteMessage.getOriginalPriority());
        if (remoteMessage.getNotification() != null) {
            writableMapCreateMap.putMap("notification", m30217c(remoteMessage.getNotification()));
        }
        return writableMapCreateMap;
    }
}
