package org.maplibre.android.maps;

import a8.u0;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import org.maplibre.android.MapLibre;
import org.maplibre.android.annotations.Marker;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements gb.n {

    /* renamed from: a, reason: collision with root package name */
    public final float f7395a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f7396b;

    public l(n nVar, float f10) {
        this.f7396b = nVar;
        this.f7395a = f10;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        n nVar = this.f7396b;
        if (actionMasked == 0) {
            nVar.f7416n = new PointF(motionEvent.getX(), motionEvent.getY());
            gb.d dVar = (gb.d) nVar.f7417o.f3948h;
            dVar.f3954g = false;
            if (dVar.f3982q) {
                dVar.f3983r = true;
            }
            nVar.f7422t = true;
        }
        if (motionEvent.getActionMasked() == 1) {
            float abs = Math.abs(motionEvent.getX() - nVar.f7416n.x);
            float abs2 = Math.abs(motionEvent.getY() - nVar.f7416n.y);
            float f10 = this.f7395a;
            if (abs <= f10 && abs2 <= f10) {
                n0 n0Var = nVar.f7406c;
                if (n0Var.f7435m && n0Var.f7438p) {
                    PointF pointF = nVar.f7415m;
                    if (pointF != null) {
                        nVar.f7416n = pointF;
                    }
                    nVar.h(true, nVar.f7416n, false);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        double d10;
        double d11;
        n nVar = this.f7396b;
        m0 m0Var = nVar.f7404a;
        n0 n0Var = nVar.f7406c;
        if (n0Var.f7436n && n0Var.f7442t) {
            float f12 = n0Var.f7432j;
            double hypot = Math.hypot(f10 / f12, f11 / f12);
            n0Var.getClass();
            if (hypot >= 1000) {
                double f13 = m0Var.f();
                if (f13 != 0.0d) {
                    d10 = f13 / 10.0d;
                } else {
                    d10 = 0.0d;
                }
                n0Var.getClass();
                long j7 = (long) (((hypot / 7.0d) / (d10 + 1.5d)) + 150);
                float f14 = (float) j7;
                double d12 = ((f10 * f14) * 0.28d) / 1000.0d;
                double d13 = ((f14 * f11) * 0.28d) / 1000.0d;
                if (!n0Var.f7437o) {
                    if (Math.abs(Math.toDegrees(Math.atan(d12 / d13))) > 75.0d) {
                        return false;
                    }
                    d11 = 0.0d;
                } else {
                    d11 = d12;
                }
                m0Var.c();
                Iterator it = nVar.f7410h.iterator();
                while (it.hasNext()) {
                    ((org.maplibre.android.location.j) it.next()).f7177a.e(8, null, 750L, null, null, null);
                }
                nVar.e.c(1);
                nVar.f7404a.h(d11, d13, j7);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        n nVar = this.f7396b;
        Iterator it = nVar.f7409g.iterator();
        while (it.hasNext() && !((u) it.next()).a(nVar.f7405b.a(pointF))) {
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        n nVar = this.f7396b;
        b bVar = nVar.f7407d;
        a aVar = bVar.f7320b;
        ArrayList arrayList = bVar.e;
        aVar.getClass();
        float f10 = pointF.x;
        float f11 = (int) (0 * 1.5d);
        float f12 = pointF.y;
        RectF rectF = new RectF(f10 - f11, f12 - f11, f10 + f11, f12 + f11);
        u0 u0Var = bVar.f7326i;
        NativeMapView nativeMapView = (NativeMapView) ((g0) u0Var.R);
        nativeMapView.getClass();
        float f13 = rectF.left;
        float f14 = nativeMapView.e;
        long[] C = nativeMapView.C(new RectF(f13 / f14, rectF.top / f14, rectF.right / f14, rectF.bottom / f14));
        ArrayList arrayList2 = new ArrayList(C.length);
        for (long j7 : C) {
            arrayList2.add(Long.valueOf(j7));
        }
        ArrayList arrayList3 = new ArrayList(C.length);
        y0.q qVar = (y0.q) u0Var.Q;
        ArrayList arrayList4 = new ArrayList();
        for (int i10 = 0; i10 < qVar.e(); i10++) {
            arrayList4.add((ab.a) qVar.a(qVar.b(i10)));
        }
        int size = arrayList4.size();
        for (int i11 = 0; i11 < size; i11++) {
            ab.a aVar2 = (ab.a) arrayList4.get(i11);
            if ((aVar2 instanceof Marker) && arrayList2.contains(Long.valueOf(aVar2.P))) {
                arrayList3.add((Marker) aVar2);
            }
        }
        ArrayList arrayList5 = new ArrayList(arrayList3);
        v vVar = bVar.f7323f;
        new Rect();
        new RectF();
        new RectF();
        h0 h0Var = vVar.f7458c;
        float f15 = MapLibre.getApplicationContext().getResources().getDisplayMetrics().density;
        Iterator it = arrayList5.iterator();
        if (!it.hasNext()) {
            if (-1 != -1) {
                Marker marker = (Marker) ((ab.a) ((y0.q) bVar.f7324g.f7316a).a(-1L));
                if (!arrayList.contains(marker)) {
                    a aVar3 = bVar.f7321c;
                    if (!arrayList.contains(marker)) {
                        aVar3.getClass();
                        bVar.a();
                        if (marker != null && (!TextUtils.isEmpty(null) || !TextUtils.isEmpty(null))) {
                            v vVar2 = bVar.f7323f;
                            f0 f0Var = bVar.f7319a;
                            marker.getClass();
                            vVar2.f7465k.f7321c.getClass();
                            f0Var.getContext().getClass();
                            throw null;
                        }
                        arrayList.add(marker);
                        return true;
                    }
                } else if (arrayList.contains(marker)) {
                    if (!marker.Q) {
                        arrayList.remove(marker);
                        return true;
                    }
                    throw null;
                }
            } else {
                float dimension = MapLibre.getApplicationContext().getResources().getDimension(2131099749);
                float f16 = pointF.x;
                float f17 = pointF.y;
                RectF rectF2 = new RectF(f16 - dimension, f17 - dimension, f16 + dimension, f17 + dimension);
                h0 h0Var2 = bVar.f7325h;
                NativeMapView nativeMapView2 = (NativeMapView) ((g0) h0Var2.f7374b);
                nativeMapView2.getClass();
                float f18 = rectF2.left;
                float f19 = nativeMapView2.e;
                long[] F = nativeMapView2.F(new RectF(f18 / f19, rectF2.top / f19, rectF2.right / f19, rectF2.bottom / f19));
                ArrayList arrayList6 = new ArrayList();
                for (long j9 : F) {
                    ab.a aVar4 = (ab.a) ((y0.q) h0Var2.f7373a).a(j9);
                    if (aVar4 != null) {
                        arrayList6.add(aVar4);
                    }
                }
                if (arrayList6.size() > 0) {
                }
                if (nVar.f7406c.f7446x) {
                    bVar.a();
                }
                Iterator it2 = nVar.f7408f.iterator();
                while (it2.hasNext() && !((t) it2.next()).a(nVar.f7405b.a(pointF))) {
                }
            }
            return true;
        }
        h0Var.e(((Marker) it.next()).a());
        throw null;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        this.f7396b.f7404a.c();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
