package gb;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f extends b {

    /* renamed from: i, reason: collision with root package name */
    public final float f3969i;

    /* renamed from: j, reason: collision with root package name */
    public float f3970j;

    /* renamed from: k, reason: collision with root package name */
    public final e0.g f3971k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f3972l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f3973m;

    /* renamed from: n, reason: collision with root package name */
    public PointF f3974n;

    /* renamed from: o, reason: collision with root package name */
    public DisplayMetrics f3975o;

    public f(Context context, a aVar) {
        super(context, aVar);
        this.f3971k = new e0.g(9);
        this.f3972l = new ArrayList();
        this.f3973m = new HashMap();
        this.f3974n = new PointF();
        this.f3969i = ViewConfiguration.get(context).getScaledEdgeSlop();
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cf A[LOOP:1: B:28:0x00cd->B:29:0x00cf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f0  */
    @Override // gb.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.f.a(android.view.MotionEvent):boolean");
    }

    @Override // gb.b
    public boolean b(int i10) {
        if (super.b(i10) && !e()) {
            return true;
        }
        return false;
    }

    public boolean c() {
        return false;
    }

    public int d() {
        return 2;
    }

    public boolean e() {
        float f10;
        float f11 = this.f3975o.widthPixels;
        float f12 = this.f3969i;
        float f13 = f11 - f12;
        float f14 = r0.heightPixels - f12;
        ArrayList arrayList = this.f3972l;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            int findPointerIndex = this.f3952d.findPointerIndex(((Integer) obj).intValue());
            MotionEvent motionEvent = this.f3952d;
            float rawX = motionEvent.getRawX() - motionEvent.getX();
            float f15 = 0.0f;
            if (findPointerIndex < motionEvent.getPointerCount()) {
                f10 = motionEvent.getX(findPointerIndex) + rawX;
            } else {
                f10 = 0.0f;
            }
            MotionEvent motionEvent2 = this.f3952d;
            float rawY = motionEvent2.getRawY() - motionEvent2.getY();
            if (findPointerIndex < motionEvent2.getPointerCount()) {
                f15 = motionEvent2.getY(findPointerIndex) + rawY;
            }
            if (f10 < f12 || f15 < f12 || f10 > f13 || f15 > f14) {
                return true;
            }
        }
        Iterator it = this.f3973m.values().iterator();
        while (it.hasNext()) {
            if (((e) it.next()).e < this.f3970j) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        WindowManager windowManager = this.f3950b;
        if (windowManager != null) {
            this.f3975o = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(this.f3975o);
        } else {
            this.f3975o = this.f3949a.getResources().getDisplayMetrics();
        }
    }

    public abstract void g();
}
