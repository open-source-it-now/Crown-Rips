package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.datastorage.JavaDataStorageKt;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p288Y.AbstractC2895f;
import p288Y.AbstractC2898i;
import p288Y.C2892c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class HeartBeatInfoStorage {
    private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
    private static final int HEART_BEAT_COUNT_LIMIT = 30;
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static HeartBeatInfoStorage instance;
    private final JavaDataStorage firebaseDataStore;
    private static final AbstractC2895f.a GLOBAL = AbstractC2898i.m11340f("fire-global");
    private static final AbstractC2895f.a HEART_BEAT_COUNT_TAG = AbstractC2898i.m11340f("fire-count");
    private static final AbstractC2895f.a LAST_STORED_DATE = AbstractC2898i.m11341g("last-used-date");

    public HeartBeatInfoStorage(Context context, String str) {
        this.firebaseDataStore = new JavaDataStorage(context, HEARTBEAT_PREFERENCES_NAME + str);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Unit m24257a(long j10, C2892c c2892c) {
        c2892c.m11319j(GLOBAL, Long.valueOf(j10));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Unit m24258b(HeartBeatInfoStorage heartBeatInfoStorage, String str, String str2, AbstractC2895f.a aVar, C2892c c2892c) {
        heartBeatInfoStorage.getClass();
        AbstractC2895f.a aVar2 = LAST_STORED_DATE;
        if (((String) JavaDataStorageKt.getOrDefault(c2892c, aVar2, "")).equals(str)) {
            AbstractC2895f.a storedUserAgentString = heartBeatInfoStorage.getStoredUserAgentString(c2892c, str);
            if (storedUserAgentString == null || storedUserAgentString.m11328a().equals(str2)) {
                return null;
            }
            heartBeatInfoStorage.updateStoredUserAgent(c2892c, aVar, str);
            return null;
        }
        AbstractC2895f.a aVar3 = HEART_BEAT_COUNT_TAG;
        long jLongValue = ((Long) JavaDataStorageKt.getOrDefault(c2892c, aVar3, 0L)).longValue();
        if (jLongValue + 1 == 30) {
            jLongValue = heartBeatInfoStorage.cleanUpStoredHeartBeats(c2892c);
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(c2892c, aVar, new HashSet()));
        hashSet.add(str);
        c2892c.m11319j(aVar, hashSet);
        c2892c.m11319j(aVar3, Long.valueOf(jLongValue + 1));
        c2892c.m11319j(aVar2, str);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Unit m24259c(HeartBeatInfoStorage heartBeatInfoStorage, C2892c c2892c) {
        heartBeatInfoStorage.getClass();
        long j10 = 0;
        for (Map.Entry entry : c2892c.mo11312a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                AbstractC2895f.a aVar = (AbstractC2895f.a) entry.getKey();
                Set set = (Set) entry.getValue();
                String formattedDate = heartBeatInfoStorage.getFormattedDate(System.currentTimeMillis());
                if (set.contains(formattedDate)) {
                    c2892c.m11319j(aVar, AbstractC5595f.m24262a(new Object[]{formattedDate}));
                    j10++;
                } else {
                    c2892c.m11318i(aVar);
                }
            }
        }
        if (j10 == 0) {
            c2892c.m11318i(HEART_BEAT_COUNT_TAG);
            return null;
        }
        c2892c.m11319j(HEART_BEAT_COUNT_TAG, Long.valueOf(j10));
        return null;
    }

    private long cleanUpStoredHeartBeats(C2892c c2892c) {
        long jLongValue = ((Long) JavaDataStorageKt.getOrDefault(c2892c, HEART_BEAT_COUNT_TAG, 0L)).longValue();
        Set hashSet = new HashSet();
        String str = null;
        String strM11328a = "";
        for (Map.Entry entry : c2892c.mo11312a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Set<String> set = (Set) entry.getValue();
                for (String str2 : set) {
                    if (str == null || str.compareTo(str2) > 0) {
                        strM11328a = ((AbstractC2895f.a) entry.getKey()).m11328a();
                        hashSet = set;
                        str = str2;
                    }
                }
            }
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.remove(str);
        c2892c.m11319j(AbstractC2898i.m11342h(strM11328a), hashSet2);
        long j10 = jLongValue - 1;
        c2892c.m11319j(HEART_BEAT_COUNT_TAG, Long.valueOf(j10));
        return j10;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Unit m24260d(HeartBeatInfoStorage heartBeatInfoStorage, String str, C2892c c2892c) {
        heartBeatInfoStorage.getClass();
        c2892c.m11319j(LAST_STORED_DATE, str);
        heartBeatInfoStorage.removeStoredDate(c2892c, str);
        return null;
    }

    private String getFormattedDate(long j10) {
        return new Date(j10).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    private AbstractC2895f.a getStoredUserAgentString(C2892c c2892c, String str) {
        for (Map.Entry entry : c2892c.mo11312a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return AbstractC2898i.m11342h(((AbstractC2895f.a) entry.getKey()).m11328a());
                    }
                }
            }
        }
        return null;
    }

    private void removeStoredDate(C2892c c2892c, String str) {
        AbstractC2895f.a storedUserAgentString = getStoredUserAgentString(c2892c, str);
        if (storedUserAgentString == null) {
            return;
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(c2892c, storedUserAgentString, new HashSet()));
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            c2892c.m11318i(storedUserAgentString);
        } else {
            c2892c.m11319j(storedUserAgentString, hashSet);
        }
    }

    private void updateStoredUserAgent(C2892c c2892c, AbstractC2895f.a aVar, String str) {
        removeStoredDate(c2892c, str);
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(c2892c, aVar, new HashSet()));
        hashSet.add(str);
        c2892c.m11319j(aVar, hashSet);
    }

    synchronized void deleteAllHeartBeats() {
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.m24259c(this.f21907a, (C2892c) obj);
            }
        });
    }

    synchronized List<HeartBeatResult> getAllHeartBeats() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String formattedDate = getFormattedDate(System.currentTimeMillis());
            for (Map.Entry<AbstractC2895f.a, Object> entry : this.firebaseDataStore.getAllSync().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(formattedDate);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(HeartBeatResult.create(entry.getKey().m11328a(), new ArrayList(hashSet)));
                    }
                }
            }
            updateGlobalHeartBeat(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    int getHeartBeatCount() {
        return ((Long) this.firebaseDataStore.getSync(HEART_BEAT_COUNT_TAG, 0L)).intValue();
    }

    synchronized long getLastGlobalHeartBeat() {
        return ((Long) this.firebaseDataStore.getSync(GLOBAL, -1L)).longValue();
    }

    boolean isSameDateUtc(long j10, long j11) {
        return getFormattedDate(j10).equals(getFormattedDate(j11));
    }

    synchronized void postHeartBeatCleanUp() {
        final String formattedDate = getFormattedDate(System.currentTimeMillis());
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.m24260d(this.f21908a, formattedDate, (C2892c) obj);
            }
        });
    }

    synchronized boolean shouldSendGlobalHeartBeat(long j10) {
        return shouldSendSdkHeartBeat(GLOBAL, j10);
    }

    synchronized boolean shouldSendSdkHeartBeat(AbstractC2895f.a aVar, long j10) {
        if (isSameDateUtc(((Long) this.firebaseDataStore.getSync(aVar, -1L)).longValue(), j10)) {
            return false;
        }
        this.firebaseDataStore.putSync(aVar, Long.valueOf(j10));
        return true;
    }

    synchronized void storeHeartBeat(long j10, final String str) {
        final String formattedDate = getFormattedDate(j10);
        final AbstractC2895f.a aVarM11342h = AbstractC2898i.m11342h(str);
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.m24258b(this.f21903a, formattedDate, str, aVarM11342h, (C2892c) obj);
            }
        });
    }

    synchronized void updateGlobalHeartBeat(final long j10) {
        this.firebaseDataStore.editSync(new Function1() { // from class: com.google.firebase.heartbeatinfo.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HeartBeatInfoStorage.m24257a(j10, (C2892c) obj);
            }
        });
    }

    HeartBeatInfoStorage(JavaDataStorage javaDataStorage) {
        this.firebaseDataStore = javaDataStorage;
    }
}
