package com.facebook.react.views.image;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p110J1.AbstractC1026a;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.views.image.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4890c {
    AUTO,
    RESIZE,
    SCALE,
    NONE;


    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumEntries f19416i = AbstractC8800a.m37687a(m21307a());

    /* JADX INFO: renamed from: a */
    public static final a f19410a = new a(null);

    /* JADX INFO: renamed from: com.facebook.react.views.image.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
        
            if (r2.equals("auto") == false) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0044, code lost:
        
            if (r2.equals("") == false) goto L31;
         */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final EnumC4890c m21308a(String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -934437708) {
                    if (iHashCode != 0) {
                        if (iHashCode != 3005871) {
                            if (iHashCode != 3387192) {
                                if (iHashCode == 109250890 && str.equals("scale")) {
                                    return EnumC4890c.SCALE;
                                }
                            } else if (str.equals(DevicePublicKeyStringDef.NONE)) {
                                return EnumC4890c.NONE;
                            }
                        }
                    }
                } else if (str.equals("resize")) {
                    return EnumC4890c.RESIZE;
                }
                AbstractC1026a.m3944F("ReactNative", "Invalid resize method: '" + str + "'");
                return EnumC4890c.AUTO;
            }
            return EnumC4890c.AUTO;
        }

        private a() {
        }
    }
}
