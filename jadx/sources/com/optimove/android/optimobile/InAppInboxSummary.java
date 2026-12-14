package com.optimove.android.optimobile;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class InAppInboxSummary {
    private final int totalCount;
    private final int unreadCount;

    InAppInboxSummary(int i10, int i11) {
        this.totalCount = i10;
        this.unreadCount = i11;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public int getUnreadCount() {
        return this.unreadCount;
    }
}
