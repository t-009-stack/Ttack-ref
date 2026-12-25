package com.oxprobabillity.hardtack;

import android.content.Intent;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class zo {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f2448a = k2.s.x(null);

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f2449b = k2.s.x(xo.P);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.f1 f2450c = new k2.f1(0.0f);

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f2451d = k2.s.x(null);
    public static d9.p1 e;

    /* renamed from: f, reason: collision with root package name */
    public static d9.p1 f2452f;

    public static void a() {
        uj b10 = b();
        if (b10 != null) {
            h8.c cVar = null;
            f2451d.setValue(null);
            if (((xo) f2449b.getValue()) == xo.S) {
                e();
                return;
            }
            d9.p1 p1Var = f2452f;
            if (p1Var != null && p1Var.c()) {
                return;
            }
            f(xo.Q);
            f2450c.i(0.0f);
            f2452f = d9.z.r(h7.f1718b, null, null, new yo(b10, cVar, 1), 3);
        }
    }

    public static uj b() {
        k2.j1 j1Var = f2448a;
        uj ujVar = (uj) j1Var.getValue();
        if (ujVar != null && ujVar.f2243a > 6 && ujVar.f2248g <= Build.VERSION.SDK_INT) {
            return (uj) j1Var.getValue();
        }
        return null;
    }

    public static File c() {
        File file = new File(h7.g().getCacheDir(), "shared");
        file.mkdirs();
        return new File(file, "Hardtack-update.apk");
    }

    public static boolean d() {
        uj b10 = b();
        if (b10 != null) {
            if (6 < b10.f2246d || b10.e.contains(6)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void e() {
        if (!h7.g().getPackageManager().canRequestPackageInstalls()) {
            f(xo.R);
            return;
        }
        f(xo.S);
        Intent addFlags = new Intent("android.intent.action.VIEW").setDataAndType(FileProvider.d(h7.g(), e2.a.i(h7.g().getPackageName(), ".files"), c()), "application/vnd.android.package-archive").addFlags(1);
        s8.j.e("addFlags(...)", addFlags);
        p.h(addFlags);
    }

    public static void f(xo xoVar) {
        f2449b.setValue(xoVar);
    }
}
