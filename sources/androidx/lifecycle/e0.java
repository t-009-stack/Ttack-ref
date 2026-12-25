package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends h {
    final /* synthetic */ f0 this$0;

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static final class a extends h {
        final /* synthetic */ f0 this$0;

        public a(f0 f0Var) {
            this.this$0 = f0Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            s8.j.f("activity", activity);
            f0 f0Var = this.this$0;
            int i10 = f0Var.Q + 1;
            f0Var.Q = i10;
            if (i10 == 1) {
                if (f0Var.R) {
                    f0Var.U.d(n.ON_RESUME);
                    f0Var.R = false;
                } else {
                    Handler handler = f0Var.T;
                    s8.j.c(handler);
                    handler.removeCallbacks(f0Var.V);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            s8.j.f("activity", activity);
            f0 f0Var = this.this$0;
            int i10 = f0Var.P + 1;
            f0Var.P = i10;
            if (i10 == 1 && f0Var.S) {
                f0Var.U.d(n.ON_START);
                f0Var.S = false;
            }
        }
    }

    public e0(f0 f0Var) {
        this.this$0 = f0Var;
    }

    @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        s8.j.f("activity", activity);
    }

    @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        s8.j.f("activity", activity);
        f0 f0Var = this.this$0;
        int i10 = f0Var.Q - 1;
        f0Var.Q = i10;
        if (i10 == 0) {
            Handler handler = f0Var.T;
            s8.j.c(handler);
            handler.postDelayed(f0Var.V, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        s8.j.f("activity", activity);
        activity.registerActivityLifecycleCallbacks(new a(this.this$0));
    }

    @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        s8.j.f("activity", activity);
        f0 f0Var = this.this$0;
        int i10 = f0Var.P - 1;
        f0Var.P = i10;
        if (i10 == 0 && f0Var.R) {
            f0Var.U.d(n.ON_STOP);
            f0Var.S = true;
        }
    }
}
