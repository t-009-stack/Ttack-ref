package gb;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4001a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4002b;

    public /* synthetic */ p(int i10, Object obj) {
        this.f4001a = i10;
        this.f4002b = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.f4001a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.f("e", motionEvent);
                motionEvent.getX();
                motionEvent.getY();
                return true;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        switch (this.f4001a) {
            case 0:
                if (motionEvent.getActionMasked() == 0) {
                    q qVar = (q) this.f4002b;
                    qVar.f4004w = true;
                    qVar.f4005x = new PointF(motionEvent.getX(), motionEvent.getY());
                }
                return true;
            default:
                return super.onDoubleTapEvent(motionEvent);
        }
    }
}
