package z7;

import a8.j0;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattServerCallback;
import android.bluetooth.BluetoothGattService;
import com.oxprobabillity.hardtack.o6;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends BluetoothGattServerCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f10662a;

    public m(s sVar) {
        this.f10662a = sVar;
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onCharacteristicWriteRequest(final BluetoothDevice bluetoothDevice, final int i10, BluetoothGattCharacteristic bluetoothGattCharacteristic, final boolean z3, final boolean z10, final int i11, byte[] bArr) {
        byte[] bArr2;
        s8.j.f("d", bluetoothDevice);
        s8.j.f("c", bluetoothGattCharacteristic);
        if (bArr != null) {
            bArr2 = Arrays.copyOf(bArr, bArr.length);
            s8.j.e("copyOf(...)", bArr2);
        } else {
            bArr2 = new byte[0];
        }
        final byte[] bArr3 = bArr2;
        final s sVar = this.f10662a;
        sVar.f10675c.b(new r8.a() { // from class: z7.k
            @Override // r8.a
            public final Object a() {
                i iVar;
                r8.c cVar;
                int i12;
                int i13 = i10;
                s sVar2 = s.this;
                HashMap hashMap = sVar2.f10677f;
                BluetoothDevice bluetoothDevice2 = bluetoothDevice;
                i iVar2 = (i) hashMap.get(bluetoothDevice2.getAddress());
                if (iVar2 != null && !iVar2.f10657d && !z3 && i11 == 0) {
                    iVar = iVar2;
                } else {
                    iVar = null;
                }
                if (z10) {
                    if (iVar == null) {
                        i12 = 3;
                    } else {
                        i12 = 0;
                    }
                    try {
                        BluetoothGattServer bluetoothGattServer = sVar2.f10690s;
                        if (bluetoothGattServer != null) {
                            bluetoothGattServer.sendResponse(bluetoothDevice2, i13, i12, 0, null);
                        }
                    } catch (Exception unused) {
                    }
                }
                byte[] bArr4 = bArr3;
                if (bArr4.length != 0 && iVar != null && (cVar = iVar.f10655b) != null) {
                    cVar.g(bArr4);
                }
                return c8.a0.f1343a;
            }
        });
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onConnectionStateChange(BluetoothDevice bluetoothDevice, int i10, int i11) {
        s8.j.f("d", bluetoothDevice);
        if (i11 == 0) {
            s sVar = this.f10662a;
            sVar.f10675c.b(new d(2, sVar, bluetoothDevice));
        }
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onDescriptorReadRequest(BluetoothDevice bluetoothDevice, int i10, int i11, BluetoothGattDescriptor bluetoothGattDescriptor) {
        s8.j.f("d", bluetoothDevice);
        s8.j.f("x", bluetoothGattDescriptor);
        s sVar = this.f10662a;
        sVar.f10675c.b(new j(sVar, bluetoothDevice, i10, 3));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onDescriptorWriteRequest(final BluetoothDevice bluetoothDevice, final int i10, BluetoothGattDescriptor bluetoothGattDescriptor, boolean z3, final boolean z10, int i11, byte[] bArr) {
        final boolean z11;
        s8.j.f("d", bluetoothDevice);
        s8.j.f("x", bluetoothGattDescriptor);
        if (bArr != null && bArr.length != 0 && (bArr[0] & 1) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        final s sVar = this.f10662a;
        sVar.f10675c.b(new r8.a() { // from class: z7.l
            @Override // r8.a
            public final Object a() {
                s sVar2 = s.this;
                j0 j0Var = sVar2.f10673a;
                int i12 = i10;
                boolean z12 = sVar2.f10681j;
                HashMap hashMap = sVar2.f10677f;
                if (z12) {
                    boolean z13 = z10;
                    BluetoothDevice bluetoothDevice2 = bluetoothDevice;
                    if (z13) {
                        try {
                            BluetoothGattServer bluetoothGattServer = sVar2.f10690s;
                            if (bluetoothGattServer != null) {
                                bluetoothGattServer.sendResponse(bluetoothDevice2, i12, 0, 0, null);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    i iVar = (i) hashMap.remove(bluetoothDevice2.getAddress());
                    if (iVar != null) {
                        iVar.e();
                    }
                    if (!z11) {
                        if (iVar != null) {
                            iVar.d();
                        }
                    } else {
                        i iVar2 = new i(sVar2, bluetoothDevice2);
                        hashMap.put(bluetoothDevice2.getAddress(), iVar2);
                        try {
                            BluetoothGattServer bluetoothGattServer2 = sVar2.f10690s;
                            if (bluetoothGattServer2 != null) {
                                bluetoothGattServer2.connect(bluetoothDevice2, false);
                            }
                        } catch (Exception unused2) {
                        }
                        a8.p pVar = a8.p.Q;
                        if (j0Var.e(pVar) >= 9) {
                            iVar2.close();
                        } else {
                            j0Var.b(iVar2, pVar, false, null);
                        }
                    }
                }
                return c8.a0.f1343a;
            }
        });
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onExecuteWrite(BluetoothDevice bluetoothDevice, int i10, boolean z3) {
        s8.j.f("d", bluetoothDevice);
        s sVar = this.f10662a;
        sVar.f10675c.b(new j(sVar, bluetoothDevice, i10, 1));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onMtuChanged(BluetoothDevice bluetoothDevice, int i10) {
        s8.j.f("d", bluetoothDevice);
        s sVar = this.f10662a;
        sVar.f10675c.b(new j(sVar, bluetoothDevice, i10, 2));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onNotificationSent(BluetoothDevice bluetoothDevice, int i10) {
        s8.j.f("d", bluetoothDevice);
        s sVar = this.f10662a;
        sVar.f10675c.b(new j(sVar, bluetoothDevice, i10, 0));
    }

    @Override // android.bluetooth.BluetoothGattServerCallback
    public final void onServiceAdded(int i10, BluetoothGattService bluetoothGattService) {
        s8.j.f("s", bluetoothGattService);
        s sVar = this.f10662a;
        sVar.f10675c.b(new o6(sVar, i10, 6));
    }
}
