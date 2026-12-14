package com.google.firebase.platforminfo;

import p462l8.C8200e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class KotlinDetector {
    private KotlinDetector() {
    }

    public static String detectVersion() {
        try {
            return C8200e.f31124f.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
