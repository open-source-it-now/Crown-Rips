package com.google.android.recaptcha.internal;

import okhttp3.internal.p502ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzqx implements zzsr {
    static final zzsr zza = new zzqx();

    private zzqx() {
    }

    @Override // com.google.android.recaptcha.internal.zzsr
    public final boolean zza(int i10) {
        zzqy zzqyVar;
        zzqy zzqyVar2 = zzqy.EDITION_UNKNOWN;
        if (i10 == 0) {
            zzqyVar = zzqy.EDITION_UNKNOWN;
        } else if (i10 == 1) {
            zzqyVar = zzqy.EDITION_1_TEST_ONLY;
        } else if (i10 == 2) {
            zzqyVar = zzqy.EDITION_2_TEST_ONLY;
        } else if (i10 == 900) {
            zzqyVar = zzqy.EDITION_LEGACY;
        } else if (i10 != Integer.MAX_VALUE) {
            switch (i10) {
                case 998:
                    zzqyVar = zzqy.EDITION_PROTO2;
                    break;
                case 999:
                    zzqyVar = zzqy.EDITION_PROTO3;
                    break;
                case 1000:
                    zzqyVar = zzqy.EDITION_2023;
                    break;
                case WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY /* 1001 */:
                    zzqyVar = zzqy.EDITION_2024;
                    break;
                default:
                    switch (i10) {
                        case 99997:
                            zzqyVar = zzqy.EDITION_99997_TEST_ONLY;
                            break;
                        case 99998:
                            zzqyVar = zzqy.EDITION_99998_TEST_ONLY;
                            break;
                        case 99999:
                            zzqyVar = zzqy.EDITION_99999_TEST_ONLY;
                            break;
                        default:
                            zzqyVar = null;
                            break;
                    }
                    break;
            }
        } else {
            zzqyVar = zzqy.EDITION_MAX;
        }
        return zzqyVar != null;
    }
}
