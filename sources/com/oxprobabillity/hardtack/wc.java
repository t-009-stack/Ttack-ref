package com.oxprobabillity.hardtack;

import android.content.Intent;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class wc implements SensorEventListener, LocationListener {

    /* renamed from: a, reason: collision with root package name */
    public static final wc f2330a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f2331b = k2.s.x(null);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f2332c = k2.s.x(null);

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f2333d = k2.s.x(Double.valueOf(-1.0d));
    public static final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final k2.j1 f2334f;

    /* renamed from: g, reason: collision with root package name */
    public static a8.b1 f2335g;

    /* renamed from: h, reason: collision with root package name */
    public static final c8.o f2336h;

    /* renamed from: i, reason: collision with root package name */
    public static final c8.o f2337i;

    /* renamed from: j, reason: collision with root package name */
    public static int f2338j;

    /* renamed from: k, reason: collision with root package name */
    public static int f2339k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f2340l;

    /* renamed from: m, reason: collision with root package name */
    public static final List f2341m;

    /* renamed from: n, reason: collision with root package name */
    public static final float[] f2342n;

    /* renamed from: o, reason: collision with root package name */
    public static final float[] f2343o;

    /* renamed from: p, reason: collision with root package name */
    public static final float[] f2344p;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.wc, java.lang.Object] */
    static {
        ArrayList arrayList = null;
        Boolean bool = Boolean.FALSE;
        e = k2.s.x(bool);
        f2334f = k2.s.x(bool);
        f2336h = z.c.I(new g9(21));
        f2337i = z.c.I(new g9(22));
        f2341m = z.c.K("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
        String string = xi.b().getString("lastFix", null);
        if (string != null) {
            List q02 = a9.n.q0(string, new char[]{','}, 6);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = q02.iterator();
            while (it.hasNext()) {
                Double G = a9.t.G((String) it.next());
                if (G != null) {
                    arrayList2.add(G);
                }
            }
            if (arrayList2.size() == 4) {
                arrayList = arrayList2;
            }
            if (arrayList != null) {
                Location location = new Location("saved");
                location.setLatitude(((Number) arrayList.get(0)).doubleValue());
                location.setLongitude(((Number) arrayList.get(1)).doubleValue());
                location.setAltitude(((Number) arrayList.get(2)).doubleValue());
                location.setTime((long) ((Number) arrayList.get(3)).doubleValue());
                location.setAccuracy(500.0f);
                f2331b.setValue(location);
            }
        }
        f2342n = new float[9];
        f2343o = new float[9];
        f2344p = new float[3];
    }

    public static void a() {
        if (!d()) {
            if (e()) {
                p.h(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + h7.g().getPackageName())));
                return;
            }
            SharedPreferences.Editor edit = xi.b().edit();
            s8.j.f("$this$edit", edit);
            edit.putBoolean("askedLocation", true);
            edit.apply();
            e9.y1(f2341m, new vc(0));
        }
    }

    public static boolean d() {
        return ((Boolean) e.getValue()).booleanValue();
    }

    public static boolean e() {
        return ((Boolean) f2334f.getValue()).booleanValue();
    }

    public static Double f() {
        return (Double) f2332c.getValue();
    }

    public static double g() {
        return ((Number) f2333d.getValue()).doubleValue();
    }

    public static Location h() {
        return (Location) f2331b.getValue();
    }

    public static y7.u i() {
        Location h6 = h();
        if (h6 != null) {
            return new y7.u(h6.getLatitude(), h6.getLongitude());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int j() {
        /*
            com.oxprobabillity.hardtack.MainActivity r0 = com.oxprobabillity.hardtack.MainActivity.f1420k0
            if (r0 == 0) goto L2b
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r1 < r2) goto L1b
            android.view.Display r0 = com.oxprobabillity.hardtack.uc.g(r0)
            if (r0 == 0) goto L19
        L10:
            int r0 = r0.getRotation()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L24
        L19:
            r0 = 0
            goto L24
        L1b:
            android.view.WindowManager r0 = r0.getWindowManager()
            android.view.Display r0 = r0.getDefaultDisplay()
            goto L10
        L24:
            if (r0 == 0) goto L2b
            int r0 = r0.intValue()
            return r0
        L2b:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.wc.j():int");
    }

    public static boolean k() {
        Location h6 = h();
        if (h6 != null && System.currentTimeMillis() - h6.getTime() < 120000) {
            return true;
        }
        return false;
    }

    public static double n(double d10, double d11) {
        return (((d11 - d10) + 540) % 360) - 180;
    }

    public final void b(boolean z3) {
        f2338j++;
        if (z3) {
            int i10 = f2339k;
            f2339k = i10 + 1;
            if (i10 == 0) {
                c8.o oVar = f2337i;
                Sensor defaultSensor = ((SensorManager) oVar.getValue()).getDefaultSensor(11);
                if (defaultSensor != null || (defaultSensor = ((SensorManager) oVar.getValue()).getDefaultSensor(20)) != null) {
                    ((SensorManager) oVar.getValue()).registerListener(this, defaultSensor, 2);
                }
            }
        }
        l();
        m();
    }

    public final void c(boolean z3) {
        f2338j = Math.max(0, f2338j - 1);
        if (z3) {
            int max = Math.max(0, f2339k - 1);
            f2339k = max;
            if (max == 0) {
                ((SensorManager) f2337i.getValue()).unregisterListener(this);
            }
        }
        if (f2338j == 0 && f2340l) {
            f2340l = false;
            ((LocationManager) f2336h.getValue()).removeUpdates(this);
        }
    }

    public final void l() {
        boolean z3;
        MainActivity mainActivity;
        boolean z10 = true;
        List<String> list = f2341m;
        if (list == null || !list.isEmpty()) {
            for (String str : list) {
                s8.j.f("p", str);
                if (h7.g().checkSelfPermission(str) == 0) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        if (z3 || !xi.b().getBoolean("askedLocation", false) || (mainActivity = MainActivity.f1420k0) == null || mainActivity.shouldShowRequestPermissionRationale((String) list.get(0))) {
            z10 = false;
        }
        f2334f.setValue(Boolean.valueOf(z10));
        if (z3 != d()) {
            e.setValue(Boolean.valueOf(z3));
            if (f2340l) {
                f2340l = false;
                ((LocationManager) f2336h.getValue()).removeUpdates(this);
            }
            if (f2338j > 0) {
                m();
            }
        }
    }

    public final void m() {
        Object d10;
        String str;
        Object obj;
        long j7;
        Object d11;
        wc wcVar;
        c8.o oVar = f2336h;
        if (d() && !f2340l) {
            f2340l = true;
            try {
                d10 = ((LocationManager) oVar.getValue()).getAllProviders();
            } catch (Throwable th) {
                d10 = za.b.d(th);
            }
            if (d10 instanceof c8.l) {
                d10 = d8.v.P;
            }
            List list = (List) d10;
            if (Build.VERSION.SDK_INT >= 31) {
                str = "fused";
            } else {
                str = "network";
            }
            ArrayList f02 = d8.l.f0(new String[]{"gps", str});
            ArrayList arrayList = new ArrayList();
            int size = f02.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = f02.get(i11);
                i11++;
                if (list.contains((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                int i13 = i12 + 1;
                try {
                    wcVar = this;
                    try {
                        ((LocationManager) oVar.getValue()).requestLocationUpdates((String) arrayList.get(i12), 1000L, 3.0f, wcVar, h7.g().getMainLooper());
                    } catch (Throwable th2) {
                        th = th2;
                        za.b.d(th);
                        i12 = i13;
                        this = wcVar;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    wcVar = this;
                }
                i12 = i13;
                this = wcVar;
            }
            ArrayList arrayList2 = new ArrayList();
            int size3 = arrayList.size();
            while (true) {
                obj = null;
                if (i10 >= size3) {
                    break;
                }
                Object obj3 = arrayList.get(i10);
                i10++;
                try {
                    d11 = ((LocationManager) oVar.getValue()).getLastKnownLocation((String) obj3);
                } catch (Throwable th4) {
                    d11 = za.b.d(th4);
                }
                if (!(d11 instanceof c8.l)) {
                    obj = d11;
                }
                Location location = (Location) obj;
                if (location != null) {
                    arrayList2.add(location);
                }
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    long time = ((Location) obj).getTime();
                    do {
                        Object next = it.next();
                        long time2 = ((Location) next).getTime();
                        if (time < time2) {
                            obj = next;
                            time = time2;
                        }
                    } while (it.hasNext());
                }
            }
            Location location2 = (Location) obj;
            if (location2 != null) {
                long time3 = location2.getTime();
                Location h6 = h();
                if (h6 != null) {
                    j7 = h6.getTime();
                } else {
                    j7 = 0;
                }
                if (time3 > j7) {
                    f2330a.onLocationChanged(location2);
                }
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        s8.j.f("l", location);
        Location h6 = h();
        if (h6 == null || location.getTime() - h6.getTime() >= 8000 || location.getAccuracy() <= h6.getAccuracy() * 2.5f || s8.j.b(h6.getProvider(), "saved")) {
            f2331b.setValue(location);
            xi.a(new a8.m(12, location));
            a8.b1 b1Var = f2335g;
            if (b1Var != null) {
                b1Var.g(location);
            }
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        s8.j.f("p", str);
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        s8.j.f("p", str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00cf, code lost:
    
        if (java.lang.Math.abs(n(r10.doubleValue(), r2)) > 0.4d) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSensorChanged(android.hardware.SensorEvent r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.wc.onSensorChanged(android.hardware.SensorEvent):void");
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i10, Bundle bundle) {
    }
}
