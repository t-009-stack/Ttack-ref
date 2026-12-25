package m;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 extends TouchDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final View f6314a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f6315b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f6316c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f6317d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6318f;

    public b1(Rect rect, Rect rect2, View view) {
        super(rect, view);
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.e = scaledTouchSlop;
        Rect rect3 = new Rect();
        this.f6315b = rect3;
        Rect rect4 = new Rect();
        this.f6317d = rect4;
        Rect rect5 = new Rect();
        this.f6316c = rect5;
        rect3.set(rect);
        rect4.set(rect);
        int i10 = -scaledTouchSlop;
        rect4.inset(i10, i10);
        rect5.set(rect2);
        this.f6314a = view;
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z10;
        int x10 = (int) motionEvent.getX();
        int y5 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z11 = true;
        if (action != 0) {
            if (action != 1 && action != 2) {
                if (action == 3) {
                    z10 = this.f6318f;
                    this.f6318f = false;
                }
                z3 = true;
                z11 = false;
            } else {
                z10 = this.f6318f;
                if (z10 && !this.f6317d.contains(x10, y5)) {
                    z11 = z10;
                    z3 = false;
                }
            }
            z11 = z10;
            z3 = true;
        } else {
            if (this.f6315b.contains(x10, y5)) {
                this.f6318f = true;
                z3 = true;
            }
            z3 = true;
            z11 = false;
        }
        if (!z11) {
            return false;
        }
        Rect rect = this.f6316c;
        View view = this.f6314a;
        if (z3 && !rect.contains(x10, y5)) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            motionEvent.setLocation(x10 - rect.left, y5 - rect.top);
        }
        return view.dispatchTouchEvent(motionEvent);
    }
}
