package z7;

import a8.b1;
import a8.c1;
import a8.n0;
import a8.p0;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothGattService;
import android.os.Build;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements a8.a {

    /* renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f10654a;

    /* renamed from: b, reason: collision with root package name */
    public r8.c f10655b;

    /* renamed from: c, reason: collision with root package name */
    public r8.a f10656c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10657d;
    public p0 e = new p0();

    /* renamed from: f, reason: collision with root package name */
    public boolean f10658f;

    /* renamed from: g, reason: collision with root package name */
    public int f10659g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10660h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ s f10661i;

    public i(s sVar, BluetoothDevice bluetoothDevice) {
        this.f10661i = sVar;
        this.f10654a = bluetoothDevice;
    }

    @Override // a8.a
    public final void a(byte[] bArr) {
        if (!this.f10657d) {
            this.e.a(bArr);
            f();
        }
    }

    @Override // a8.a
    public final void b(c1 c1Var) {
        this.f10656c = c1Var;
    }

    @Override // a8.a
    public final void c(b1 b1Var) {
        this.f10655b = b1Var;
    }

    @Override // a8.a
    public final void close() {
        if (!this.f10657d) {
            this.f10657d = true;
            this.e = new p0();
            this.f10660h = true;
            f();
            s sVar = this.f10661i;
            if (sVar.f10681j && sVar.f10680i) {
                sVar.f10675c.a(1500L, new d(1, sVar, this));
            } else {
                d();
            }
        }
        e();
    }

    public final void d() {
        s sVar = this.f10661i;
        HashMap hashMap = sVar.e;
        BluetoothDevice bluetoothDevice = this.f10654a;
        if (!hashMap.containsKey(bluetoothDevice.getAddress())) {
            try {
                BluetoothGattServer bluetoothGattServer = sVar.f10690s;
                if (bluetoothGattServer != null) {
                    bluetoothGattServer.cancelConnection(bluetoothDevice);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void e() {
        this.f10657d = true;
        r8.a aVar = this.f10656c;
        this.f10656c = null;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void f() {
        int i10;
        s sVar = this.f10661i;
        n0 n0Var = sVar.f10675c;
        if (!this.f10658f) {
            p0 p0Var = this.e;
            if (p0Var.f246b >= p0Var.f247c) {
                if (this.f10660h) {
                    this.f10660h = false;
                    g(new byte[0]);
                    return;
                }
                return;
            }
            Integer num = (Integer) sVar.f10693v.get(this.f10654a.getAddress());
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 23;
            }
            int l10 = f2.e.l(i10 - 3, 20, 512);
            byte[] bArr = p0Var.f245a;
            int i11 = p0Var.f246b;
            byte[] Z = d8.l.Z(bArr, i11, Math.min(p0Var.f247c, l10 + i11));
            if (g(Z)) {
                this.f10658f = true;
                this.f10659g = 0;
                this.e.d(Z.length);
                return;
            }
            int i12 = this.f10659g + 1;
            this.f10659g = i12;
            if (i12 < 40) {
                final int i13 = 0;
                n0Var.a(50L, new r8.a(this) { // from class: z7.h
                    public final /* synthetic */ i Q;

                    {
                        this.Q = this;
                    }

                    @Override // r8.a
                    public final Object a() {
                        int i14 = i13;
                        i iVar = this.Q;
                        switch (i14) {
                            case 0:
                                iVar.f();
                                break;
                            default:
                                iVar.close();
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                });
            } else {
                final int i14 = 1;
                n0Var.b(new r8.a(this) { // from class: z7.h
                    public final /* synthetic */ i Q;

                    {
                        this.Q = this;
                    }

                    @Override // r8.a
                    public final Object a() {
                        int i142 = i14;
                        i iVar = this.Q;
                        switch (i142) {
                            case 0:
                                iVar.f();
                                break;
                            default:
                                iVar.close();
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                });
            }
        }
    }

    public final boolean g(byte[] bArr) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        int notifyCharacteristicChanged;
        try {
            BluetoothGattServer bluetoothGattServer = this.f10661i.f10690s;
            if (bluetoothGattServer != null) {
                BluetoothGattService service = bluetoothGattServer.getService(s.f10670w);
                if (service != null) {
                    bluetoothGattCharacteristic = service.getCharacteristic(s.f10671x);
                } else {
                    bluetoothGattCharacteristic = null;
                }
                if (bluetoothGattCharacteristic != null) {
                    int i10 = Build.VERSION.SDK_INT;
                    BluetoothDevice bluetoothDevice = this.f10654a;
                    if (i10 >= 33) {
                        notifyCharacteristicChanged = bluetoothGattServer.notifyCharacteristicChanged(bluetoothDevice, bluetoothGattCharacteristic, false, bArr);
                        if (notifyCharacteristicChanged != 0) {
                            throw new IllegalStateException("Check failed.");
                        }
                        return true;
                    }
                    bluetoothGattCharacteristic.setValue(bArr);
                    if (bluetoothGattServer.notifyCharacteristicChanged(bluetoothDevice, bluetoothGattCharacteristic, false)) {
                        return true;
                    }
                    throw new IllegalStateException("Check failed.");
                }
                throw new IllegalStateException("Required value was null.");
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // a8.a
    public final void start() {
    }
}
