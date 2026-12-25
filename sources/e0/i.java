package e0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import b1.z;
import com.oxprobabillity.hardtack.i1;
import com.oxprobabillity.hardtack.l0;
import i0.k;
import i0.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import s.d0;
import s.o1;
import s.r0;
import s9.q;
import z4.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class i implements o1 {
    public boolean P;
    public final Object Q;

    public i(d5.d dVar) {
        this.Q = dVar;
        this.P = true;
    }

    public static boolean a(t.b bVar) {
        int[] iArr;
        if (Build.VERSION.SDK_INT > 34 && (iArr = (int[]) bVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) != null) {
            for (int i10 : iArr) {
                if (i10 == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    public CameraCaptureSession.CaptureCallback b(CameraCaptureSession.CaptureCallback captureCallback) {
        if (this.P) {
            s.j jVar = new s.j(2);
            l lVar = (l) jVar.f8153b;
            ((List) this.Q).add(lVar);
            Log.d("RequestMonitor", "RequestListener " + jVar + " monitoring " + this);
            lVar.Q.a(new l0(this, jVar, lVar, 12), f2.g.w());
            return new d0(Arrays.asList(jVar, captureCallback));
        }
        return captureCallback;
    }

    public q6.a c() {
        List list = (List) this.Q;
        if (list.isEmpty()) {
            return k.R;
        }
        m mVar = new m(new ArrayList(new ArrayList(list)), false, f2.g.w());
        z zVar = new z(22);
        return i0.i.d(i0.i.g(mVar, new h3.c(2, zVar), f2.g.w()));
    }

    public void d() {
        this.P = false;
    }

    public void e(byte b10) {
        ((d5.d) this.Q).d(String.valueOf(b10));
    }

    public void f(char c10) {
        d5.d dVar = (d5.d) this.Q;
        dVar.b(dVar.f2870b, 1);
        char[] cArr = (char[]) dVar.f2871c;
        int i10 = dVar.f2870b;
        dVar.f2870b = i10 + 1;
        cArr[i10] = c10;
    }

    @Override // s.o1
    public float getMaxZoom() {
        return ((Float) ((Range) this.Q).getUpper()).floatValue();
    }

    @Override // s.o1
    public float getMinZoom() {
        return ((Float) ((Range) this.Q).getLower()).floatValue();
    }

    public void h(int i10) {
        ((d5.d) this.Q).d(String.valueOf(i10));
    }

    public void i(long j7) {
        ((d5.d) this.Q).d(String.valueOf(j7));
    }

    public void j(String str) {
        s8.j.f("v", str);
        ((d5.d) this.Q).d(str);
    }

    public void k(short s10) {
        ((d5.d) this.Q).d(String.valueOf(s10));
    }

    public void l(String str) {
        int i10;
        s8.j.f("value", str);
        d5.d dVar = (d5.d) this.Q;
        dVar.b(dVar.f2870b, str.length() + 2);
        char[] cArr = (char[]) dVar.f2871c;
        int i11 = dVar.f2870b;
        int i12 = i11 + 1;
        cArr[i11] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i12);
        int i13 = length + i12;
        int i14 = i12;
        while (i14 < i13) {
            char c10 = cArr[i14];
            byte[] bArr = q.f8537b;
            if (c10 < bArr.length && bArr[c10] != 0) {
                int length2 = str.length();
                for (int i15 = i14 - i12; i15 < length2; i15++) {
                    dVar.b(i14, 2);
                    char charAt = str.charAt(i15);
                    byte[] bArr2 = q.f8537b;
                    if (charAt < bArr2.length) {
                        byte b10 = bArr2[charAt];
                        if (b10 == 0) {
                            i10 = i14 + 1;
                            ((char[]) dVar.f2871c)[i14] = charAt;
                        } else {
                            if (b10 == 1) {
                                String str2 = q.f8536a[charAt];
                                s8.j.c(str2);
                                dVar.b(i14, str2.length());
                                str2.getChars(0, str2.length(), (char[]) dVar.f2871c, i14);
                                int length3 = str2.length() + i14;
                                dVar.f2870b = length3;
                                i14 = length3;
                            } else {
                                char[] cArr2 = (char[]) dVar.f2871c;
                                cArr2[i14] = '\\';
                                cArr2[i14 + 1] = (char) b10;
                                i14 += 2;
                                dVar.f2870b = i14;
                            }
                        }
                    } else {
                        i10 = i14 + 1;
                        ((char[]) dVar.f2871c)[i14] = charAt;
                    }
                    i14 = i10;
                }
                dVar.b(i14, 1);
                ((char[]) dVar.f2871c)[i14] = '\"';
                dVar.f2870b = i14 + 1;
                return;
            }
            i14++;
        }
        cArr[i13] = '\"';
        dVar.f2870b = i13 + 1;
    }

    @Override // s.o1
    public void m(r.a aVar) {
        CaptureRequest.Key key;
        CaptureRequest.Key key2;
        key = CaptureRequest.CONTROL_ZOOM_RATIO;
        aVar.e(key, Float.valueOf(1.0f));
        if (this.P && Build.VERSION.SDK_INT >= 34) {
            key2 = CaptureRequest.CONTROL_SETTINGS_OVERRIDE;
            aVar.e(key2, 1);
        }
    }

    public void o() {
        LinkedList linkedList = new LinkedList((List) this.Q);
        while (!linkedList.isEmpty()) {
            q6.a aVar = (q6.a) linkedList.poll();
            Objects.requireNonNull(aVar);
            aVar.cancel(true);
        }
    }

    public i() {
        this((p7.i) null, false);
    }

    public i(p7.i iVar, boolean z3) {
        this.P = z3;
        this.Q = iVar;
    }

    public i(t.b bVar) {
        CameraCharacteristics.Key key;
        CameraCharacteristics.Key key2;
        boolean z3 = false;
        this.P = false;
        key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
        this.Q = (Range) bVar.a(key);
        if (Build.VERSION.SDK_INT >= 34) {
            r0 r0Var = bVar.f8543b;
            key2 = CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES;
            int[] iArr = (int[]) ((CameraCharacteristics) r0Var.Q).get(key2);
            if (iArr != null) {
                int length = iArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (iArr[i10] == 1) {
                        z3 = true;
                        break;
                    }
                    i10++;
                }
            }
        }
        this.P = z3;
    }

    public i(Executor executor, CameraCharacteristics cameraCharacteristics) {
        i1 i1Var = k0.a.f5534a;
        if (k0.a.f5534a.j(LowMemoryQuirk.class) != null) {
            new h0.k(executor);
        }
        this.Q = i1Var;
        this.P = i1Var.g(IncorrectJpegMetadataQuirk.class);
    }

    public i(boolean z3) {
        this.Q = Collections.synchronizedList(new ArrayList());
        this.P = z3;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, g.a] */
    public i(s.l lVar) {
        this.P = false;
        ?? obj = new Object();
        obj.f3743a = new Object();
        this.Q = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [s.k, java.lang.Object] */
    public i(s.l lVar, t.b bVar) {
        new AtomicInteger(-1);
        this.Q = new Object();
        boolean a10 = a(bVar);
        new androidx.lifecycle.z(-1);
        ?? obj = new Object();
        if (a10) {
            lVar.h(obj);
        }
    }

    @Override // s.o1
    public void B() {
    }

    public void n() {
    }

    public void p() {
    }

    @Override // s.o1
    public void g(TotalCaptureResult totalCaptureResult) {
    }
}
