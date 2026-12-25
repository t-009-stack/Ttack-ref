package z7;

import android.bluetooth.BluetoothGatt;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e implements r8.a {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ BluetoothGatt Q;
    public final /* synthetic */ g R;

    public /* synthetic */ e(BluetoothGatt bluetoothGatt, g gVar) {
        this.Q = bluetoothGatt;
        this.R = gVar;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                BluetoothGatt bluetoothGatt = this.R.f10641f;
                BluetoothGatt bluetoothGatt2 = this.Q;
                if (bluetoothGatt2 == bluetoothGatt) {
                    try {
                        bluetoothGatt2.requestConnectionPriority(0);
                    } catch (Exception unused) {
                    }
                }
                return c8.a0.f1343a;
            default:
                g gVar = this.R;
                BluetoothGatt bluetoothGatt3 = gVar.f10641f;
                BluetoothGatt bluetoothGatt4 = this.Q;
                if (bluetoothGatt4 == bluetoothGatt3 && !gVar.f10645j) {
                    gVar.d(bluetoothGatt4);
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ e(BluetoothGatt bluetoothGatt, g gVar, s sVar) {
        this.Q = bluetoothGatt;
        this.R = gVar;
    }
}
