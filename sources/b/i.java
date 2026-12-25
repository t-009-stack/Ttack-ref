package b;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.oxprobabillity.hardtack.MainActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final long P = SystemClock.uptimeMillis() + 10000;
    public Runnable Q;
    public boolean R;
    public final /* synthetic */ MainActivity S;

    public i(MainActivity mainActivity) {
        this.S = mainActivity;
    }

    public final void a(View view) {
        if (!this.R) {
            this.R = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        s8.j.f("runnable", runnable);
        this.Q = runnable;
        View decorView = this.S.getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        if (this.R) {
            if (s8.j.b(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
                return;
            } else {
                decorView.postInvalidate();
                return;
            }
        }
        decorView.postOnAnimation(new a3.a(3, this));
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z3;
        Runnable runnable = this.Q;
        if (runnable != null) {
            runnable.run();
            this.Q = null;
            u uVar = (u) this.S.V.getValue();
            synchronized (uVar.f549a) {
                z3 = uVar.f550b;
            }
            if (z3) {
                this.R = false;
                this.S.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        if (SystemClock.uptimeMillis() > this.P) {
            this.R = false;
            this.S.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.S.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
