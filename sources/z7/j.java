package z7;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattServer;
import com.github.luben.zstd.BuildConfig;
import java.util.HashMap;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ s Q;
    public final /* synthetic */ BluetoothDevice R;
    public final /* synthetic */ int S;

    public /* synthetic */ j(s sVar, BluetoothDevice bluetoothDevice, int i10, int i11) {
        this.P = i11;
        this.Q = sVar;
        this.R = bluetoothDevice;
        this.S = i10;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        int i11 = this.S;
        BluetoothDevice bluetoothDevice = this.R;
        boolean z3 = true;
        c8.a0 a0Var = c8.a0.f1343a;
        s sVar = this.Q;
        switch (i10) {
            case 0:
                i iVar = (i) sVar.f10677f.get(bluetoothDevice.getAddress());
                if (iVar != null) {
                    if (i11 != 0) {
                        z3 = false;
                    }
                    iVar.f10658f = false;
                    if (!z3 && !iVar.f10657d) {
                        iVar.close();
                    } else {
                        iVar.f();
                    }
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                BluetoothDevice bluetoothDevice2 = this.R;
                int i12 = this.S;
                UUID uuid = s.f10670w;
                try {
                    BluetoothGattServer bluetoothGattServer = sVar.f10690s;
                    if (bluetoothGattServer != null) {
                        bluetoothGattServer.sendResponse(bluetoothDevice2, i12, 0, 0, null);
                    }
                } catch (Exception unused) {
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                sVar.f10693v.put(bluetoothDevice.getAddress(), Integer.valueOf(i11));
                return a0Var;
            default:
                int i13 = this.S;
                HashMap hashMap = sVar.f10677f;
                BluetoothDevice bluetoothDevice3 = this.R;
                byte[] bArr = {hashMap.containsKey(bluetoothDevice3.getAddress()), 0};
                try {
                    BluetoothGattServer bluetoothGattServer2 = sVar.f10690s;
                    if (bluetoothGattServer2 != null) {
                        bluetoothGattServer2.sendResponse(bluetoothDevice3, i13, 0, 0, bArr);
                    }
                } catch (Exception unused2) {
                }
                return a0Var;
        }
    }
}
