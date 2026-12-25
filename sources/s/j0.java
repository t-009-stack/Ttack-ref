package s;

import android.content.Context;
import android.util.ArrayMap;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import f0.g2;
import f0.q1;
import f0.q2;
import f0.t1;
import f0.u2;
import f0.w2;
import f0.x2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements x2 {

    /* renamed from: b, reason: collision with root package name */
    public final u0 f8155b;

    public j0(Context context) {
        this.f8155b = u0.b(context);
    }

    @Override // f0.x2
    public final f0.t0 a(w2 w2Var, int i10) {
        int i11;
        int i12;
        Object obj;
        f0.o1 m10 = f0.o1.m();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        f0.o1 m11 = f0.o1.m();
        ArrayList arrayList = new ArrayList();
        q1 a10 = q1.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int ordinal = w2Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 3 && v.a.f8981a.j(PreviewUnderExposureQuirk.class) == null) {
                i11 = 3;
            }
            i11 = 1;
        } else {
            if (i10 == 2) {
                i11 = 5;
            }
            i11 = 1;
        }
        f0.g gVar = u2.f3288t;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        t1 g5 = t1.g(m11);
        ArrayList arrayList10 = new ArrayList(arrayList);
        q2 q2Var = q2.f3266b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : a10.f3267a.keySet()) {
            arrayMap.put(str, a10.f3267a.get(str));
            arrayList6 = arrayList6;
        }
        m10.t(gVar, new g2(arrayList5, arrayList6, arrayList7, arrayList8, new f0.r0(arrayList9, g5, i11, arrayList10, false, new q2(arrayMap), null), null, null, 0, null));
        m10.t(u2.f3290v, i0.f8151a);
        HashSet hashSet2 = new HashSet();
        f0.o1 m12 = f0.o1.m();
        ArrayList arrayList11 = new ArrayList();
        q1 a11 = q1.a();
        int ordinal2 = w2Var.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 3 || v.a.f8981a.j(PreviewUnderExposureQuirk.class) != null) {
                i12 = 1;
            } else {
                i12 = 3;
            }
        } else if (i10 == 2) {
            i12 = 5;
        } else {
            i12 = 2;
        }
        f0.g gVar2 = u2.f3289u;
        ArrayList arrayList12 = new ArrayList(hashSet2);
        t1 g10 = t1.g(m12);
        ArrayList arrayList13 = new ArrayList(arrayList11);
        q2 q2Var2 = q2.f3266b;
        ArrayMap arrayMap2 = new ArrayMap();
        for (String str2 : a11.f3267a.keySet()) {
            arrayMap2.put(str2, a11.f3267a.get(str2));
        }
        m10.t(gVar2, new f0.r0(arrayList12, g10, i12, arrayList13, false, new q2(arrayMap2), null));
        f0.g gVar3 = u2.f3291w;
        if (w2Var == w2.P) {
            obj = y0.f8279b;
        } else {
            obj = f0.f8112a;
        }
        m10.t(gVar3, obj);
        if (w2Var == w2.Q) {
            m10.t(f0.e1.f3159p, this.f8155b.e());
        }
        m10.t(f0.e1.f3154k, Integer.valueOf(this.f8155b.c(true).getRotation()));
        if (w2Var == w2.S || w2Var == w2.T) {
            m10.t(u2.B, Boolean.TRUE);
        }
        return t1.g(m10);
    }
}
