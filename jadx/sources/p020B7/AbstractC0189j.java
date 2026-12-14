package p020B7;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B7.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0189j {
    /* JADX INFO: renamed from: a */
    public static final boolean m754a(SharedPreferences prefs, SharedPreferences legacyPrefs, String key, String keychainAwareKey) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(legacyPrefs, "legacyPrefs");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(keychainAwareKey, "keychainAwareKey");
        return prefs.edit().remove(keychainAwareKey).remove(key).commit() && legacyPrefs.edit().remove(key).commit();
    }
}
