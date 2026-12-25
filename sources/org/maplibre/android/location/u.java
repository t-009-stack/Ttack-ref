package org.maplibre.android.location;

import android.animation.Animator;
import android.location.Location;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.animation.DecelerateInterpolator;
import com.oxprobabillity.hardtack.hd;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.maps.h0;
import org.maplibre.android.maps.j0;
import org.maplibre.android.maps.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {
    public final n A;
    public final o B;
    public final p C;
    public final q D;
    public final r E;
    public final s F;
    public final hd G;
    public final t H;

    /* renamed from: a, reason: collision with root package name */
    public final org.maplibre.android.maps.v f7204a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f7205b;

    /* renamed from: c, reason: collision with root package name */
    public x f7206c;

    /* renamed from: d, reason: collision with root package name */
    public final ib.a f7207d;
    public final e0.g e;

    /* renamed from: f, reason: collision with root package name */
    public final h3.c f7208f;

    /* renamed from: g, reason: collision with root package name */
    public b f7209g;

    /* renamed from: h, reason: collision with root package name */
    public z f7210h;

    /* renamed from: i, reason: collision with root package name */
    public l f7211i;

    /* renamed from: j, reason: collision with root package name */
    public d f7212j;

    /* renamed from: k, reason: collision with root package name */
    public Location f7213k;

    /* renamed from: l, reason: collision with root package name */
    public CameraPosition f7214l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7215m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7216n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f7217o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f7218p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f7219q;

    /* renamed from: r, reason: collision with root package name */
    public g0 f7220r;

    /* renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f7221s;

    /* renamed from: t, reason: collision with root package name */
    public final CopyOnWriteArrayList f7222t;

    /* renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList f7223u;

    /* renamed from: v, reason: collision with root package name */
    public final CopyOnWriteArrayList f7224v;

    /* renamed from: w, reason: collision with root package name */
    public final CopyOnWriteArrayList f7225w;

    /* renamed from: x, reason: collision with root package name */
    public long f7226x;

    /* renamed from: y, reason: collision with root package name */
    public long f7227y;

    /* renamed from: z, reason: collision with root package name */
    public final g f7228z;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.k7, java.lang.Object] */
    public u(org.maplibre.android.maps.v vVar, m0 m0Var, ArrayList arrayList) {
        ?? obj = new Object();
        obj.f1865a = 1000L;
        this.f7207d = new ib.a(obj);
        this.e = new e0.g(this);
        this.f7208f = new h3.c(this);
        this.f7221s = new CopyOnWriteArrayList();
        this.f7222t = new CopyOnWriteArrayList();
        this.f7223u = new CopyOnWriteArrayList();
        this.f7224v = new CopyOnWriteArrayList();
        this.f7225w = new CopyOnWriteArrayList();
        int i10 = 1;
        this.f7228z = new g(i10, this);
        this.A = new n(this);
        this.B = new o(this);
        this.C = new p(this);
        this.D = new q(this);
        this.E = new r(this);
        this.F = new s(this);
        this.G = new hd(i10, this);
        this.H = new t(this);
        m mVar = new m(this);
        this.f7204a = vVar;
        this.f7205b = m0Var;
        arrayList.add(mVar);
    }

    public static void a(u uVar) {
        float f10;
        long j7;
        b0 b0Var;
        HashSet hashSet = new HashSet();
        z zVar = uVar.f7210h;
        zVar.getClass();
        HashSet hashSet2 = new HashSet();
        hashSet2.add(new a(0, zVar.f7302j));
        int i10 = zVar.f7294a;
        if (i10 == 8) {
            hashSet2.add(new a(2, zVar.f7303k));
        } else if (i10 == 4) {
            hashSet2.add(new a(3, zVar.f7304l));
        }
        int i11 = zVar.f7294a;
        if (i11 == 4 || i11 == 18) {
            hashSet2.add(new a(6, zVar.f7305m));
        }
        if (zVar.f7297d.f7290y0.booleanValue()) {
            hashSet2.add(new a(9, zVar.f7306n));
        }
        hashSet.addAll(hashSet2);
        l lVar = uVar.f7211i;
        lVar.getClass();
        HashSet hashSet3 = new HashSet();
        boolean z3 = true;
        if (lVar.d()) {
            hashSet3.add(new a(1, lVar.f7190m));
        }
        int i12 = lVar.f7179a;
        if (i12 == 34 || i12 == 36 || i12 == 22) {
            hashSet3.add(new a(4, lVar.f7191n));
        }
        int i13 = lVar.f7179a;
        if (i13 == 32 || i13 == 16) {
            hashSet3.add(new a(5, lVar.f7192o));
        }
        hashSet3.add(new a(7, lVar.f7193p));
        hashSet3.add(new a(8, lVar.f7195r));
        hashSet3.add(new a(10, lVar.f7194q));
        hashSet.addAll(hashSet3);
        d dVar = uVar.f7212j;
        SparseArray sparseArray = dVar.f7150a;
        SparseArray sparseArray2 = dVar.f7161m;
        sparseArray2.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sparseArray2.append(aVar.f7147a, aVar.f7148b);
        }
        for (int i14 = 0; i14 < sparseArray.size(); i14++) {
            int keyAt = sparseArray.keyAt(i14);
            if (sparseArray2.get(keyAt) == null && (b0Var = (b0) sparseArray.get(keyAt)) != null) {
                b0Var.U = true;
            }
        }
        d dVar2 = uVar.f7212j;
        CameraPosition b10 = uVar.f7204a.b();
        if (uVar.f7211i.f7179a != 36) {
            z3 = false;
        }
        dVar2.h(b10, z3);
        d dVar3 = uVar.f7212j;
        SparseArray sparseArray3 = dVar3.f7150a;
        d0 d0Var = (d0) sparseArray3.get(0);
        c0 c0Var = (c0) sparseArray3.get(2);
        c0 c0Var2 = (c0) sparseArray3.get(3);
        c0 c0Var3 = (c0) sparseArray3.get(6);
        if (d0Var != null && c0Var != null) {
            dVar3.d(0, new LatLng[]{(LatLng) d0Var.getAnimatedValue(), (LatLng) d0Var.Q});
            Float f11 = (Float) c0Var.getAnimatedValue();
            f11.getClass();
            Float f12 = (Float) c0Var.Q;
            f12.getClass();
            dVar3.c(2, new Float[]{f11, f12});
            dVar3.g(d0Var.getDuration() - d0Var.getCurrentPlayTime(), 0, 2);
        }
        if (c0Var2 != null) {
            c0 c0Var4 = (c0) dVar3.f7150a.get(3);
            if (c0Var4 != null) {
                f10 = ((Float) c0Var4.getAnimatedValue()).floatValue();
            } else {
                f10 = dVar3.e;
            }
            Float f13 = (Float) c0Var2.Q;
            f13.getClass();
            dVar3.c(3, new Float[]{Float.valueOf(f10), f13});
            if (dVar3.f7158j) {
                j7 = 500;
            } else {
                j7 = 0;
            }
            dVar3.g(j7, 3);
        }
        if (c0Var3 != null) {
            dVar3.e(dVar3.f7153d, false);
        }
    }

    public final void b() {
        if (this.f7215m) {
        } else {
            throw new RuntimeException("The LocationComponent has to be activated with one of the LocationComponent#activateLocationComponent overloads before any other methods are invoked.");
        }
    }

    public final void c() {
        float f10;
        if (this.f7215m && this.f7217o) {
            org.maplibre.android.maps.v vVar = this.f7204a;
            j0 e = vVar.e();
            org.maplibre.android.maps.d dVar = vVar.e;
            if (e != null) {
                if (!this.f7218p) {
                    this.f7218p = true;
                    dVar.f7335f.add(this.f7228z);
                    dVar.f7336g.add(this.A);
                    if (this.f7206c.f7276j0) {
                        g0 g0Var = this.f7220r;
                        if (!g0Var.f7173d) {
                            f0 f0Var = g0Var.f7172c;
                            f0Var.removeCallbacksAndMessages(null);
                            f0Var.sendEmptyMessageDelayed(1, g0Var.e);
                        }
                    }
                }
                if (this.f7216n) {
                    int i10 = this.f7211i.f7179a;
                    b();
                    this.f7211i.e(i10, this.f7213k, 750L, null, null, new r(this));
                    i(true);
                    if (this.f7206c.f7290y0.booleanValue()) {
                        f();
                    } else {
                        this.f7212j.a(9);
                        this.f7210h.f7301i.h(false);
                    }
                    b();
                    k(this.f7213k, true);
                    i(true);
                    b bVar = this.f7209g;
                    if (bVar != null) {
                        f10 = bVar.a();
                    } else {
                        f10 = 0.0f;
                    }
                    h(f10);
                }
            }
        }
    }

    public final void d() {
        if (this.f7215m && this.f7218p && this.f7217o) {
            this.f7218p = false;
            this.f7220r.f7172c.removeCallbacksAndMessages(null);
            if (this.f7209g != null) {
                i(false);
            }
            this.f7212j.a(9);
            this.f7210h.f7301i.h(false);
            d dVar = this.f7212j;
            SparseArray sparseArray = dVar.f7150a;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                dVar.a(sparseArray.keyAt(i10));
            }
            org.maplibre.android.maps.v vVar = this.f7204a;
            CopyOnWriteArrayList copyOnWriteArrayList = vVar.e.f7335f;
            g gVar = this.f7228z;
            if (copyOnWriteArrayList.contains(gVar)) {
                copyOnWriteArrayList.remove(gVar);
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = vVar.e.f7336g;
            n nVar = this.A;
            if (copyOnWriteArrayList2.contains(nVar)) {
                copyOnWriteArrayList2.remove(nVar);
            }
        }
    }

    public final void e(int i10) {
        b();
        if (this.f7213k != null && i10 == 8) {
            d dVar = this.f7212j;
            dVar.a(2);
            dVar.f7150a.remove(2);
            this.f7210h.f7301i.C(Float.valueOf(this.f7213k.getBearing()));
        }
        z zVar = this.f7210h;
        if (zVar.f7294a != i10) {
            zVar.f7294a = i10;
            zVar.e(zVar.f7297d);
            zVar.b(zVar.f7297d);
            if (!zVar.f7298f) {
                zVar.d();
            }
            zVar.e.a();
        }
        j(true);
        i(true);
    }

    public final void f() {
        if (this.f7216n && this.f7218p) {
            d dVar = this.f7212j;
            x xVar = this.f7206c;
            SparseArray sparseArray = dVar.f7150a;
            dVar.a(9);
            a0 a0Var = (a0) dVar.f7161m.get(9);
            if (a0Var != null) {
                e0.g gVar = dVar.f7156h;
                int i10 = dVar.f7160l;
                float f10 = xVar.B0;
                float f11 = xVar.C0;
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                gVar.getClass();
                b0 b0Var = new b0(new Float[]{Float.valueOf(0.0f), Float.valueOf(f11)}, a0Var, i10);
                b0Var.setDuration(f10);
                b0Var.setRepeatMode(1);
                b0Var.setRepeatCount(-1);
                b0Var.setInterpolator(decelerateInterpolator);
                sparseArray.put(9, b0Var);
                Animator animator = (Animator) sparseArray.get(9);
                if (animator != null) {
                    animator.start();
                }
            }
            this.f7210h.f7301i.h(true);
        }
    }

    public final void g(Location location, boolean z3) {
        float c10;
        if (location == null) {
            c10 = 0.0f;
        } else {
            c10 = (float) ((1.0d / this.f7204a.f7458c.c(location.getLatitude())) * location.getAccuracy());
        }
        this.f7212j.e(c10, z3);
    }

    public final void h(float f10) {
        float f11;
        long j7;
        d dVar = this.f7212j;
        CameraPosition b10 = this.f7204a.b();
        if (dVar.e < 0.0f) {
            dVar.e = f10;
        }
        c0 c0Var = (c0) dVar.f7150a.get(3);
        if (c0Var != null) {
            f11 = ((Float) c0Var.getAnimatedValue()).floatValue();
        } else {
            f11 = dVar.e;
        }
        float f12 = (float) b10.bearing;
        dVar.b(f11, f2.a.J(f10, f11), 3);
        dVar.b(f12, f2.a.J(f10, f12), 5);
        if (dVar.f7158j) {
            j7 = 500;
        } else {
            j7 = 0;
        }
        dVar.g(j7, 3, 5);
        dVar.e = f10;
    }

    public final void i(boolean z3) {
        b bVar = this.f7209g;
        if (bVar != null) {
            s sVar = this.F;
            if (!z3) {
                if (this.f7219q) {
                    this.f7219q = false;
                    bVar.b(sVar);
                    return;
                }
                return;
            }
            if (this.f7215m && this.f7217o && this.f7216n && this.f7218p) {
                int i10 = this.f7211i.f7179a;
                if (i10 != 32 && i10 != 16 && this.f7210h.f7294a != 4) {
                    if (this.f7219q) {
                        this.f7219q = false;
                        bVar.b(sVar);
                        return;
                    }
                    return;
                }
                if (!this.f7219q) {
                    this.f7219q = true;
                    bVar.c(sVar);
                }
            }
        }
    }

    public final void j(boolean z3) {
        CameraPosition b10 = this.f7204a.b();
        CameraPosition cameraPosition = this.f7214l;
        if (cameraPosition != null && !z3) {
            double d10 = b10.bearing;
            if (d10 != cameraPosition.bearing) {
                z zVar = this.f7210h;
                if (zVar.f7294a != 8) {
                    zVar.f7301i.l(d10);
                }
            }
            double d11 = b10.tilt;
            if (d11 != this.f7214l.tilt) {
                this.f7210h.f7301i.m(d11);
            }
            if (b10.zoom != this.f7214l.zoom) {
                b();
                g(this.f7213k, true);
            }
            this.f7214l = b10;
            return;
        }
        this.f7214l = b10;
        z zVar2 = this.f7210h;
        double d12 = b10.bearing;
        if (zVar2.f7294a != 8) {
            zVar2.f7301i.l(d12);
        }
        z zVar3 = this.f7210h;
        zVar3.f7301i.m(b10.tilt);
        b();
        g(this.f7213k, true);
    }

    public final void k(Location location, boolean z3) {
        boolean z10;
        LatLng latLng;
        float bearing;
        Float[] f10;
        if (location != null) {
            if (!this.f7218p) {
                this.f7213k = location;
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.f7227y < this.f7226x) {
                return;
            }
            this.f7227y = elapsedRealtime;
            z zVar = this.f7210h;
            boolean z11 = zVar.f7298f;
            int i10 = 1;
            if (this.f7216n && this.f7217o && z11) {
                zVar.d();
                if (this.f7206c.f7290y0.booleanValue()) {
                    this.f7210h.f7301i.h(true);
                }
            }
            if (!z3) {
                g0 g0Var = this.f7220r;
                g0Var.a(false);
                f0 f0Var = g0Var.f7172c;
                f0Var.removeCallbacksAndMessages(null);
                f0Var.sendEmptyMessageDelayed(1, g0Var.e);
            }
            CameraPosition b10 = this.f7204a.b();
            b();
            if (this.f7211i.f7179a == 36) {
                z10 = true;
            } else {
                z10 = false;
            }
            d dVar = this.f7212j;
            Location[] locationArr = {location};
            h0 h0Var = dVar.f7151b;
            SparseArray sparseArray = dVar.f7150a;
            Location location2 = locationArr[0];
            if (dVar.f7152c == null) {
                dVar.f7152c = location2;
                dVar.f7154f = SystemClock.elapsedRealtime() - 750;
            }
            b0 b0Var = (b0) sparseArray.get(0);
            if (b0Var != null) {
                latLng = (LatLng) b0Var.getAnimatedValue();
            } else {
                latLng = new LatLng(dVar.f7152c);
            }
            c0 c0Var = (c0) sparseArray.get(2);
            if (c0Var != null) {
                bearing = ((Float) c0Var.getAnimatedValue()).floatValue();
            } else {
                bearing = dVar.f7152c.getBearing();
            }
            LatLng latLng2 = b10.target;
            float f11 = ((((float) b10.bearing) % 360.0f) + 360.0f) % 360.0f;
            if (latLng2 == null) {
                latLng2 = latLng;
            }
            LatLng[] latLngArr = new LatLng[2];
            latLngArr[0] = latLng;
            int i11 = 1;
            for (int i12 = 2; i11 < i12; i12 = 2) {
                latLngArr[i11] = new LatLng(locationArr[i11 - 1]);
                i11++;
                i10 = i10;
            }
            int i13 = i10;
            Float[] f12 = d.f(Float.valueOf(bearing), locationArr);
            dVar.d(0, latLngArr);
            dVar.c(2, f12);
            latLngArr[0] = latLng2;
            if (z10) {
                f10 = new Float[2];
                f10[0] = Float.valueOf(f11);
                f10[i13] = Float.valueOf(f2.a.J(0.0f, f11));
            } else {
                f10 = d.f(Float.valueOf(f11), locationArr);
            }
            dVar.d(i13, latLngArr);
            dVar.c(4, f10);
            LatLng latLng3 = new LatLng(location2);
            long j7 = 0;
            if (!f2.a.A(h0Var, latLng2, latLng3) && !f2.a.A(h0Var, latLng, latLng3)) {
                long j9 = dVar.f7154f;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                dVar.f7154f = elapsedRealtime2;
                if (j9 != 0) {
                    j7 = ((float) (elapsedRealtime2 - j9)) * dVar.f7155g;
                }
                j7 = Math.min(j7, 2000L);
            }
            SystemClock.elapsedRealtime();
            dVar.g(j7, 0, 2, 1, 4);
            dVar.f7152c = location2;
            g(location, false);
            this.f7213k = location;
        }
    }
}
