package m;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements View.OnTouchListener {
    public final /* synthetic */ m0 P;

    public j0(m0 m0Var) {
        this.P = m0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        m0 m0Var = this.P;
        g0 g0Var = m0Var.f6387c0;
        Handler handler = m0Var.f6391g0;
        r rVar = m0Var.f6395k0;
        int action = motionEvent.getAction();
        int x10 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        if (action == 0 && rVar != null && rVar.isShowing() && x10 >= 0 && x10 < rVar.getWidth() && y5 >= 0 && y5 < rVar.getHeight()) {
            handler.postDelayed(g0Var, 250L);
            return false;
        }
        if (action == 1) {
            handler.removeCallbacks(g0Var);
            return false;
        }
        return false;
    }
}
