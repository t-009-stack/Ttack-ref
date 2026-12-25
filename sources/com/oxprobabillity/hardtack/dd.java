package com.oxprobabillity.hardtack;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.geometry.LatLng;
import org.maplibre.geojson.Feature;
import org.maplibre.geojson.Geometry;
import org.maplibre.geojson.Point;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class dd {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ id f1559a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1560b;

    public /* synthetic */ dd(id idVar, int i10) {
        this.f1559a = idVar;
        this.f1560b = i10;
    }

    public final void a(org.maplibre.android.maps.v vVar) {
        s8.j.f("m", vVar);
        org.maplibre.android.maps.a aVar = vVar.f7460f;
        final id idVar = this.f1559a;
        idVar.f1776c = vVar;
        org.maplibre.android.maps.m0 m0Var = vVar.f7459d;
        m0Var.k(1.0d);
        m0Var.j(19.0d);
        org.maplibre.android.maps.n0 n0Var = vVar.f7457b;
        float f10 = idVar.f1775b;
        int i10 = this.f1560b + ((int) (128 * f10));
        int i11 = ((int) f10) * 14;
        mb.a aVar2 = n0Var.f7427d;
        if (aVar2 != null) {
            org.maplibre.android.maps.n0.e(0, i10, i11, 0, aVar2, n0Var.e);
        }
        n0Var.f7434l = false;
        ((org.maplibre.android.maps.f0) aVar.f7316a).f7369h0.f7408f.add(new org.maplibre.android.maps.t() { // from class: com.oxprobabillity.hardtack.ad
            @Override // org.maplibre.android.maps.t
            public final boolean a(LatLng latLng) {
                Geometry geometry;
                Point point;
                String k10;
                List list;
                s8.j.f("it", latLng);
                id idVar2 = id.this;
                rd rdVar = idVar2.f1774a;
                org.maplibre.android.maps.v vVar2 = idVar2.f1776c;
                if (vVar2 != null) {
                    rdVar.getClass();
                    if (!rd.j() && !rd.k()) {
                        PointF e = vVar2.f7458c.e(latLng);
                        float f11 = 18 * idVar2.f1775b;
                        float f12 = e.x;
                        float f13 = e.y;
                        RectF rectF = new RectF(f12 - f11, f13 - f11, f12 + f11, f13 + f11);
                        Integer j7 = id.j(vVar2, rectF, "ht-pins");
                        if (j7 != null) {
                            int intValue = j7.intValue();
                            fe feVar = fe.f1630a;
                            ni niVar = (ni) d8.o.k0(fe.m(), intValue);
                            if (niVar != null) {
                                rd.s(niVar);
                                return true;
                            }
                        }
                        Integer j9 = id.j(vVar2, rectF, "ht-results");
                        if (j9 != null) {
                            int intValue2 = j9.intValue();
                            if (rd.i() != null) {
                                list = (List) rd.f2118i.getValue();
                            } else {
                                list = d8.v.P;
                            }
                            y7.f fVar = (y7.f) d8.o.k0(list, intValue2);
                            if (fVar != null) {
                                rd.t(fVar);
                                return true;
                            }
                        }
                        String[] strArr = df.f1563b;
                        List i12 = vVar2.i(rectF, (String[]) Arrays.copyOf(strArr, strArr.length));
                        s8.j.e("queryRenderedFeatures(...)", i12);
                        Feature feature = (Feature) d8.o.j0(i12);
                        String str = null;
                        if (feature != null) {
                            geometry = feature.geometry();
                        } else {
                            geometry = null;
                        }
                        if (geometry instanceof Point) {
                            point = (Point) geometry;
                        } else {
                            point = null;
                        }
                        if (feature != null && point != null) {
                            Iterator it = z.c.K("amenity", "emergency", "shop", "tourism", "kind").iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String k11 = id.k(feature, (String) it.next());
                                if (k11 != null) {
                                    str = k11;
                                    break;
                                }
                            }
                            if (str == null) {
                                str = "place";
                            }
                            String o10 = y7.j.o(y7.n0.a(str), new String[0]);
                            y7.u uVar = new y7.u(point.latitude(), point.longitude());
                            List list2 = jb.f1817a;
                            if (!jb.f().f1657a.equals("en") && !jb.f().f1657a.equals("hi")) {
                                k10 = id.k(feature, "name");
                                if (k10 == null) {
                                    k10 = id.k(feature, "name_en");
                                }
                            } else {
                                k10 = id.k(feature, "name_en");
                                if (k10 == null) {
                                    k10 = id.k(feature, "name");
                                }
                            }
                            if (k10 == null) {
                                k10 = o10;
                            }
                            rd.u(uVar, k10, o10);
                            return true;
                        }
                        if (rd.n() == null) {
                            rd.x(null);
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
        ((org.maplibre.android.maps.f0) aVar.f7316a).f7369h0.f7409g.add(new org.maplibre.android.maps.u() { // from class: com.oxprobabillity.hardtack.bd
            @Override // org.maplibre.android.maps.u
            public final boolean a(LatLng latLng) {
                s8.j.f("p", latLng);
                id.this.f1774a.getClass();
                if (!rd.j() && !rd.k()) {
                    ka.a(0);
                    rd.u(new y7.u(latLng.b(), latLng.c()), e9.F1("Dropped pin", new Object[0], null, null, 28), null);
                    return true;
                }
                return true;
            }
        });
        vVar.e.f7336g.add(new org.maplibre.android.maps.q() { // from class: com.oxprobabillity.hardtack.cd
            @Override // org.maplibre.android.maps.q
            public final void b() {
                rd rdVar = id.this.f1774a;
                rdVar.getClass();
                if (rd.j()) {
                    rdVar.getClass();
                    rd.h();
                }
            }
        });
        idVar.i();
    }
}
