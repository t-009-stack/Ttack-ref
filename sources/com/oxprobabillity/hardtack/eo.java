package com.oxprobabillity.hardtack;

import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class eo {

    /* renamed from: g, reason: collision with root package name */
    public static d9.p1 f1606g;

    /* renamed from: i, reason: collision with root package name */
    public static float f1608i;

    /* renamed from: a, reason: collision with root package name */
    public static final eo f1601a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1602b = k2.s.x(Boolean.FALSE);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f1603c = k2.s.x(null);

    /* renamed from: d, reason: collision with root package name */
    public static final c8.o f1604d = z.c.I(new cn(9));
    public static final c8.o e = z.c.I(new cn(10));

    /* renamed from: f, reason: collision with root package name */
    public static final c8.o f1605f = z.c.I(new cn(11));

    /* renamed from: h, reason: collision with root package name */
    public static final ExecutorService f1607h = Executors.newSingleThreadExecutor();

    public static CameraManager a() {
        return (CameraManager) f1604d.getValue();
    }

    public static String b() {
        return (String) f1603c.getValue();
    }

    public static int c() {
        return ((Number) f1605f.getValue()).intValue();
    }

    public static boolean d() {
        return ((Boolean) f1602b.getValue()).booleanValue();
    }

    public static void e(String str, List list, boolean z3, boolean z10) {
        s8.j.f("name", str);
        s8.j.f("beats", list);
        g();
        if (list.isEmpty()) {
            return;
        }
        f1603c.setValue(str);
        f1606g = d9.z.r(h7.f1718b, null, null, new co(list, z10, z3, null), 3);
    }

    public static void f(float f10, final boolean z3) {
        final float f11;
        f1602b.setValue(Boolean.valueOf(z3));
        final String str = (String) e.getValue();
        if (str == null) {
            return;
        }
        if (z3) {
            f11 = f2.e.k(f10, 0.05f, 1.0f);
        } else {
            f11 = 0.0f;
        }
        f1608i = f11;
        f1607h.execute(new Runnable() { // from class: com.oxprobabillity.hardtack.bo
            @Override // java.lang.Runnable
            public final void run() {
                float f12 = eo.f1608i;
                float f13 = f11;
                boolean z10 = z3;
                if (f12 != f13 && z10) {
                    return;
                }
                eo eoVar = eo.f1601a;
                String str2 = str;
                if (z10) {
                    try {
                        if (Build.VERSION.SDK_INT >= 33 && eo.c() > 1) {
                            eo.a().turnOnTorchWithStrengthLevel(str2, f2.e.l((int) (f13 * eo.c()), 1, eo.c()));
                            return;
                        }
                    } catch (Throwable th) {
                        za.b.d(th);
                        return;
                    }
                }
                eo.a().setTorchMode(str2, z10);
            }
        });
    }

    public static void g() {
        d9.p1 p1Var = f1606g;
        if (p1Var != null) {
            p1Var.e(null);
        }
        f1606g = null;
        if (d() || b() != null) {
            f(1.0f, false);
        }
        rn rnVar = nn.f1969a;
        if (rnVar != null) {
            rnVar.f2154d = false;
        }
        nn.f1969a = null;
        f1603c.setValue(null);
    }
}
