package p381f4;

import android.view.KeyEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: f4.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6467o extends AbstractC6457e {

    /* JADX INFO: renamed from: o */
    public static final a f24927o = new a(null);

    /* JADX INFO: renamed from: p */
    private static final Lazy f24928p;

    /* JADX INFO: renamed from: q */
    private static final Lazy f24929q;

    /* JADX INFO: renamed from: i */
    private final int f24930i;

    /* JADX INFO: renamed from: j */
    private final int f24931j;

    /* JADX INFO: renamed from: k */
    private final boolean f24932k;

    /* JADX INFO: renamed from: l */
    private final boolean f24933l;

    /* JADX INFO: renamed from: m */
    private final boolean f24934m;

    /* JADX INFO: renamed from: n */
    private final boolean f24935n;

    /* JADX INFO: renamed from: f4.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final Map m27511c() {
            return (Map) AbstractC6467o.f24928p.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final Map m27512d() {
            return (Map) AbstractC6467o.f24929q.getValue();
        }

        private a() {
        }
    }

    static {
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        f24928p = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: f4.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC6467o.m27506x();
            }
        });
        f24929q = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: f4.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC6467o.m27507y();
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC6467o(int i10, int i11, KeyEvent keyEvent) {
        super(i10, i11);
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        this.f24930i = keyEvent.getKeyCode();
        this.f24931j = keyEvent.getUnicodeChar();
        this.f24932k = keyEvent.isAltPressed();
        this.f24933l = keyEvent.isCtrlPressed();
        this.f24934m = keyEvent.isMetaPressed();
        this.f24935n = keyEvent.isShiftPressed();
    }

    /* JADX INFO: renamed from: B */
    private final String m27502B() {
        String str = (String) f24927o.m27511c().get(Integer.valueOf(this.f24930i));
        return str == null ? "Unidentified" : str;
    }

    /* JADX INFO: renamed from: C */
    private final String m27503C() {
        int i10 = this.f24931j;
        if (i10 != 0 && !Character.isISOControl(i10)) {
            return String.valueOf((char) this.f24931j);
        }
        String str = (String) f24927o.m27512d().get(Integer.valueOf(this.f24930i));
        return str == null ? "Unidentified" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Map m27506x() {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a(29, "KeyA"), AbstractC8213r.m35247a(30, "KeyB"), AbstractC8213r.m35247a(31, "KeyC"), AbstractC8213r.m35247a(32, "KeyD"), AbstractC8213r.m35247a(33, "KeyE"), AbstractC8213r.m35247a(34, "KeyF"), AbstractC8213r.m35247a(35, "KeyG"), AbstractC8213r.m35247a(36, "KeyH"), AbstractC8213r.m35247a(37, "KeyI"), AbstractC8213r.m35247a(38, "KeyJ"), AbstractC8213r.m35247a(39, "KeyK"), AbstractC8213r.m35247a(40, "KeyL"), AbstractC8213r.m35247a(41, "KeyM"), AbstractC8213r.m35247a(42, "KeyN"), AbstractC8213r.m35247a(43, "KeyO"), AbstractC8213r.m35247a(44, "KeyP"), AbstractC8213r.m35247a(45, "KeyQ"), AbstractC8213r.m35247a(46, "KeyR"), AbstractC8213r.m35247a(47, "KeyS"), AbstractC8213r.m35247a(48, "KeyT"), AbstractC8213r.m35247a(49, "KeyU"), AbstractC8213r.m35247a(50, "KeyV"), AbstractC8213r.m35247a(51, "KeyW"), AbstractC8213r.m35247a(52, "KeyX"), AbstractC8213r.m35247a(53, "KeyY"), AbstractC8213r.m35247a(54, "KeyZ"), AbstractC8213r.m35247a(7, "Digit0"), AbstractC8213r.m35247a(8, "Digit1"), AbstractC8213r.m35247a(9, "Digit2"), AbstractC8213r.m35247a(10, "Digit3"), AbstractC8213r.m35247a(11, "Digit4"), AbstractC8213r.m35247a(12, "Digit5"), AbstractC8213r.m35247a(13, "Digit6"), AbstractC8213r.m35247a(14, "Digit7"), AbstractC8213r.m35247a(15, "Digit8"), AbstractC8213r.m35247a(16, "Digit9"), AbstractC8213r.m35247a(66, "Enter"), AbstractC8213r.m35247a(62, "Space"), AbstractC8213r.m35247a(61, "Tab"), AbstractC8213r.m35247a(67, "Backspace"), AbstractC8213r.m35247a(111, "Escape"), AbstractC8213r.m35247a(59, "ShiftLeft"), AbstractC8213r.m35247a(60, "ShiftRight"), AbstractC8213r.m35247a(113, "ControlLeft"), AbstractC8213r.m35247a(114, "ControlRight"), AbstractC8213r.m35247a(57, "AltLeft"), AbstractC8213r.m35247a(58, "AltRight"), AbstractC8213r.m35247a(117, "MetaLeft"), AbstractC8213r.m35247a(118, "MetaRight"), AbstractC8213r.m35247a(19, "ArrowUp"), AbstractC8213r.m35247a(20, "ArrowDown"), AbstractC8213r.m35247a(21, "ArrowLeft"), AbstractC8213r.m35247a(22, "ArrowRight"), AbstractC8213r.m35247a(23, "Enter"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final Map m27507y() {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a(66, "Enter"), AbstractC8213r.m35247a(23, "Enter"), AbstractC8213r.m35247a(62, " "), AbstractC8213r.m35247a(61, "Tab"), AbstractC8213r.m35247a(67, "Backspace"), AbstractC8213r.m35247a(111, "Escape"), AbstractC8213r.m35247a(59, "Shift"), AbstractC8213r.m35247a(60, "Shift"), AbstractC8213r.m35247a(113, "Control"), AbstractC8213r.m35247a(114, "Control"), AbstractC8213r.m35247a(57, "Alt"), AbstractC8213r.m35247a(58, "Alt"), AbstractC8213r.m35247a(117, "Meta"), AbstractC8213r.m35247a(118, "Meta"), AbstractC8213r.m35247a(19, "ArrowUp"), AbstractC8213r.m35247a(20, "ArrowDown"), AbstractC8213r.m35247a(21, "ArrowLeft"), AbstractC8213r.m35247a(22, "ArrowRight"));
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: a */
    public boolean mo18476a() {
        return false;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: h */
    protected int mo27469h() {
        return 3;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("target", m27472m());
        writableMapCreateMap.putString("key", m27503C());
        writableMapCreateMap.putString("code", m27502B());
        writableMapCreateMap.putBoolean("altKey", this.f24932k);
        writableMapCreateMap.putBoolean("ctrlKey", this.f24933l);
        writableMapCreateMap.putBoolean("metaKey", this.f24934m);
        writableMapCreateMap.putBoolean("shiftKey", this.f24935n);
        writableMapCreateMap.putDouble("timestamp", m27471l());
        return writableMapCreateMap;
    }
}
