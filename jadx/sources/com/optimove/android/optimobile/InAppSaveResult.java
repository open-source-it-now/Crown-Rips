package com.optimove.android.optimobile;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppSaveResult {
    List<Integer> deletedIds;
    List<Integer> deliveredIds;
    boolean inboxUpdated;
    List<InAppMessage> itemsToPresent;

    InAppSaveResult(List<InAppMessage> list, List<Integer> list2, List<Integer> list3, boolean z10) {
        this.itemsToPresent = list;
        this.deliveredIds = list2;
        this.deletedIds = list3;
        this.inboxUpdated = z10;
    }

    List<Integer> getDeletedIds() {
        return this.deletedIds;
    }

    List<Integer> getDeliveredIds() {
        return this.deliveredIds;
    }

    List<InAppMessage> getItemsToPresent() {
        return this.itemsToPresent;
    }

    boolean wasInboxUpdated() {
        return this.inboxUpdated;
    }
}
