package r3;

import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public long f7896a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseLongArray f7897b = new SparseLongArray();

    /* renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f7898c = new SparseBooleanArray();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f7899d = new ArrayList();
    public final y0.q e = new y0.q((Object) null);

    /* renamed from: f, reason: collision with root package name */
    public int f7900f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f7901g = -1;

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f7897b;
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked == 9) {
                int pointerId = motionEvent.getPointerId(0);
                if (sparseLongArray.indexOfKey(pointerId) < 0) {
                    long j7 = this.f7896a;
                    this.f7896a = 1 + j7;
                    sparseLongArray.put(pointerId, j7);
                    return;
                }
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j9 = this.f7896a;
            this.f7896a = 1 + j9;
            sparseLongArray.put(pointerId2, j9);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.f7898c.put(pointerId2, true);
            }
        }
    }

    public final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType == this.f7900f && source == this.f7901g) {
                return;
            }
            this.f7900f = toolType;
            this.f7901g = source;
            this.f7898c.clear();
            this.f7897b.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final l0.a c(android.view.MotionEvent r46, y3.t r47) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.i.c(android.view.MotionEvent, y3.t):l0.a");
    }

    public final void d(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.f7898c;
        SparseLongArray sparseLongArray = this.f7897b;
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId, false)) {
                sparseLongArray.delete(pointerId);
                sparseBooleanArray.delete(pointerId);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int keyAt = sparseLongArray.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i10 = 0;
                while (true) {
                    if (i10 < pointerCount) {
                        if (motionEvent.getPointerId(i10) == keyAt) {
                            break;
                        } else {
                            i10++;
                        }
                    } else {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(keyAt);
                        break;
                    }
                }
            }
        }
    }
}
