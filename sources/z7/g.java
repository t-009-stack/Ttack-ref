package z7;

import a8.b1;
import a8.c1;
import a8.e1;
import a8.n0;
import a8.p0;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;
import com.oxprobabillity.hardtack.c7;
import com.oxprobabillity.hardtack.no;
import com.oxprobabillity.hardtack.o6;
import com.oxprobabillity.hardtack.zl;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends BluetoothGattCallback implements a8.a {

    /* renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f10637a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10638b;

    /* renamed from: c, reason: collision with root package name */
    public r8.c f10639c;

    /* renamed from: d, reason: collision with root package name */
    public r8.a f10640d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public BluetoothGatt f10641f;

    /* renamed from: g, reason: collision with root package name */
    public BluetoothGattCharacteristic f10642g;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10644i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10645j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10646k;

    /* renamed from: l, reason: collision with root package name */
    public int f10647l;

    /* renamed from: n, reason: collision with root package name */
    public boolean f10649n;

    /* renamed from: o, reason: collision with root package name */
    public int f10650o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f10651p;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ s f10653r;

    /* renamed from: h, reason: collision with root package name */
    public int f10643h = 23;

    /* renamed from: m, reason: collision with root package name */
    public final p0 f10648m = new p0();

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f10652q = new ArrayList();

    public g(s sVar, BluetoothDevice bluetoothDevice, String str) {
        this.f10653r = sVar;
        this.f10637a = bluetoothDevice;
        this.f10638b = str;
    }

    @Override // a8.a
    public final void a(byte[] bArr) {
        if (!this.f10646k) {
            this.f10648m.a(bArr);
            e();
        }
    }

    @Override // a8.a
    public final void b(c1 c1Var) {
        this.f10640d = c1Var;
    }

    @Override // a8.a
    public final void c(b1 b1Var) {
        this.f10639c = b1Var;
    }

    @Override // a8.a
    public final void close() {
        if (!this.f10646k) {
            this.f10646k = true;
            s sVar = this.f10653r;
            sVar.e.remove(this.f10638b, this);
            BluetoothGatt bluetoothGatt = this.f10641f;
            this.f10641f = null;
            if (bluetoothGatt != null) {
                try {
                    bluetoothGatt.disconnect();
                } catch (Exception unused) {
                }
                sVar.f10679h.add(bluetoothGatt);
                sVar.f10675c.a(1000L, new zl(29, sVar, bluetoothGatt));
            }
        }
        r8.a aVar = this.f10640d;
        this.f10640d = null;
        if (aVar != null) {
            aVar.a();
        }
    }

    public final void d(BluetoothGatt bluetoothGatt) {
        this.f10645j = true;
        try {
            if (bluetoothGatt.discoverServices()) {
            } else {
                throw new IllegalStateException("Check failed.");
            }
        } catch (Exception unused) {
            close();
        }
    }

    public final void e() {
        boolean writeCharacteristic;
        int writeCharacteristic2;
        boolean z3;
        n0 n0Var = this.f10653r.f10675c;
        BluetoothGatt bluetoothGatt = this.f10641f;
        BluetoothGattCharacteristic bluetoothGattCharacteristic = this.f10642g;
        if (!this.f10649n && !this.f10646k && this.e && bluetoothGatt != null && bluetoothGattCharacteristic != null) {
            if (this.f10651p) {
                this.f10651p = false;
                try {
                } catch (Exception unused) {
                    z3 = false;
                }
                if (bluetoothGatt.discoverServices()) {
                    z3 = true;
                    this.f10649n = z3;
                    if (z3) {
                        return;
                    }
                } else {
                    throw new IllegalStateException("Check failed.");
                }
            }
            p0 p0Var = this.f10648m;
            if (p0Var.f246b < p0Var.f247c) {
                int l10 = f2.e.l(this.f10643h - 3, 20, 512);
                byte[] bArr = p0Var.f245a;
                int i10 = p0Var.f246b;
                byte[] Z = d8.l.Z(bArr, i10, Math.min(p0Var.f247c, l10 + i10));
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        writeCharacteristic2 = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic, Z, 2);
                        if (writeCharacteristic2 == 0) {
                            writeCharacteristic = true;
                        } else {
                            writeCharacteristic = false;
                        }
                    } else {
                        bluetoothGattCharacteristic.setWriteType(2);
                        bluetoothGattCharacteristic.setValue(Z);
                        writeCharacteristic = bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
                    }
                    if (writeCharacteristic) {
                        this.f10649n = true;
                        this.f10650o = 0;
                        p0Var.d(Z.length);
                        return;
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (Exception unused2) {
                    int i11 = this.f10650o + 1;
                    this.f10650o = i11;
                    if (i11 < 40) {
                        n0Var.a(50L, new c(this, 2));
                    } else {
                        n0Var.b(new c(this, 3));
                    }
                }
            }
        }
    }

    public final void f(BluetoothGatt bluetoothGatt, r8.a aVar) {
        this.f10653r.f10675c.b(new e1(bluetoothGatt, this, aVar, 22));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        s8.j.f("g", bluetoothGatt);
        s8.j.f("c", bluetoothGattCharacteristic);
        s8.j.f("value", bArr);
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        s8.j.e("copyOf(...)", copyOf);
        f(bluetoothGatt, new d(0, copyOf, this));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i10) {
        s8.j.f("g", bluetoothGatt);
        s8.j.f("c", bluetoothGattCharacteristic);
        f(bluetoothGatt, new o6(i10, this, 5));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i10, int i11) {
        s8.j.f("g", bluetoothGatt);
        f(bluetoothGatt, new d2.a0(i10, i11, this, this.f10653r, bluetoothGatt));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i10) {
        s8.j.f("g", bluetoothGatt);
        s8.j.f("d", bluetoothGattDescriptor);
        f(bluetoothGatt, new no(i10, bluetoothGatt, this, this.f10653r));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(final BluetoothGatt bluetoothGatt, final int i10, final int i11) {
        s8.j.f("g", bluetoothGatt);
        f(bluetoothGatt, new r8.a() { // from class: z7.f
            @Override // r8.a
            public final Object a() {
                int i12 = i11;
                g gVar = this;
                if (i12 == 0) {
                    gVar.f10643h = i10;
                }
                if (!gVar.f10645j) {
                    gVar.d(bluetoothGatt);
                }
                return c8.a0.f1343a;
            }
        });
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServiceChanged(BluetoothGatt bluetoothGatt) {
        s8.j.f("g", bluetoothGatt);
        f(bluetoothGatt, new c(this, 4));
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i10) {
        s8.j.f("g", bluetoothGatt);
        f(bluetoothGatt, new c7(i10, bluetoothGatt, this, this.f10653r));
    }

    @Override // a8.a
    public final void start() {
        ArrayList arrayList = this.f10652q;
        this.f10652q = null;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                byte[] bArr = (byte[]) obj;
                r8.c cVar = this.f10639c;
                if (cVar != null) {
                    cVar.g(bArr);
                }
            }
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        s8.j.f("g", bluetoothGatt);
        s8.j.f("c", bluetoothGattCharacteristic);
        byte[] value = bluetoothGattCharacteristic.getValue();
        if (value == null) {
            value = new byte[0];
        }
        onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic, value);
    }
}
