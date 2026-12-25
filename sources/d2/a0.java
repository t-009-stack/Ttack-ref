package d2;

import android.bluetooth.BluetoothGatt;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a0 implements r8.a {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ a0(int i10, int i11, z7.g gVar, z7.s sVar, BluetoothGatt bluetoothGatt) {
        this.Q = i10;
        this.R = i11;
        this.S = gVar;
        this.T = sVar;
        this.U = bluetoothGatt;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [c8.g, java.lang.Object] */
    @Override // r8.a
    public final Object a() {
        boolean z3;
        int i10;
        int i11 = this.P;
        ?? r22 = this.U;
        Object obj = this.T;
        Object obj2 = this.S;
        int i12 = this.R;
        int i13 = this.Q;
        switch (i11) {
            case 0:
                u uVar = (u) obj2;
                t0 t0Var = (t0) obj;
                int intValue = ((Number) r22.getValue()).intValue();
                boolean a10 = t0Var.a();
                if (t0Var.k() == i.P) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                long k10 = uVar.f2752f.k(i13);
                i4.l0 l0Var = uVar.f2752f;
                i4.p pVar = l0Var.f4762b;
                int i14 = i4.o0.f4777c;
                int i15 = (int) (k10 >> 32);
                int d10 = pVar.d(i15);
                int i16 = pVar.f4783f;
                if (d10 != intValue) {
                    if (intValue >= i16) {
                        i15 = l0Var.h(i16 - 1);
                    } else {
                        i15 = l0Var.h(intValue);
                    }
                }
                int i17 = (int) (k10 & 4294967295L);
                if (pVar.d(i17) != intValue) {
                    if (intValue >= i16) {
                        i17 = pVar.c(i16 - 1, false);
                    } else {
                        i17 = pVar.c(intValue, false);
                    }
                }
                if (i15 == i12) {
                    return uVar.a(i17);
                }
                if (i17 == i12) {
                    return uVar.a(i15);
                }
                if (!(a10 ^ z3) ? i13 >= i15 : i13 > i17) {
                    i15 = i17;
                }
                return uVar.a(i15);
            default:
                z7.g gVar = (z7.g) obj2;
                a8.n0 n0Var = ((z7.s) obj).f10675c;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) r22;
                if (i13 == 0 && i12 == 2) {
                    gVar.f10644i = true;
                    try {
                        if (bluetoothGatt.requestMtu(517)) {
                            n0Var.a(3000L, new z7.e(bluetoothGatt, gVar));
                        } else {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Exception unused) {
                        gVar.d(bluetoothGatt);
                    }
                } else if (i12 != 2 || i13 != 0) {
                    gVar.f10641f = null;
                    try {
                        bluetoothGatt.close();
                    } catch (Exception unused2) {
                    }
                    if (!gVar.f10644i && i13 != 0 && (i10 = gVar.f10647l) < 2) {
                        int i18 = i10 + 1;
                        gVar.f10647l = i18;
                        n0Var.a(i18 * 700, new z7.c(gVar, 1));
                    } else {
                        gVar.close();
                    }
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ a0(u uVar, int i10, int i11, t0 t0Var, c8.g gVar) {
        this.S = uVar;
        this.Q = i10;
        this.R = i11;
        this.T = t0Var;
        this.U = gVar;
    }
}
