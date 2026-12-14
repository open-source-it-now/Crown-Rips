package p403h2;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: h2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6704a {

    /* JADX INFO: renamed from: a */
    a f26531a;

    /* JADX INFO: renamed from: b */
    final float f26532b;

    /* JADX INFO: renamed from: c */
    boolean f26533c;

    /* JADX INFO: renamed from: d */
    boolean f26534d;

    /* JADX INFO: renamed from: e */
    long f26535e;

    /* JADX INFO: renamed from: f */
    float f26536f;

    /* JADX INFO: renamed from: g */
    float f26537g;

    /* JADX INFO: renamed from: h2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo18401a();
    }

    public C6704a(Context context) {
        this.f26532b = ViewConfiguration.get(context).getScaledTouchSlop();
        m29450a();
    }

    /* JADX INFO: renamed from: c */
    public static C6704a m29449c(Context context) {
        return new C6704a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m29450a() {
        this.f26531a = null;
        m29453e();
    }

    /* JADX INFO: renamed from: b */
    public boolean m29451b() {
        return this.f26533c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m29452d(MotionEvent motionEvent) {
        a aVar;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f26533c = true;
            this.f26534d = true;
            this.f26535e = motionEvent.getEventTime();
            this.f26536f = motionEvent.getX();
            this.f26537g = motionEvent.getY();
        } else if (action == 1) {
            this.f26533c = false;
            if (Math.abs(motionEvent.getX() - this.f26536f) > this.f26532b || Math.abs(motionEvent.getY() - this.f26537g) > this.f26532b) {
                this.f26534d = false;
            }
            if (this.f26534d && motionEvent.getEventTime() - this.f26535e <= ViewConfiguration.getLongPressTimeout() && (aVar = this.f26531a) != null) {
                aVar.mo18401a();
            }
            this.f26534d = false;
        } else if (action != 2) {
            if (action == 3) {
                this.f26533c = false;
                this.f26534d = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f26536f) > this.f26532b || Math.abs(motionEvent.getY() - this.f26537g) > this.f26532b) {
            this.f26534d = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m29453e() {
        this.f26533c = false;
        this.f26534d = false;
    }

    /* JADX INFO: renamed from: f */
    public void m29454f(a aVar) {
        this.f26531a = aVar;
    }
}
