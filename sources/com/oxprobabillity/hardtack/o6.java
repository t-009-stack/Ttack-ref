package com.oxprobabillity.hardtack;

import android.bluetooth.BluetoothGattServer;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o6 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ o6(int i10, Object obj, int i11) {
        this.P = i11;
        this.Q = i10;
        this.R = obj;
    }

    @Override // r8.a
    public final Object a() {
        BluetoothGattServer bluetoothGattServer;
        switch (this.P) {
            case 0:
                k2.z0 z0Var = (k2.z0) this.R;
                z8 z8Var = (z8) z0Var.getValue();
                List list = ((z8) z0Var.getValue()).f2435h;
                ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
                int i10 = 0;
                for (Object obj : list) {
                    int i11 = i10 + 1;
                    if (i10 >= 0) {
                        y8 y8Var = (y8) obj;
                        if (i10 == this.Q) {
                            boolean z3 = !y8Var.f2396b;
                            String str = y8Var.f2395a;
                            s8.j.f("text", str);
                            y8Var = new y8(str, z3);
                        }
                        arrayList.add(y8Var);
                        i10 = i11;
                    } else {
                        z.c.P();
                        throw null;
                    }
                }
                x5.M(z0Var, z8.a(z8Var, null, null, null, null, null, null, null, arrayList, 127));
                ka.a(2);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((k2.h1) this.R).i((this.Q * 1000) + System.currentTimeMillis() + 400);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                return Integer.valueOf(((d2.u) this.R).f2752f.f4762b.d(this.Q));
            case Logger.DEBUG /* 3 */:
                ((r8.c) this.R).g(Integer.valueOf(this.Q));
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                h2.a8 a8Var = (h2.a8) this.R;
                int b10 = a8Var.b();
                int i12 = this.Q;
                if (i12 != b10) {
                    a8Var.g(i12);
                }
                return c8.a0.f1343a;
            case 5:
                z7.g gVar = (z7.g) this.R;
                if (this.Q == 0) {
                    gVar.f10649n = false;
                    gVar.e();
                } else {
                    gVar.close();
                }
                return c8.a0.f1343a;
            default:
                z7.s sVar = (z7.s) this.R;
                if (sVar.f10681j && (bluetoothGattServer = sVar.f10690s) != null) {
                    if (this.Q == 0) {
                        sVar.f10691t = true;
                        sVar.a();
                    } else {
                        try {
                            bluetoothGattServer.close();
                        } catch (Exception unused) {
                        }
                        sVar.f10690s = null;
                    }
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ o6(Object obj, int i10, int i11) {
        this.P = i11;
        this.R = obj;
        this.Q = i10;
    }
}
