package z7;

import a8.j0;
import a8.n0;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattServer;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeAdvertiser;
import android.content.Context;
import com.oxprobabillity.hardtack.u1;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: w, reason: collision with root package name */
    public static final UUID f10670w;

    /* renamed from: x, reason: collision with root package name */
    public static final UUID f10671x;

    /* renamed from: y, reason: collision with root package name */
    public static final UUID f10672y;

    /* renamed from: a, reason: collision with root package name */
    public final j0 f10673a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f10674b;

    /* renamed from: c, reason: collision with root package name */
    public final n0 f10675c;

    /* renamed from: d, reason: collision with root package name */
    public final BluetoothManager f10676d;
    public final HashMap e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f10677f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f10678g;

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f10679h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10680i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10681j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10682k;

    /* renamed from: l, reason: collision with root package name */
    public int f10683l;

    /* renamed from: m, reason: collision with root package name */
    public o f10684m;

    /* renamed from: n, reason: collision with root package name */
    public volatile u1 f10685n;

    /* renamed from: o, reason: collision with root package name */
    public final q f10686o;

    /* renamed from: p, reason: collision with root package name */
    public r f10687p;

    /* renamed from: q, reason: collision with root package name */
    public int f10688q;

    /* renamed from: r, reason: collision with root package name */
    public final d8.k f10689r;

    /* renamed from: s, reason: collision with root package name */
    public BluetoothGattServer f10690s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10691t;

    /* renamed from: u, reason: collision with root package name */
    public p f10692u;

    /* renamed from: v, reason: collision with root package name */
    public final HashMap f10693v;

    static {
        UUID fromString = UUID.fromString("6E1D7C52-8A34-4C0B-9B1F-48544B4D0001");
        s8.j.e("fromString(...)", fromString);
        f10670w = fromString;
        UUID fromString2 = UUID.fromString("6E1D7C52-8A34-4C0B-9B1F-48544B4D0002");
        s8.j.e("fromString(...)", fromString2);
        f10671x = fromString2;
        UUID fromString3 = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
        s8.j.e("fromString(...)", fromString3);
        f10672y = fromString3;
    }

    public s(Application application, j0 j0Var) {
        this.f10673a = j0Var;
        Context applicationContext = application.getApplicationContext();
        this.f10674b = applicationContext;
        this.f10675c = j0Var.f217f;
        this.f10676d = (BluetoothManager) applicationContext.getSystemService(BluetoothManager.class);
        this.e = new HashMap();
        this.f10677f = new HashMap();
        this.f10678g = new HashMap();
        this.f10679h = new HashSet();
        this.f10684m = o.P;
        this.f10686o = new q(this);
        this.f10689r = new d8.k();
        this.f10693v = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r7 = this;
            r0 = 0
            android.bluetooth.BluetoothManager r1 = r7.f10676d     // Catch: java.lang.SecurityException -> L12
            if (r1 == 0) goto La
            android.bluetooth.BluetoothAdapter r1 = r1.getAdapter()     // Catch: java.lang.SecurityException -> L12
            goto Lb
        La:
            r1 = r0
        Lb:
            if (r1 == 0) goto L12
            android.bluetooth.le.BluetoothLeAdvertiser r1 = r1.getBluetoothLeAdvertiser()     // Catch: java.lang.SecurityException -> L12
            goto L13
        L12:
            r1 = r0
        L13:
            if (r1 != 0) goto L16
            goto L89
        L16:
            z7.p r2 = r7.f10692u
            if (r2 == 0) goto L1d
            r1.stopAdvertising(r2)     // Catch: java.lang.Exception -> L1d
        L1d:
            r7.f10692u = r0
            boolean r0 = r7.f10691t
            if (r0 != 0) goto L24
            goto L89
        L24:
            android.bluetooth.le.AdvertiseSettings$Builder r0 = new android.bluetooth.le.AdvertiseSettings$Builder
            r0.<init>()
            r2 = 1
            android.bluetooth.le.AdvertiseSettings$Builder r0 = r0.setConnectable(r2)
            r3 = 0
            android.bluetooth.le.AdvertiseSettings$Builder r0 = r0.setTimeout(r3)
            r3 = 3
            android.bluetooth.le.AdvertiseSettings$Builder r0 = r0.setTxPowerLevel(r3)
            boolean r3 = r7.f10682k
            if (r3 == 0) goto L3d
            goto L3e
        L3d:
            r2 = 2
        L3e:
            android.bluetooth.le.AdvertiseSettings$Builder r0 = r0.setAdvertiseMode(r2)
            android.bluetooth.le.AdvertiseSettings r0 = r0.build()
            android.bluetooth.le.AdvertiseData$Builder r2 = new android.bluetooth.le.AdvertiseData$Builder
            r2.<init>()
            android.os.ParcelUuid r3 = new android.os.ParcelUuid
            java.util.UUID r4 = z7.s.f10670w
            r3.<init>(r4)
            android.bluetooth.le.AdvertiseData$Builder r2 = r2.addServiceUuid(r3)
            android.bluetooth.le.AdvertiseData r2 = r2.build()
            android.bluetooth.le.AdvertiseData$Builder r3 = new android.bluetooth.le.AdvertiseData$Builder
            r3.<init>()
            boolean r5 = r7.f10682k
            if (r5 != 0) goto L7b
            android.os.ParcelUuid r5 = new android.os.ParcelUuid
            r5.<init>(r4)
            a8.j0 r4 = r7.f10673a
            a8.b r4 = r4.f218g
            byte[] r4 = r4.P
            r6 = 4
            byte[] r4 = java.util.Arrays.copyOf(r4, r6)
            java.lang.String r6 = "copyOf(...)"
            s8.j.e(r6, r4)
            r3.addServiceData(r5, r4)
        L7b:
            android.bluetooth.le.AdvertiseData r3 = r3.build()
            z7.p r4 = new z7.p
            r4.<init>(r7)
            r1.startAdvertising(r0, r2, r3, r4)     // Catch: java.lang.Exception -> L89
            r7.f10692u = r4
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.s.a():void");
    }

    public final boolean b(String... strArr) {
        for (String str : strArr) {
            if (this.f10674b.checkSelfPermission(str) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r7 = this;
            r0 = 0
            android.bluetooth.BluetoothManager r1 = r7.f10676d     // Catch: java.lang.Exception -> L11
            if (r1 == 0) goto L11
            android.content.Context r2 = r7.f10674b     // Catch: java.lang.Exception -> L11
            z7.m r3 = new z7.m     // Catch: java.lang.Exception -> L11
            r3.<init>(r7)     // Catch: java.lang.Exception -> L11
            android.bluetooth.BluetoothGattServer r1 = r1.openGattServer(r2, r3)     // Catch: java.lang.Exception -> L11
            goto L12
        L11:
            r1 = r0
        L12:
            if (r1 != 0) goto L15
            goto L4f
        L15:
            r7.f10690s = r1
            r2 = 0
            r7.f10691t = r2
            android.bluetooth.BluetoothGattCharacteristic r3 = new android.bluetooth.BluetoothGattCharacteristic
            r4 = 24
            r5 = 16
            java.util.UUID r6 = z7.s.f10671x
            r3.<init>(r6, r4, r5)
            android.bluetooth.BluetoothGattDescriptor r4 = new android.bluetooth.BluetoothGattDescriptor
            java.util.UUID r5 = z7.s.f10672y
            r6 = 17
            r4.<init>(r5, r6)
            r3.addDescriptor(r4)
            android.bluetooth.BluetoothGattService r4 = new android.bluetooth.BluetoothGattService
            java.util.UUID r5 = z7.s.f10670w
            r4.<init>(r5, r2)
            r4.addCharacteristic(r3)
            boolean r2 = r1.addService(r4)     // Catch: java.lang.Exception -> L4a
            if (r2 == 0) goto L42
            goto L4f
        L42:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L4a
            java.lang.String r3 = "Check failed."
            r2.<init>(r3)     // Catch: java.lang.Exception -> L4a
            throw r2     // Catch: java.lang.Exception -> L4a
        L4a:
            r1.close()     // Catch: java.lang.Exception -> L4d
        L4d:
            r7.f10690s = r0
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.s.c():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.s.d():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(boolean r12) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z7.s.e(boolean):void");
    }

    public final void f() {
        BluetoothAdapter bluetoothAdapter;
        BluetoothLeAdvertiser bluetoothLeAdvertiser;
        this.f10681j = false;
        e(false);
        Collection values = this.e.values();
        s8.j.e("<get-values>(...)", values);
        Iterator it = d8.o.H0(values).iterator();
        while (it.hasNext()) {
            ((g) it.next()).close();
        }
        HashMap hashMap = this.f10677f;
        Collection values2 = hashMap.values();
        s8.j.e("<get-values>(...)", values2);
        for (i iVar : d8.o.H0(values2)) {
            iVar.d();
            iVar.e();
        }
        hashMap.clear();
        this.f10693v.clear();
        HashSet hashSet = this.f10679h;
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            try {
                ((BluetoothGatt) it2.next()).close();
            } catch (Exception unused) {
            }
        }
        hashSet.clear();
        p pVar = this.f10692u;
        if (pVar != null) {
            try {
                BluetoothManager bluetoothManager = this.f10676d;
                if (bluetoothManager != null) {
                    bluetoothAdapter = bluetoothManager.getAdapter();
                } else {
                    bluetoothAdapter = null;
                }
                if (bluetoothAdapter != null && (bluetoothLeAdvertiser = bluetoothAdapter.getBluetoothLeAdvertiser()) != null) {
                    bluetoothLeAdvertiser.stopAdvertising(pVar);
                }
            } catch (Exception unused2) {
            }
        }
        this.f10692u = null;
        BluetoothGattServer bluetoothGattServer = this.f10690s;
        if (bluetoothGattServer != null) {
            try {
                bluetoothGattServer.clearServices();
            } catch (Exception unused3) {
            }
            try {
                bluetoothGattServer.close();
            } catch (Exception unused4) {
            }
        }
        this.f10690s = null;
        this.f10691t = false;
    }

    public final void g(final int i10, final int i11) {
        boolean z3;
        if (this.f10680i && this.f10683l == i10) {
            d();
            if (this.f10681j) {
                if (this.f10690s == null) {
                    c();
                } else if (this.f10691t && this.f10692u == null) {
                    a();
                }
                if (!this.f10682k && this.f10673a.e(a8.p.Q) != 0 && i11 % 3 != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                e(z3);
            }
            HashMap hashMap = this.f10678g;
            if (hashMap.size() > 300) {
                Set keySet = hashMap.keySet();
                Set keySet2 = this.e.keySet();
                s8.j.e("<get-keys>(...)", keySet2);
                keySet.retainAll(keySet2);
            }
            this.f10675c.a(10000L, new r8.a() { // from class: z7.b
                @Override // r8.a
                public final Object a() {
                    s.this.g(i10, i11 + 1);
                    return c8.a0.f1343a;
                }
            });
        }
    }
}
