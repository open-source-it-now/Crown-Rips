package p405h4;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6712c {

    /* JADX INFO: renamed from: c */
    public static final a f26553c = new a(null);

    /* JADX INFO: renamed from: a */
    private final EnumC6713d f26554a;

    /* JADX INFO: renamed from: b */
    private final EnumC6713d f26555b;

    /* JADX INFO: renamed from: h4.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: b */
        private final EnumC6713d m29475b(ReadableMap readableMap, String str) {
            String string;
            if (readableMap.hasKey(str) && readableMap.getType(str) == ReadableType.String && (string = readableMap.getString(str)) != null) {
                switch (string.hashCode()) {
                    case -934531685:
                        if (string.equals("repeat")) {
                            return EnumC6713d.Repeat;
                        }
                        break;
                    case -724648153:
                        if (string.equals("no-repeat")) {
                            return EnumC6713d.NoRepeat;
                        }
                        break;
                    case 108704142:
                        if (string.equals("round")) {
                            return EnumC6713d.Round;
                        }
                        break;
                    case 109637894:
                        if (string.equals("space")) {
                            return EnumC6713d.Space;
                        }
                        break;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final C6712c m29476a(ReadableMap readableMap) {
            if (readableMap == null) {
                return null;
            }
            EnumC6713d enumC6713dM29475b = m29475b(readableMap, "x");
            if (enumC6713dM29475b == null) {
                enumC6713dM29475b = EnumC6713d.Repeat;
            }
            EnumC6713d enumC6713dM29475b2 = m29475b(readableMap, "y");
            if (enumC6713dM29475b2 == null) {
                enumC6713dM29475b2 = EnumC6713d.Repeat;
            }
            return new C6712c(enumC6713dM29475b, enumC6713dM29475b2);
        }

        private a() {
        }
    }

    public C6712c(EnumC6713d x10, EnumC6713d y10) {
        Intrinsics.checkNotNullParameter(x10, "x");
        Intrinsics.checkNotNullParameter(y10, "y");
        this.f26554a = x10;
        this.f26555b = y10;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC6713d m29473a() {
        return this.f26554a;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC6713d m29474b() {
        return this.f26555b;
    }
}
