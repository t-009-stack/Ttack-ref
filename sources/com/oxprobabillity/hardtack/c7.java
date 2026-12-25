package com.oxprobabillity.hardtack;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c7 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ c7(int i10, BluetoothGatt bluetoothGatt, z7.g gVar, z7.s sVar) {
        this.P = 4;
        this.R = bluetoothGatt;
        this.S = gVar;
        this.Q = i10;
    }

    @Override // r8.a
    public final Object a() {
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        BluetoothGattDescriptor bluetoothGattDescriptor;
        int writeDescriptor;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2;
        switch (this.P) {
            case 0:
                k2.g1 g1Var = (k2.g1) this.R;
                k2.g1 g1Var2 = (k2.g1) this.S;
                g1Var.i(this.Q);
                g1Var2.i(0);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                d9.z.r((d9.x) this.R, null, null, new ja((o1.b) this.S, this.Q, null, 0), 3);
                break;
            case Logger.VERBOSE /* 2 */:
                k2.g1 g1Var3 = (k2.g1) this.R;
                k2.z0 z0Var = (k2.z0) this.S;
                ka.a(2);
                g1Var3.i(0);
                z0Var.setValue(Integer.valueOf(this.Q));
                break;
            case Logger.DEBUG /* 3 */:
                String str = (String) this.R;
                q9.u uVar = (q9.u) this.S;
                int i10 = this.Q;
                o9.e[] eVarArr = new o9.e[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    eVarArr[i11] = f2.g.l(str + '.' + uVar.e[i11], o9.i.f7133k, new o9.e[0]);
                }
                return eVarArr;
            case Logger.INFO /* 4 */:
                BluetoothGatt bluetoothGatt = (BluetoothGatt) this.R;
                z7.g gVar = (z7.g) this.S;
                BluetoothGattService service = bluetoothGatt.getService(z7.s.f10670w);
                if (service != null) {
                    bluetoothGattCharacteristic = service.getCharacteristic(z7.s.f10671x);
                } else {
                    bluetoothGattCharacteristic = null;
                }
                if (bluetoothGattCharacteristic != null) {
                    bluetoothGattDescriptor = bluetoothGattCharacteristic.getDescriptor(z7.s.f10672y);
                } else {
                    bluetoothGattDescriptor = null;
                }
                boolean z3 = false;
                if (gVar.e) {
                    gVar.f10649n = false;
                    if (bluetoothGattCharacteristic != null && (bluetoothGattCharacteristic2 = gVar.f10642g) != null && bluetoothGattCharacteristic.getInstanceId() == bluetoothGattCharacteristic2.getInstanceId()) {
                        gVar.e();
                    } else {
                        gVar.close();
                    }
                } else if (this.Q == 0 && bluetoothGattCharacteristic != null && bluetoothGattDescriptor != null) {
                    gVar.f10642g = bluetoothGattCharacteristic;
                    try {
                        if (bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true)) {
                            byte[] bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
                            if (Build.VERSION.SDK_INT >= 33) {
                                writeDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor, bArr);
                                if (writeDescriptor == 0) {
                                    z3 = true;
                                }
                            } else {
                                bluetoothGattDescriptor.setValue(bArr);
                                z3 = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
                            }
                            if (!z3) {
                                throw new IllegalStateException("Check failed.");
                            }
                        } else {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Exception unused) {
                        gVar.close();
                    }
                } else {
                    try {
                        bluetoothGatt.getClass().getMethod("refresh", null).invoke(bluetoothGatt, null);
                    } catch (Exception unused2) {
                    }
                    gVar.close();
                }
                return c8.a0.f1343a;
            default:
                z7.b0 b0Var = (z7.b0) this.R;
                r8.a aVar = (r8.a) this.S;
                if (b0Var.f10631k && b0Var.f10632l == this.Q) {
                    aVar.a();
                }
                return c8.a0.f1343a;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ c7(int i10, d9.x xVar, o1.b bVar) {
        this.P = 1;
        this.R = xVar;
        this.S = bVar;
        this.Q = i10;
    }

    public /* synthetic */ c7(Object obj, int i10, Object obj2, int i11) {
        this.P = i11;
        this.Q = i10;
        this.R = obj;
        this.S = obj2;
    }

    public /* synthetic */ c7(z7.b0 b0Var, int i10, r8.a aVar) {
        this.P = 5;
        this.R = b0Var;
        this.Q = i10;
        this.S = aVar;
    }
}
