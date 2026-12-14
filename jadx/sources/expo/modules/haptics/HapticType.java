package expo.modules.haptics;

import android.view.HapticFeedbackConstants;
import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p211R6.C2160a;
import p211R6.C2163d;
import p524q8.AbstractC8800a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u001c\u001a\u00020\u001dR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001e"}, m34231d2 = {"Lexpo/modules/haptics/HapticType;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CONFIRM", "REJECT", "GESTURE_START", "GESTURE_END", "TOGGLE_ON", "TOGGLE_OFF", "CLOCK_TICK", "CONTEXT_CLICK", "DRAG_START", "KEYBOARD_TAP", "KEYBOARD_PRESS", "KEYBOARD_RELEASE", "LONG_PRESS", "VIRTUAL_KEY", "NO_HAPTICS", "SEGMENT_TICK", "SEGMENT_FREQUENT_TICK", "TEXT_HANDLE_MOVE", "VIRTUAL_KEY_RELEASE", "toHapticFeedbackType", "", "expo-haptics_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public enum HapticType implements Enumerable {
    CONFIRM("confirm"),
    REJECT("reject"),
    GESTURE_START("gesture-start"),
    GESTURE_END("gesture-end"),
    TOGGLE_ON("toggle-on"),
    TOGGLE_OFF("toggle-off"),
    CLOCK_TICK("clock-tick"),
    CONTEXT_CLICK("context-click"),
    DRAG_START("drag-start"),
    KEYBOARD_TAP("keyboard-tap"),
    KEYBOARD_PRESS("keyboard-press"),
    KEYBOARD_RELEASE("keyboard-release"),
    LONG_PRESS("long-press"),
    VIRTUAL_KEY("virtual-key"),
    NO_HAPTICS("no-haptics"),
    SEGMENT_TICK("segment-tick"),
    SEGMENT_FREQUENT_TICK("segment-frequent-tick"),
    TEXT_HANDLE_MOVE("text-handle-move"),
    VIRTUAL_KEY_RELEASE("virtual-key-release");

    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC8800a.m37687a(values());
    private final String value;

    /* JADX INFO: renamed from: expo.modules.haptics.HapticType$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C6275a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23875a;

        static {
            int[] iArr = new int[HapticType.values().length];
            try {
                iArr[HapticType.CLOCK_TICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HapticType.CONTEXT_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HapticType.KEYBOARD_TAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HapticType.LONG_PRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HapticType.VIRTUAL_KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f23875a = iArr;
        }
    }

    HapticType(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final int toHapticFeedbackType() throws C2160a, C2163d {
        try {
            return HapticFeedbackConstants.class.getDeclaredField(name()).getInt(null);
        } catch (IllegalAccessException unused) {
            throw new C2160a(this.value);
        } catch (NoSuchFieldException unused2) {
            int i10 = C6275a.f23875a[ordinal()];
            if (i10 == 1) {
                return 4;
            }
            if (i10 == 2) {
                return 6;
            }
            if (i10 == 3) {
                return 3;
            }
            if (i10 == 4) {
                return 0;
            }
            if (i10 == 5) {
                return 1;
            }
            throw new C2163d();
        }
    }
}
