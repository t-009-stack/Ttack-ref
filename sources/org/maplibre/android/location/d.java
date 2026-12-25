package org.maplibre.android.location;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.location.Location;
import android.util.SparseArray;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public final h0 f7151b;

    /* renamed from: c, reason: collision with root package name */
    public Location f7152c;

    /* renamed from: g, reason: collision with root package name */
    public float f7155g;

    /* renamed from: h, reason: collision with root package name */
    public final e0.g f7156h;

    /* renamed from: i, reason: collision with root package name */
    public final e0.g f7157i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7158j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f7159k;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f7150a = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public float f7153d = -1.0f;
    public float e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    public long f7154f = -1;

    /* renamed from: l, reason: collision with root package name */
    public final int f7160l = Integer.MAX_VALUE;

    /* renamed from: m, reason: collision with root package name */
    public final SparseArray f7161m = new SparseArray();

    public d(h0 h0Var, e0.g gVar, e0.g gVar2) {
        this.f7151b = h0Var;
        this.f7156h = gVar2;
        this.f7157i = gVar;
    }

    public static Float[] f(Float f10, Location[] locationArr) {
        int length = locationArr.length + 1;
        Float[] fArr = new Float[length];
        fArr[0] = Float.valueOf(((f10.floatValue() % 360.0f) + 360.0f) % 360.0f);
        for (int i10 = 1; i10 < length; i10++) {
            int i11 = i10 - 1;
            fArr[i10] = Float.valueOf(f2.a.J(locationArr[i11].getBearing(), fArr[i11].floatValue()));
        }
        return fArr;
    }

    public final void a(int i10) {
        b0 b0Var = (b0) this.f7150a.get(i10);
        if (b0Var != null) {
            b0Var.cancel();
            b0Var.removeAllUpdateListeners();
            b0Var.removeAllListeners();
        }
    }

    public final void b(float f10, float f11, int i10) {
        c(i10, new Float[]{Float.valueOf(f10), Float.valueOf(f11)});
    }

    public final void c(int i10, Float[] fArr) {
        a(i10);
        a0 a0Var = (a0) this.f7161m.get(i10);
        if (a0Var != null) {
            this.f7156h.getClass();
            this.f7150a.put(i10, new b0(fArr, a0Var, this.f7160l));
        }
    }

    public final void d(int i10, LatLng[] latLngArr) {
        a(i10);
        a0 a0Var = (a0) this.f7161m.get(i10);
        if (a0Var != null) {
            this.f7156h.getClass();
            this.f7150a.put(i10, new b0(latLngArr, a0Var, this.f7160l));
        }
    }

    public final void e(float f10, boolean z3) {
        float f11;
        long j7;
        if (this.f7153d < 0.0f) {
            this.f7153d = f10;
        }
        b0 b0Var = (b0) this.f7150a.get(6);
        if (b0Var != null) {
            f11 = ((Float) b0Var.getAnimatedValue()).floatValue();
        } else {
            f11 = this.f7153d;
        }
        b(f11, f10, 6);
        if (!z3 && this.f7159k) {
            j7 = 250;
        } else {
            j7 = 0;
        }
        g(j7, 6);
        this.f7153d = f10;
    }

    public final void g(long j7, int... iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            Animator animator = (Animator) this.f7150a.get(i10);
            if (animator != null) {
                arrayList.add(animator);
            }
        }
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        this.f7157i.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(linearInterpolator);
        animatorSet.setDuration(j7);
        animatorSet.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(org.maplibre.android.camera.CameraPosition r6, boolean r7) {
        /*
            r5 = this;
            android.util.SparseArray r0 = r5.f7150a
            r1 = 5
            java.lang.Object r2 = r0.get(r1)
            org.maplibre.android.location.c0 r2 = (org.maplibre.android.location.c0) r2
            if (r2 != 0) goto Lc
            goto L1e
        Lc:
            java.lang.Object r2 = r2.Q
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            double r3 = r6.bearing
            float r3 = (float) r3
            float r2 = f2.a.J(r2, r3)
            r5.b(r3, r2, r1)
        L1e:
            r1 = 4
            java.lang.Object r2 = r0.get(r1)
            org.maplibre.android.location.c0 r2 = (org.maplibre.android.location.c0) r2
            if (r2 != 0) goto L28
            goto L3d
        L28:
            java.lang.Object r2 = r2.Q
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            if (r7 == 0) goto L33
            r2 = 0
        L33:
            double r3 = r6.bearing
            float r7 = (float) r3
            float r2 = f2.a.J(r2, r7)
            r5.b(r7, r2, r1)
        L3d:
            r7 = 1
            java.lang.Object r0 = r0.get(r7)
            org.maplibre.android.location.d0 r0 = (org.maplibre.android.location.d0) r0
            if (r0 != 0) goto L47
            goto L4f
        L47:
            java.lang.Object r0 = r0.Q
            org.maplibre.android.geometry.LatLng r0 = (org.maplibre.android.geometry.LatLng) r0
            org.maplibre.android.geometry.LatLng r6 = r6.target
            if (r6 != 0) goto L51
        L4f:
            r6 = 0
            goto L5e
        L51:
            org.maplibre.android.geometry.LatLng[] r2 = new org.maplibre.android.geometry.LatLng[]{r6, r0}
            r5.d(r7, r2)
            org.maplibre.android.maps.h0 r2 = r5.f7151b
            boolean r6 = f2.a.A(r2, r6, r0)
        L5e:
            if (r6 == 0) goto L63
            r2 = 0
            goto L65
        L63:
            r2 = 750(0x2ee, double:3.705E-321)
        L65:
            int[] r6 = new int[]{r7, r1}
            r5.g(r2, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.maplibre.android.location.d.h(org.maplibre.android.camera.CameraPosition, boolean):void");
    }
}
