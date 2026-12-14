package com.optimove.android.optimobile;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class InAppInboxItem {
    private final int DEFAULT_IMAGE_WIDTH = 300;
    private Date availableFrom;
    private Date availableTo;
    private JSONObject data;
    private Date dismissedAt;

    /* JADX INFO: renamed from: id */
    private int f22471id;
    private String imagePath;
    private String mediaBaseUrl;
    private Date readAt;
    private Date sentAt;
    private String subtitle;
    private String title;

    InAppInboxItem() {
    }

    public Date getAvailableFrom() {
        return this.availableFrom;
    }

    public Date getAvailableTo() {
        return this.availableTo;
    }

    public JSONObject getData() {
        return this.data;
    }

    public Date getDismissedAt() {
        return this.dismissedAt;
    }

    public int getId() {
        return this.f22471id;
    }

    public URL getImageUrl() {
        return getImageUrl(300);
    }

    public Date getSentAt() {
        return this.sentAt;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isRead() {
        return this.readAt != null;
    }

    void setAvailableFrom(Date date) {
        this.availableFrom = date;
    }

    void setAvailableTo(Date date) {
        this.availableTo = date;
    }

    void setData(JSONObject jSONObject) {
        this.data = jSONObject;
    }

    void setDismissedAt(Date date) {
        this.dismissedAt = date;
    }

    void setId(int i10) {
        this.f22471id = i10;
    }

    void setImagePath(String str) {
        this.imagePath = str;
    }

    void setMediaBaseUrl(String str) {
        this.mediaBaseUrl = str;
    }

    void setReadAt(Date date) {
        this.readAt = date;
    }

    void setSentAt(Date date) {
        this.sentAt = date;
    }

    void setSubtitle(String str) {
        this.subtitle = str;
    }

    void setTitle(String str) {
        this.title = str;
    }

    public URL getImageUrl(int i10) {
        String str;
        if (i10 > 0 && (str = this.imagePath) != null) {
            try {
                return MediaHelper.getCompletePictureUrl(this.mediaBaseUrl, str, i10);
            } catch (MalformedURLException unused) {
            }
        }
        return null;
    }
}
