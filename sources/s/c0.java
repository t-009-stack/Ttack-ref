package s;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 implements f0.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f8092a;

    /* renamed from: b, reason: collision with root package name */
    public final t.b f8093b;

    /* renamed from: c, reason: collision with root package name */
    public final r0 f8094c;
    public l e;

    /* renamed from: f, reason: collision with root package name */
    public final g0.e f8096f;

    /* renamed from: h, reason: collision with root package name */
    public final com.oxprobabillity.hardtack.i1 f8098h;

    /* renamed from: d, reason: collision with root package name */
    public final Object f8095d = new Object();

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f8097g = null;

    public c0(String str, t.d dVar) {
        str.getClass();
        this.f8092a = str;
        t.b a10 = dVar.a(str);
        this.f8093b = a10;
        r0 r0Var = new r0(25);
        r0Var.Q = this;
        this.f8094c = r0Var;
        this.f8098h = f2.c.w(a10);
        new HashMap();
        try {
            Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            f2.c.T("Camera2EncoderProfilesProvider", "Camera id is not an integer: " + str + ", unable to create Camera2EncoderProfilesProvider");
        }
        this.f8096f = new g0.e(new z.d(5, null));
    }

    public final void a(l lVar) {
        String str;
        synchronized (this.f8095d) {
            try {
                this.e = lVar;
                ArrayList arrayList = this.f8097g;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        Pair pair = (Pair) obj;
                        l lVar2 = this.e;
                        lVar2.f8180c.execute(new com.oxprobabillity.hardtack.l0(lVar2, (Executor) pair.second, (f0.n) pair.first, 9));
                    }
                    this.f8097g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Integer num = (Integer) this.f8093b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue != 4) {
                            str = y.c(intValue, "Unknown value: ");
                        } else {
                            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
                        }
                    } else {
                        str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
                    }
                } else {
                    str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
                }
            } else {
                str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
            }
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        }
        f2.c.I("Camera2CameraInfo", "Device Level: " + str);
    }

    @Override // f0.a0
    public final androidx.lifecycle.z c() {
        return this.f8096f;
    }

    @Override // f0.a0
    public final Set d() {
        return ((u.c) r0.G(this.f8093b).Q).d();
    }

    @Override // f0.a0
    public final int e() {
        return k(0);
    }

    @Override // f0.a0
    public final int f() {
        boolean z3;
        Integer num = (Integer) this.f8093b.a(CameraCharacteristics.LENS_FACING);
        if (num != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.d("Unable to get the lens facing of the camera.", z3);
        int intValue = num.intValue();
        if (intValue == 0) {
            return 0;
        }
        if (intValue == 1) {
            return 1;
        }
        if (intValue == 2) {
            return 2;
        }
        f2.c.T("LensFacingUtil", "The given lens facing integer: " + intValue + " can not be recognized.");
        return -1;
    }

    @Override // f0.a0
    public final String g() {
        return this.f8092a;
    }

    @Override // f0.a0
    public final String h() {
        Integer num = (Integer) this.f8093b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        if (num.intValue() == 2) {
            return "androidx.camera.camera2.legacy";
        }
        return "androidx.camera.camera2";
    }

    @Override // f0.a0
    public final void j(f0.n nVar) {
        synchronized (this.f8095d) {
            try {
                l lVar = this.e;
                if (lVar == null) {
                    ArrayList arrayList = this.f8097g;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((Pair) it.next()).first == nVar) {
                            it.remove();
                        }
                    }
                    return;
                }
                lVar.f8180c.execute(new a3.d(20, lVar, nVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.a0
    public final int k(int i10) {
        Integer num = (Integer) this.f8093b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        int intValue = num.intValue();
        int J = f2.f.J(i10);
        boolean z3 = true;
        if (1 != f()) {
            z3 = false;
        }
        return f2.f.t(J, intValue, z3);
    }

    @Override // f0.a0
    public final Object l() {
        return (CameraCharacteristics) this.f8093b.f8543b.Q;
    }

    @Override // f0.a0
    public final com.oxprobabillity.hardtack.i1 n() {
        return this.f8098h;
    }

    @Override // f0.a0
    public final List o(int i10) {
        Size[] s10 = this.f8093b.c().s(i10);
        if (s10 != null) {
            return Arrays.asList(s10);
        }
        return Collections.EMPTY_LIST;
    }

    @Override // f0.a0
    public final Rect p() {
        Rect rect = (Rect) this.f8093b.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        rect.getClass();
        return rect;
    }

    @Override // f0.a0
    public final Set q() {
        HashSet hashSet = new HashSet();
        int[] iArr = (int[]) this.f8093b.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i10 : iArr) {
                hashSet.add(Integer.valueOf(i10));
            }
        }
        return hashSet;
    }

    @Override // f0.a0
    public final Set r() {
        int[] iArr;
        r0 r0Var = (r0) this.f8093b.c().R;
        r0Var.getClass();
        int[] iArr2 = null;
        try {
            iArr = ((StreamConfigurationMap) r0Var.Q).getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e) {
            f2.c.U("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e);
            iArr = null;
        }
        if (iArr != null) {
            iArr2 = (int[]) iArr.clone();
        }
        if (iArr2 == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i10 : iArr2) {
            hashSet.add(Integer.valueOf(i10));
        }
        return hashSet;
    }

    @Override // f0.a0
    public final void s(Executor executor, i iVar) {
        synchronized (this.f8095d) {
            try {
                l lVar = this.e;
                if (lVar == null) {
                    if (this.f8097g == null) {
                        this.f8097g = new ArrayList();
                    }
                    this.f8097g.add(new Pair(iVar, executor));
                    return;
                }
                lVar.f8180c.execute(new com.oxprobabillity.hardtack.l0(lVar, executor, iVar, 9));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
