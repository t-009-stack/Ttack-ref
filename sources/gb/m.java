package gb;

import android.view.MotionEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f3999a;

    public m(o oVar) {
        this.f3999a = oVar;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        o oVar = this.f3999a;
        if (oVar.b(10) && ((n) oVar.f3955h).onDoubleTap(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        o oVar = this.f3999a;
        if (oVar.b(11) && ((n) oVar.f3955h).onDoubleTapEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        o oVar = this.f3999a;
        if (oVar.b(9) && ((n) oVar.f3955h).onDown(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        o oVar = this.f3999a;
        if (oVar.b(7) && ((n) oVar.f3955h).onFling(motionEvent, motionEvent2, f10, f11)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        o oVar = this.f3999a;
        if (oVar.b(6)) {
            ((n) oVar.f3955h).onLongPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        o oVar = this.f3999a;
        if (!oVar.b(0) || !((n) oVar.f3955h).onScroll(motionEvent, motionEvent2, f10, f11)) {
            return false;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        o oVar = this.f3999a;
        if (oVar.b(8)) {
            ((n) oVar.f3955h).onShowPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        o oVar = this.f3999a;
        if (oVar.b(12) && ((n) oVar.f3955h).onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        o oVar = this.f3999a;
        if (oVar.b(5) && ((n) oVar.f3955h).onSingleTapUp(motionEvent)) {
            return true;
        }
        return false;
    }
}
