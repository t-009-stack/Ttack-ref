package org.maplibre.android.maps;

import com.oxprobabillity.hardtack.zc;
import java.util.ArrayList;
import java.util.Iterator;
import org.maplibre.android.camera.CameraPosition;
import org.maplibre.android.log.Logger;
import org.maplibre.android.style.layers.CannotAddLayerException;
import org.maplibre.android.style.sources.CannotAddSourceException;
import org.maplibre.android.style.sources.Source;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 implements e0, d0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7329a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f7330b;

    public c0(f0 f0Var) {
        this.f7330b = f0Var;
        f fVar = f0Var.P;
        fVar.f7348m.add(this);
        fVar.f7344i.add(this);
        fVar.e.add(this);
        fVar.f7338b.add(this);
        fVar.f7339c.add(this);
        fVar.f7341f.add(this);
    }

    @Override // org.maplibre.android.maps.d0
    public final void a(boolean z3) {
        v vVar = this.f7330b.T;
        if (vVar != null) {
            vVar.g();
        }
    }

    @Override // org.maplibre.android.maps.e0
    public final void b() {
        CameraPosition g5;
        v vVar = this.f7330b.T;
        if (vVar != null && (g5 = vVar.f7459d.g()) != null) {
            n0 n0Var = vVar.f7457b;
            n0Var.getClass();
            double d10 = -g5.bearing;
            n0Var.C = d10;
            mb.a aVar = n0Var.f7427d;
            if (aVar != null) {
                aVar.c(d10);
            }
        }
    }

    public final void c() {
        Iterator it;
        v vVar = this.f7330b.T;
        if (vVar != null) {
            ArrayList arrayList = vVar.f7461g;
            if (!((NativeMapView) vVar.f7456a).f7311f) {
                j0 j0Var = vVar.f7466l;
                if (j0Var != null) {
                    p pVar = j0Var.e;
                    int i10 = 0;
                    if (!j0Var.f7392f) {
                        j0Var.f7392f = true;
                        ArrayList arrayList2 = (ArrayList) pVar.f7449a;
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList2.get(i11);
                            i11++;
                            try {
                                j0Var.e((Source) obj);
                            } catch (CannotAddSourceException e) {
                                Logger.e("Style", "Failed to add source", e);
                            }
                        }
                        try {
                            it = ((ArrayList) pVar.f7450b).iterator();
                        } catch (CannotAddLayerException e10) {
                            Logger.e("Style", "Failed to add layer", e10);
                        }
                        if (it.hasNext()) {
                            it.next().getClass();
                            throw new ClassCastException();
                        }
                        ArrayList arrayList3 = (ArrayList) pVar.f7451c;
                        int size2 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList3.get(i12);
                            i12++;
                            ((i0) obj2).getClass();
                            j0Var.a(null, null);
                        }
                    }
                    org.maplibre.android.location.u uVar = vVar.f7464j;
                    if (uVar.f7215m) {
                        uVar.f7210h.c(uVar.f7204a.e(), uVar.f7206c);
                        uVar.f7211i.c(uVar.f7206c);
                        uVar.c();
                    }
                    zc zcVar = vVar.f7463i;
                    if (zcVar != null) {
                        zcVar.a(vVar.f7466l);
                    }
                    int size3 = arrayList.size();
                    while (i10 < size3) {
                        Object obj3 = arrayList.get(i10);
                        i10++;
                        ((zc) obj3).a(vVar.f7466l);
                    }
                } else if (za.b.P) {
                    throw new c8.f("No style to provide.", 13);
                }
                vVar.f7463i = null;
                arrayList.clear();
            }
        }
    }
}
