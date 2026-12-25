package com.oxprobabillity.hardtack;

import android.hardware.camera2.CameraCharacteristics;
import com.github.luben.zstd.BuildConfig;
import java.util.Comparator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 implements Comparator {
    public final /* synthetic */ int P;

    public /* synthetic */ w0(int i10) {
        this.P = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num;
        Integer num2;
        long j7;
        int i10;
        int i11 = 1;
        switch (this.P) {
            case 0:
                Integer num3 = 2;
                c8.j jVar = (c8.j) obj;
                Object obj3 = jVar.P;
                y0 y0Var = y0.f2389a;
                if (s8.j.b(obj3, y0.c())) {
                    num = 0;
                } else if (s8.j.b(jVar.P, "eng")) {
                    num = 1;
                } else {
                    num = num3;
                }
                c8.j jVar2 = (c8.j) obj2;
                if (s8.j.b(jVar2.P, y0.c())) {
                    num3 = 0;
                } else if (s8.j.b(jVar2.P, "eng")) {
                    num3 = 1;
                }
                return f2.d.k(num, num3);
            case BuildConfig.VERSION_CODE /* 1 */:
                return f2.d.k(Long.valueOf(((s1) obj).f2168k), Long.valueOf(((s1) obj2).f2168k));
            case Logger.VERBOSE /* 2 */:
                return f2.d.k(Long.valueOf(((s1) obj).f2168k), Long.valueOf(((s1) obj2).f2168k));
            case Logger.DEBUG /* 3 */:
                return f2.d.k(Long.valueOf(((c2) obj).f1507d), Long.valueOf(((c2) obj2).f1507d));
            case Logger.INFO /* 4 */:
                Integer num4 = 0;
                c2 c2Var = (c2) obj2;
                if (h2.a(c2Var) != null) {
                    num2 = 2;
                } else {
                    h2 h2Var = h2.f1698a;
                    if (h2.g().containsKey(c2Var.f1504a)) {
                        num2 = 1;
                    } else {
                        num2 = num4;
                    }
                }
                c2 c2Var2 = (c2) obj;
                if (h2.a(c2Var2) != null) {
                    num4 = 2;
                } else {
                    h2 h2Var2 = h2.f1698a;
                    if (h2.g().containsKey(c2Var2.f1504a)) {
                        num4 = 1;
                    }
                }
                return f2.d.k(num2, num4);
            case 5:
                return f2.d.k(((c2) obj).f1505b, ((c2) obj2).f1505b);
            case 6:
                o7 o7Var = (o7) obj;
                o7 o7Var2 = (o7) obj2;
                return f2.d.k(Long.valueOf(o7Var.f1981c - (o7Var.e.size() * o7Var.f1982d)), Long.valueOf(o7Var2.f1981c - (o7Var2.e.size() * o7Var2.f1982d)));
            case 7:
                return f2.d.k((Double) ((c8.j) obj2).Q, (Double) ((c8.j) obj).Q);
            case 8:
                return f2.d.k(Long.valueOf(((ab) obj2).f1445b), Long.valueOf(((ab) obj).f1445b));
            case j1.d.f4947d /* 9 */:
                return f2.d.k(Long.valueOf(((ab) obj2).f1446c), Long.valueOf(((ab) obj).f1446c));
            case j1.d.f4948f /* 10 */:
                return f2.d.k(Long.valueOf(((s1) obj).f2168k), Long.valueOf(((s1) obj2).f2168k));
            case 11:
                return f2.d.k((Integer) ((c8.j) obj).P, (Integer) ((c8.j) obj2).P);
            case 12:
                return f2.d.k((Double) ((c8.j) obj2).Q, (Double) ((c8.j) obj).Q);
            case 13:
                return f2.d.k(((p3) obj).f2031a.f1970a, ((p3) obj2).f2031a.f1970a);
            case 14:
                return f2.d.k((Double) ((c8.j) obj2).P, (Double) ((c8.j) obj).P);
            case j1.d.f4950h /* 15 */:
                Long l10 = ((hn) obj).f1769f;
                long j9 = Long.MAX_VALUE;
                if (l10 != null) {
                    j7 = l10.longValue();
                } else {
                    j7 = Long.MAX_VALUE;
                }
                Long valueOf = Long.valueOf(j7);
                Long l11 = ((hn) obj2).f1769f;
                if (l11 != null) {
                    j9 = l11.longValue();
                }
                return f2.d.k(valueOf, Long.valueOf(j9));
            default:
                eo eoVar = eo.f1601a;
                CameraCharacteristics cameraCharacteristics = eo.a().getCameraCharacteristics((String) obj);
                CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
                Integer num5 = (Integer) cameraCharacteristics.get(key);
                if (num5 != null && num5.intValue() == 1) {
                    i10 = 0;
                } else {
                    i10 = 1;
                }
                Integer valueOf2 = Integer.valueOf(i10);
                Integer num6 = (Integer) eo.a().getCameraCharacteristics((String) obj2).get(key);
                if (num6 != null && num6.intValue() == 1) {
                    i11 = 0;
                }
                return f2.d.k(valueOf2, Integer.valueOf(i11));
        }
    }
}
