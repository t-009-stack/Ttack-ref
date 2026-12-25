package gb;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i extends f {

    /* renamed from: p, reason: collision with root package name */
    public final Set f3981p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3982q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3983r;

    /* renamed from: s, reason: collision with root package name */
    public VelocityTracker f3984s;

    /* renamed from: t, reason: collision with root package name */
    public float f3985t;

    /* renamed from: u, reason: collision with root package name */
    public float f3986u;

    public i(Context context, a aVar) {
        super(context, aVar);
        this.f3981p = j();
    }

    @Override // gb.f, gb.b
    public boolean a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 || actionMasked == 5 || actionMasked == 6 || actionMasked == 3) {
            g();
        }
        if (this.f3983r) {
            this.f3983r = false;
            g();
            i();
        }
        VelocityTracker velocityTracker = this.f3984s;
        if (velocityTracker != null) {
            velocityTracker.addMovement(this.f3952d);
        }
        boolean a10 = super.a(motionEvent);
        if (actionMasked != 1 && actionMasked != 6) {
            if (actionMasked == 3 && this.f3982q) {
                i();
                return true;
            }
        } else if (this.f3972l.size() < d() && this.f3982q) {
            i();
            return true;
        }
        return a10;
    }

    public final void h() {
        this.f3982q = true;
        if (this.f3984s == null) {
            this.f3984s = VelocityTracker.obtain();
        }
    }

    public void i() {
        this.f3982q = false;
        VelocityTracker velocityTracker = this.f3984s;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            this.f3985t = this.f3984s.getXVelocity();
            this.f3986u = this.f3984s.getYVelocity();
            this.f3984s.recycle();
            this.f3984s = null;
        }
        g();
    }

    public abstract HashSet j();
}
