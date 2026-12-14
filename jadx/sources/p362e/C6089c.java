package p362e;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.C3312a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6089c extends AbstractC6087a {

    /* JADX INFO: renamed from: a */
    public static final a f23036a = new a(null);

    /* JADX INFO: renamed from: e.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // p362e.AbstractC6087a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo16130a(Context context, Intent input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return input;
    }

    @Override // p362e.AbstractC6087a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C3312a mo16131c(int i10, Intent intent) {
        return new C3312a(i10, intent);
    }
}
