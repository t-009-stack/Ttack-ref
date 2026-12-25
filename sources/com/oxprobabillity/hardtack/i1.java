package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.android.geometry.LatLngBounds;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 implements d8.y {
    public final ArrayList P;

    public i1(List list) {
        this.P = new ArrayList(list);
    }

    public static String u(i1 i1Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = i1Var.P;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            arrayList.add(((f0.v1) obj).getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    @Override // d8.y
    public Iterator D() {
        return this.P.iterator();
    }

    public void a(String str, String str2) {
        s8.j.f("name", str);
        s8.j.f("value", str2);
        ArrayList arrayList = this.P;
        arrayList.add(str);
        arrayList.add(a9.n.y0(str2).toString());
    }

    public void b(float f10, float f11, float f12, float f13, boolean z3) {
        this.P.add(new k3.q(f10, f11, 0.0f, false, z3, f12, f13));
    }

    public LatLngBounds c() {
        ArrayList arrayList = this.P;
        if (arrayList.size() >= 2) {
            LatLngBounds.Companion.getClass();
            s8.j.f("latLngs", arrayList);
            int size = arrayList.size();
            double d10 = 90.0d;
            double d11 = Double.MAX_VALUE;
            int i10 = 0;
            double d12 = -90.0d;
            double d13 = -1.7976931348623157E308d;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                LatLng latLng = (LatLng) obj;
                double b10 = latLng.b();
                ArrayList arrayList2 = arrayList;
                double c10 = latLng.c();
                d10 = Math.min(d10, b10);
                d11 = Math.min(d11, c10);
                d12 = Math.max(d12, b10);
                d13 = Math.max(d13, c10);
                size = size;
                arrayList = arrayList2;
            }
            return new LatLngBounds(d12, d13, d10, d11);
        }
        throw new RuntimeException(e2.a.h(arrayList.size(), "Cannot create a LatLngBounds from ", " items"));
    }

    public u9.k d() {
        return new u9.k((String[]) this.P.toArray(new String[0]));
    }

    public void e() {
        this.P.add(k3.i.f5820c);
    }

    @Override // d8.y
    public String f(Object obj) {
        return (String) obj;
    }

    public boolean g(Class cls) {
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (cls.isAssignableFrom(((f0.v1) obj).getClass())) {
                return true;
            }
        }
        return false;
    }

    public void h(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.P.add(new k3.j(f10, f11, f12, f13, f14, f15));
    }

    public void i(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.P.add(new k3.r(f10, f11, f12, f13, f14, f15));
    }

    public f0.v1 j(Class cls) {
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            f0.v1 v1Var = (f0.v1) obj;
            if (v1Var.getClass() == cls) {
                return v1Var;
            }
        }
        return null;
    }

    public ArrayList k(Class cls) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.P;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            f0.v1 v1Var = (f0.v1) obj;
            if (cls.isAssignableFrom(v1Var.getClass())) {
                arrayList.add(v1Var);
            }
        }
        return arrayList;
    }

    public void l(float f10) {
        this.P.add(new k3.k(f10));
    }

    public void m(float f10) {
        this.P.add(new k3.s(f10));
    }

    public void n(LatLng latLng) {
        s8.j.f("latLng", latLng);
        this.P.add(latLng);
    }

    public void o(float f10, float f11) {
        this.P.add(new k3.l(f10, f11));
    }

    public void p(float f10, float f11) {
        this.P.add(new k3.t(f10, f11));
    }

    public void q(float f10, float f11) {
        this.P.add(new k3.m(f10, f11));
    }

    public void r(float f10, float f11, float f12, float f13) {
        this.P.add(new k3.o(f10, f11, f12, f13));
    }

    public void s(float f10, float f11, float f12, float f13) {
        this.P.add(new k3.w(f10, f11, f12, f13));
    }

    public void t(String str) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.P;
            if (i10 < arrayList.size()) {
                if (str.equalsIgnoreCase((String) arrayList.get(i10))) {
                    arrayList.remove(i10);
                    arrayList.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            } else {
                return;
            }
        }
    }

    public void v(float f10) {
        this.P.add(new k3.z(f10));
    }

    public void w(float f10) {
        this.P.add(new k3.y(f10));
    }

    public i1(int i10) {
        switch (i10) {
            case Logger.DEBUG /* 3 */:
                this.P = new ArrayList(32);
                return;
            case Logger.INFO /* 4 */:
                this.P = new ArrayList(20);
                return;
            default:
                this.P = new ArrayList();
                return;
        }
    }

    public i1(ArrayList arrayList) {
        this.P = arrayList;
    }
}
