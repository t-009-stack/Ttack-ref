package gb;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends b {

    /* renamed from: i, reason: collision with root package name */
    public final GestureDetector f4000i;

    public o(Context context, a aVar) {
        super(context, aVar);
        this.f4000i = new GestureDetector(context, new m(this));
    }

    @Override // gb.b
    public final boolean a(MotionEvent motionEvent) {
        return this.f4000i.onTouchEvent(motionEvent);
    }
}
