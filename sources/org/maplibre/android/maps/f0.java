package org.maplibre.android.maps;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.maplibre.android.MapLibre;
import org.maplibre.android.maps.renderer.MapRenderer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends FrameLayout {
    public final f P;
    public final c0 Q;
    public final b0 R;
    public g0 S;
    public v T;
    public final View U;
    public y V;
    public final w W;

    /* renamed from: a0, reason: collision with root package name */
    public final MapRenderer f7362a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f7363b0;

    /* renamed from: c0, reason: collision with root package name */
    public mb.a f7364c0;

    /* renamed from: d0, reason: collision with root package name */
    public PointF f7365d0;

    /* renamed from: e0, reason: collision with root package name */
    public final a0 f7366e0;

    /* renamed from: f0, reason: collision with root package name */
    public final a f7367f0;

    /* renamed from: g0, reason: collision with root package name */
    public final d f7368g0;

    /* renamed from: h0, reason: collision with root package name */
    public n f7369h0;

    /* renamed from: i0, reason: collision with root package name */
    public p f7370i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f7371j0;

    public f0(Context context, w wVar) {
        super(context);
        f fVar = new f();
        this.P = fVar;
        this.Q = new c0(this);
        this.R = new b0(this);
        this.f7366e0 = new a0(this);
        this.f7367f0 = new a(this);
        this.f7368g0 = new d();
        fc.b.f3740a.getClass();
        fc.a.a(new Object[0]);
        if (isInEditMode()) {
            return;
        }
        if (MapLibre.hasInstance()) {
            setForeground(new ColorDrawable(wVar.f7489x0));
            this.W = wVar;
            setContentDescription(context.getString(2131624050));
            setWillNotDraw(false);
            MapRenderer create = MapRenderer.create(wVar, getContext(), new a3.a(24, this));
            this.f7362a0 = create;
            View view = create.getView();
            this.U = view;
            addView(view, 0);
            wVar.f7490y0 = getPixelRatio();
            this.S = new NativeMapView(getContext(), wVar, this, fVar, this.f7362a0);
            return;
        }
        throw new c8.f();
    }

    public static void setMapStrictModeEnabled(boolean z3) {
        synchronized (za.b.class) {
            za.b.P = z3;
        }
    }

    public final void a() {
        this.f7363b0 = true;
        f fVar = this.P;
        fVar.f7337a.clear();
        fVar.f7338b.clear();
        fVar.f7339c.clear();
        fVar.f7340d.clear();
        fVar.e.clear();
        fVar.f7341f.clear();
        fVar.f7342g.clear();
        fVar.f7343h.clear();
        fVar.f7345j.clear();
        fVar.f7346k.clear();
        fVar.f7347l.clear();
        fVar.f7348m.clear();
        fVar.f7349n.clear();
        fVar.f7350o.clear();
        fVar.f7351p.clear();
        fVar.f7352q.clear();
        fVar.f7353r.clear();
        fVar.f7354s.clear();
        fVar.f7355t.clear();
        fVar.f7356u.clear();
        fVar.f7357v.clear();
        fVar.f7358w.clear();
        fVar.f7359x.clear();
        fVar.f7360y.clear();
        fVar.f7361z.clear();
        fVar.A.clear();
        fVar.B.clear();
        c0 c0Var = this.Q;
        c0Var.f7329a.clear();
        f fVar2 = c0Var.f7330b.P;
        fVar2.f7348m.remove(c0Var);
        fVar2.f7344i.remove(c0Var);
        fVar2.e.remove(c0Var);
        fVar2.f7338b.remove(c0Var);
        fVar2.f7339c.remove(c0Var);
        fVar2.f7341f.remove(c0Var);
        b0 b0Var = this.R;
        b0Var.f7328b.P.f7344i.remove(b0Var);
        mb.a aVar = this.f7364c0;
        if (aVar != null) {
            aVar.b();
        }
        v vVar = this.T;
        if (vVar != null) {
            vVar.f7464j.getClass();
            j0 j0Var = vVar.f7466l;
            if (j0Var != null) {
                j0Var.f();
            }
            d dVar = vVar.e;
            dVar.f7331a.removeCallbacksAndMessages(null);
            dVar.f7334d.clear();
            dVar.e.clear();
            dVar.f7335f.clear();
            dVar.f7336g.clear();
        }
        g0 g0Var = this.S;
        if (g0Var != null) {
            ((NativeMapView) g0Var).i();
            this.S = null;
        }
        MapRenderer mapRenderer = this.f7362a0;
        if (mapRenderer != null) {
            mapRenderer.onDestroy();
        }
    }

    public v getMapLibreMap() {
        return this.T;
    }

    public float getPixelRatio() {
        float f10 = this.W.f7490y0;
        if (f10 == 0.0f) {
            return getResources().getDisplayMetrics().density;
        }
        return f10;
    }

    public View getRenderView() {
        return this.U;
    }

    public org.maplibre.android.maps.renderer.a getRenderingRefreshMode() {
        MapRenderer mapRenderer = this.f7362a0;
        if (mapRenderer != null) {
            return mapRenderer.getRenderingRefreshMode();
        }
        throw new IllegalStateException("Calling MapView#getRenderingRefreshMode before mapRenderer is created.");
    }

    public Bitmap getViewContent() {
        setDrawingCacheEnabled(true);
        setDrawingCacheQuality(524288);
        buildDrawingCache();
        if (getDrawingCache() == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(getDrawingCache());
        setDrawingCacheEnabled(false);
        destroyDrawingCache();
        return createBitmap;
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        n nVar = this.f7369h0;
        if (nVar != null) {
            m0 m0Var = nVar.f7404a;
            if ((motionEvent.getSource() & 2) == 2 && motionEvent.getActionMasked() == 8 && nVar.f7406c.f7435m) {
                m0Var.c();
                m0Var.m(motionEvent.getAxisValue(9), new PointF(motionEvent.getX(), motionEvent.getY()));
                return true;
            }
            if (super.onGenericMotionEvent(motionEvent)) {
                return true;
            }
            return false;
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        double d10;
        p pVar = this.f7370i0;
        if (pVar != null) {
            m0 m0Var = (m0) pVar.f7449a;
            m0 m0Var2 = (m0) pVar.f7449a;
            n0 n0Var = (n0) pVar.f7450b;
            if (keyEvent.getRepeatCount() >= 5) {
                d10 = 50.0d;
            } else {
                d10 = 10.0d;
            }
            if (i10 != 66) {
                switch (i10) {
                    case 19:
                        if (n0Var.f7436n) {
                            m0Var.c();
                            m0Var2.h(0.0d, d10, 0L);
                            return true;
                        }
                        break;
                    case 20:
                        if (n0Var.f7436n) {
                            m0Var.c();
                            m0Var2.h(0.0d, -d10, 0L);
                            return true;
                        }
                        break;
                    case 21:
                        if (n0Var.f7436n) {
                            m0Var.c();
                            m0Var2.h(d10, 0.0d, 0L);
                            return true;
                        }
                        break;
                    case 22:
                        if (n0Var.f7436n) {
                            m0Var.c();
                            m0Var2.h(-d10, 0.0d, 0L);
                            return true;
                        }
                        break;
                }
                if (!super.onKeyDown(i10, keyEvent)) {
                    return false;
                }
                return true;
            }
            keyEvent.startTracking();
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        p pVar = this.f7370i0;
        if (pVar != null) {
            n0 n0Var = (n0) pVar.f7450b;
            if (i10 == 23 || i10 == 66) {
                boolean z3 = n0Var.f7435m;
                h0 h0Var = n0Var.f7426c;
                if (z3) {
                    ((n) pVar.f7451c).h(false, new PointF(h0Var.d() / 2.0f, h0Var.b() / 2.0f), true);
                    return true;
                }
            }
            if (!super.onKeyLongPress(i10, keyEvent)) {
                return false;
            }
            return true;
        }
        return super.onKeyLongPress(i10, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        p pVar = this.f7370i0;
        if (pVar != null) {
            n0 n0Var = (n0) pVar.f7450b;
            if (!keyEvent.isCanceled() && (i10 == 23 || i10 == 66)) {
                boolean z3 = n0Var.f7435m;
                h0 h0Var = n0Var.f7426c;
                if (z3) {
                    ((n) pVar.f7451c).h(true, new PointF(h0Var.d() / 2.0f, h0Var.b() / 2.0f), true);
                    return true;
                }
            }
            if (super.onKeyUp(i10, keyEvent)) {
                return true;
            }
            return false;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        g0 g0Var;
        if (!isInEditMode() && (g0Var = this.S) != null) {
            ((NativeMapView) g0Var).J(i10, i11);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean e;
        n nVar = this.f7369h0;
        if (nVar != null) {
            m0 m0Var = nVar.f7404a;
            ArrayList arrayList = nVar.f7420r;
            if (motionEvent == null || (motionEvent.getButtonState() != 0 && motionEvent.getButtonState() != 1)) {
                e = false;
            } else {
                if (motionEvent.getActionMasked() == 0) {
                    nVar.a();
                    ((NativeMapView) m0Var.f7398a).M(true);
                }
                e = nVar.f7417o.e(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5 && nVar.f7422t) {
                            ((gb.d) nVar.f7417o.f3948h).f3954g = true;
                            nVar.f7422t = false;
                        }
                    } else {
                        arrayList.clear();
                        ((NativeMapView) m0Var.f7398a).M(false);
                        m0Var.g();
                        if (nVar.f7422t) {
                            ((gb.d) nVar.f7417o.f3948h).f3954g = true;
                            nVar.f7422t = false;
                        }
                    }
                } else {
                    if (nVar.f7422t) {
                        ((gb.d) nVar.f7417o.f3948h).f3954g = true;
                        nVar.f7422t = false;
                    }
                    ((NativeMapView) m0Var.f7398a).M(false);
                    m0Var.g();
                    if (!arrayList.isEmpty()) {
                        nVar.f7421s.removeCallbacksAndMessages(null);
                        int size = arrayList.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj = arrayList.get(i10);
                            i10++;
                            ((Animator) obj).start();
                        }
                        arrayList.clear();
                    }
                }
            }
            if (!e && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054 A[RETURN] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTrackballEvent(android.view.MotionEvent r12) {
        /*
            r11 = this;
            org.maplibre.android.maps.p r0 = r11.f7370i0
            if (r0 == 0) goto L9c
            java.lang.Object r1 = r0.f7450b
            org.maplibre.android.maps.n0 r1 = (org.maplibre.android.maps.n0) r1
            java.lang.Object r2 = r0.f7449a
            r3 = r2
            org.maplibre.android.maps.m0 r3 = (org.maplibre.android.maps.m0) r3
            int r2 = r12.getActionMasked()
            r10 = 1
            r4 = 0
            if (r2 == 0) goto L75
            if (r2 == r10) goto L47
            r5 = 2
            if (r2 == r5) goto L29
            r1 = 3
            if (r2 == r1) goto L1e
            goto L4d
        L1e:
            java.lang.Object r11 = r0.f7452d
            org.maplibre.android.maps.o r11 = (org.maplibre.android.maps.o) r11
            if (r11 == 0) goto L74
            r11.P = r10
            r0.f7452d = r4
            return r10
        L29:
            boolean r0 = r1.f7436n
            if (r0 != 0) goto L2e
            goto L4d
        L2e:
            r3.c()
            float r11 = r12.getX()
            double r0 = (double) r11
            r4 = -4601552919265804288(0xc024000000000000, double:-10.0)
            double r0 = r0 * r4
            float r11 = r12.getY()
            double r11 = (double) r11
            double r6 = r11 * r4
            r8 = 0
            r4 = r0
            r3.h(r4, r6, r8)
            return r10
        L47:
            boolean r2 = r1.f7435m
            org.maplibre.android.maps.h0 r1 = r1.f7426c
            if (r2 != 0) goto L56
        L4d:
            boolean r11 = super.onTrackballEvent(r12)
            if (r11 == 0) goto L54
            goto L74
        L54:
            r11 = 0
            return r11
        L56:
            java.lang.Object r11 = r0.f7452d
            org.maplibre.android.maps.o r11 = (org.maplibre.android.maps.o) r11
            if (r11 == 0) goto L74
            android.graphics.PointF r11 = new android.graphics.PointF
            float r12 = r1.d()
            r2 = 1073741824(0x40000000, float:2.0)
            float r12 = r12 / r2
            float r1 = r1.b()
            float r1 = r1 / r2
            r11.<init>(r12, r1)
            java.lang.Object r12 = r0.f7451c
            org.maplibre.android.maps.n r12 = (org.maplibre.android.maps.n) r12
            r12.h(r10, r11, r10)
        L74:
            return r10
        L75:
            java.lang.Object r11 = r0.f7452d
            org.maplibre.android.maps.o r11 = (org.maplibre.android.maps.o) r11
            if (r11 == 0) goto L7f
            r11.P = r10
            r0.f7452d = r4
        L7f:
            org.maplibre.android.maps.o r11 = new org.maplibre.android.maps.o
            r11.<init>(r0)
            r0.f7452d = r11
            android.os.Handler r11 = new android.os.Handler
            android.os.Looper r12 = android.os.Looper.getMainLooper()
            r11.<init>(r12)
            java.lang.Object r12 = r0.f7452d
            org.maplibre.android.maps.o r12 = (org.maplibre.android.maps.o) r12
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r0
            r11.postDelayed(r12, r0)
            return r10
        L9c:
            boolean r11 = super.onTrackballEvent(r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: org.maplibre.android.maps.f0.onTrackballEvent(android.view.MotionEvent):boolean");
    }

    public void setMapLibreMap(v vVar) {
        this.T = vVar;
    }

    public void setMaximumFps(int i10) {
        MapRenderer mapRenderer = this.f7362a0;
        if (mapRenderer != null) {
            mapRenderer.setMaximumFps(i10);
            return;
        }
        throw new IllegalStateException("Calling MapView#setMaximumFps before mapRenderer is created.");
    }

    public void setRenderingRefreshMode(org.maplibre.android.maps.renderer.a aVar) {
        MapRenderer mapRenderer = this.f7362a0;
        if (mapRenderer != null) {
            mapRenderer.setRenderingRefreshMode(aVar);
            return;
        }
        throw new IllegalStateException("Calling MapView#setRenderingRefreshMode before mapRenderer is created.");
    }
}
