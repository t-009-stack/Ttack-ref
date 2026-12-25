package s;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.Surface;
import f0.g2;
import f0.q1;
import f0.q2;
import f0.t1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z4.i f8235a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f8236b;

    public t(b0 b0Var, z4.i iVar) {
        this.f8236b = b0Var;
        this.f8235a = iVar;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f8236b.w("openCameraConfigAndClose camera closed", null);
        this.f8235a.a(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f8236b.w("openCameraConfigAndClose camera disconnected", null);
        this.f8235a.a(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i10) {
        this.f8236b.w("openCameraConfigAndClose camera error " + i10, null);
        this.f8235a.a(null);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        b0 b0Var = this.f8236b;
        h0.k kVar = b0Var.R;
        b0Var.w("openCameraConfigAndClose camera opened", null);
        t0 t0Var = new t0(b0Var.f8079x0, new com.oxprobabillity.hardtack.i1(Collections.EMPTY_LIST), false);
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        Surface surface = new Surface(surfaceTexture);
        f0.h1 h1Var = new f0.h1(surface);
        i0.i.d(h1Var.e).a(new a3.d(23, surface, surfaceTexture), f2.g.w());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        f0.o1 m10 = f0.o1.m();
        ArrayList arrayList = new ArrayList();
        q1 a10 = q1.a();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        cc.a a11 = f0.i.a(h1Var);
        a11.e = z.w.f10565d;
        linkedHashSet.add(a11.j());
        b0Var.w("Start configAndClose.", null);
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        t1 g5 = t1.g(m10);
        ArrayList arrayList10 = new ArrayList(arrayList);
        q2 q2Var = q2.f3266b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a10.f3267a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
            arrayList5 = arrayList5;
        }
        g2 g2Var = new g2(arrayList5, arrayList6, arrayList7, arrayList8, new f0.r0(arrayList9, g5, 1, arrayList10, false, new q2(arrayMap), null), null, null, 0, null);
        b1 b1Var = b0Var.f8074r0;
        com.oxprobabillity.hardtack.i1 i1Var = (com.oxprobabillity.hardtack.i1) b1Var.f8086f;
        com.oxprobabillity.hardtack.i1 i1Var2 = (com.oxprobabillity.hardtack.i1) b1Var.f8087g;
        b1 b1Var2 = (b1) b1Var.e;
        h0.k kVar2 = (h0.k) b1Var.f8083b;
        i0.b g10 = i0.i.g(i0.d.b(f2.a.o(new i0.e(t0Var.l(g2Var, cameraDevice, new k1((Handler) b1Var.f8085d, i1Var, i1Var2, (h0.e) b1Var.f8084c, kVar2, b1Var2)), 1))), new e0.h(4, t0Var, h1Var), kVar);
        Objects.requireNonNull(cameraDevice);
        g10.a(new a3.a(26, cameraDevice), kVar);
    }
}
