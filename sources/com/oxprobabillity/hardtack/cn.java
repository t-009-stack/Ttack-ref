package com.oxprobabillity.hardtack;

import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayInputStream;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Iterator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class cn implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ cn(int i10) {
        this.P = i10;
    }

    @Override // r8.a
    public final Object a() {
        Object d10;
        Object obj;
        CameraCharacteristics.Key key;
        int i10 = this.P;
        Object obj2 = null;
        int i11 = 1;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                return new k2.h1(0L);
            case BuildConfig.VERSION_CODE /* 1 */:
                int b10 = nh.b() - 1;
                uk ukVar = uk.f2252a;
                long l10 = f2.e.l(b10, 1, 50);
                ukVar.getClass();
                uk.B.E(uk.f2253b[25], Long.valueOf(l10));
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                int b11 = nh.b() + 1;
                uk ukVar2 = uk.f2252a;
                long l11 = f2.e.l(b11, 1, 50);
                ukVar2.getClass();
                uk.B.E(uk.f2253b[25], Long.valueOf(l11));
                return a0Var;
            case Logger.DEBUG /* 3 */:
                return q9.q0.d("com.oxprobabillity.hardtack.Supply.Kind", gn.values());
            case Logger.INFO /* 4 */:
                nm nmVar = nm.f1961a;
                nm.d();
                return a0Var;
            case 5:
                nm nmVar2 = nm.f1961a;
                nm.d();
                return a0Var;
            case 6:
                return k2.s.x(BuildConfig.FLAVOR);
            case 7:
                return k2.s.x(BuildConfig.FLAVOR);
            case 8:
                nm nmVar3 = nm.f1961a;
                nm.d();
                return a0Var;
            case j1.d.f4947d /* 9 */:
                Object systemService = h7.g().getSystemService("camera");
                s8.j.d("null cannot be cast to non-null type android.hardware.camera2.CameraManager", systemService);
                return (CameraManager) systemService;
            case j1.d.f4948f /* 10 */:
                eo eoVar = eo.f1601a;
                try {
                    Object[] cameraIdList = eo.a().getCameraIdList();
                    s8.j.e("getCameraIdList(...)", cameraIdList);
                    w0 w0Var = new w0(16);
                    if (cameraIdList.length != 0) {
                        cameraIdList = Arrays.copyOf(cameraIdList, cameraIdList.length);
                        s8.j.e("copyOf(...)", cameraIdList);
                        d8.l.n0(cameraIdList, w0Var);
                    }
                    Iterator it = d8.l.M(cameraIdList).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (s8.j.b(eo.a().getCameraCharacteristics((String) obj).get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    d10 = (String) obj;
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (!(d10 instanceof c8.l)) {
                    obj2 = d10;
                }
                return (String) obj2;
            case 11:
                eo eoVar2 = eo.f1601a;
                String str = (String) eo.e.getValue();
                if (Build.VERSION.SDK_INT >= 33 && str != null) {
                    CameraCharacteristics cameraCharacteristics = eo.a().getCameraCharacteristics(str);
                    key = CameraCharacteristics.FLASH_INFO_STRENGTH_MAXIMUM_LEVEL;
                    Integer num = (Integer) cameraCharacteristics.get(key);
                    if (num != null) {
                        i11 = num.intValue();
                    }
                }
                return Integer.valueOf(i11);
            case 12:
                if (((uj) zo.f2448a.getValue()) != null) {
                    uk ukVar3 = uk.f2252a;
                    long currentTimeMillis = System.currentTimeMillis();
                    ukVar3.getClass();
                    cc.a aVar = uk.J;
                    y8.d[] dVarArr = uk.f2253b;
                    aVar.E(dVarArr[33], Long.valueOf(currentTimeMillis));
                    uk.I.E(dVarArr[32], Long.valueOf(r8.f2243a));
                }
                return a0Var;
            case 13:
                d9.p1 p1Var = zo.f2452f;
                if (p1Var != null) {
                    p1Var.e(null);
                }
                zo.f(xo.P);
                return a0Var;
            case 14:
                k2.j1 j1Var = zo.f2448a;
                p.h(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + h7.g().getPackageName())));
                return a0Var;
            case j1.d.f4950h /* 15 */:
                zo.a();
                return a0Var;
            case 16:
                zo.a();
                return a0Var;
            case 17:
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                return keyStore;
            case 18:
                return new q9.d(q9.c1.f7711a, 1);
            case 19:
                return new q9.d(q9.c1.f7711a, 1);
            case 20:
                return new q9.d(q9.c1.f7711a, 1);
            case 21:
                return new q9.d(q9.c1.f7711a, 1);
            case 22:
                return new ByteArrayInputStream(new byte[0]);
            case 23:
                k2.c0 c0Var = d1.y0.f2636a;
                return d1.i0.f2515a;
            case 24:
                return new d1.l1();
            case 25:
                return new d1.t1(0);
            case 26:
                k9.e eVar = d9.j0.f2961a;
                return k9.d.R;
            case 27:
                return new d2.h1(1L);
            case 28:
                k2.c0 c0Var2 = d2.i1.f2697a;
                return null;
            default:
                return d2.b2.f2647b;
        }
    }
}
