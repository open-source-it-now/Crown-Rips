package com.google.android.play.integrity.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5378G {
    /* JADX INFO: renamed from: a */
    public static final List m23821a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC5380I abstractC5380I = (AbstractC5380I) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", abstractC5380I.mo23823a());
            bundle.putLong("event_timestamp", abstractC5380I.mo23824b());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final void m23822b(int i10, List list) {
        list.add(AbstractC5380I.m23825c(i10, System.currentTimeMillis()));
    }
}
