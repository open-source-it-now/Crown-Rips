package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.core.app.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3557u implements Iterable {

    /* JADX INFO: renamed from: a */
    private final ArrayList f13991a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final Context f13992b;

    /* JADX INFO: renamed from: androidx.core.app.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: d */
        Intent mo12809d();
    }

    private C3557u(Context context) {
        this.f13992b = context;
    }

    /* JADX INFO: renamed from: e */
    public static C3557u m14615e(Context context) {
        return new C3557u(context);
    }

    /* JADX INFO: renamed from: a */
    public C3557u m14616a(Intent intent) {
        this.f13991a.add(intent);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public C3557u m14617b(Activity activity) {
        Intent intentMo12809d = activity instanceof a ? ((a) activity).mo12809d() : null;
        if (intentMo12809d == null) {
            intentMo12809d = AbstractC3544h.m14483a(activity);
        }
        if (intentMo12809d != null) {
            ComponentName component = intentMo12809d.getComponent();
            if (component == null) {
                component = intentMo12809d.resolveActivity(this.f13992b.getPackageManager());
            }
            m14618d(component);
            m14616a(intentMo12809d);
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C3557u m14618d(ComponentName componentName) {
        int size = this.f13991a.size();
        try {
            Intent intentM14484b = AbstractC3544h.m14484b(this.f13992b, componentName);
            while (intentM14484b != null) {
                this.f13991a.add(size, intentM14484b);
                intentM14484b = AbstractC3544h.m14484b(this.f13992b, intentM14484b.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m14619f() {
        m14620g(null);
    }

    /* JADX INFO: renamed from: g */
    public void m14620g(Bundle bundle) {
        if (this.f13991a.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f13991a.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (AbstractC9471b.m40266o(this.f13992b, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f13992b.startActivity(intent);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f13991a.iterator();
    }
}
