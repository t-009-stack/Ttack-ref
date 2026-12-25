package y3;

import android.view.MotionEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public static final w1 f9851a = new Object();

    public final boolean a(MotionEvent motionEvent, int i10) {
        if ((Float.floatToRawIntBits(motionEvent.getRawX(i10)) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY(i10)) & Integer.MAX_VALUE) < 2139095040) {
            return true;
        }
        return false;
    }
}
