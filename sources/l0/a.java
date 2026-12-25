package l0;

import a8.u0;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureResult;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.Surface;
import android.view.WindowInsetsAnimation;
import android.widget.ImageView;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedOutputSizeQuirk;
import androidx.camera.core.internal.compat.quirk.ImageCaptureFailedForSpecificCombinationQuirk;
import androidx.camera.core.internal.compat.quirk.PreviewGreenTintQuirk;
import b1.n;
import b1.z1;
import b8.h0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.xa;
import d8.o;
import d9.x;
import d9.z;
import f0.b0;
import f0.l0;
import f0.q2;
import f0.s;
import f0.t;
import h2.k1;
import i0.c;
import i4.f0;
import i4.o0;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import k2.j1;
import k2.j2;
import l2.k0;
import m.g1;
import m.y;
import n0.k;
import n1.q0;
import n4.g;
import n4.v;
import org.maplibre.android.location.r;
import org.maplibre.android.log.Logger;
import s8.j;
import sb.e;
import u5.m;
import u5.u;
import v2.l;
import v3.n0;
import v3.o1;
import v3.p1;
import w2.f;
import w2.q;
import y0.c0;
import y0.e0;
import z.d;
import z.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class a implements k0, c, p1, t, m, l {
    public final /* synthetic */ int P;
    public Object Q;
    public Object R;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    public static e[] G(a... aVarArr) {
        e[] eVarArr = new e[aVarArr.length * 2];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            a aVar = aVarArr[i10];
            Object obj = aVar.Q;
            Object obj2 = aVar.R;
            if (!(obj instanceof e)) {
                obj = e.c(obj);
            }
            if (!(obj2 instanceof e)) {
                obj2 = e.c(obj2);
            }
            int i11 = i10 * 2;
            eVarArr[i11] = (e) obj;
            eVarArr[i11 + 1] = (e) obj2;
        }
        return eVarArr;
    }

    public boolean A() {
        if (((int[]) this.R)[0] != 0) {
            return false;
        }
        return true;
    }

    public void B(int i10) {
        int resourceId;
        ImageView imageView = (ImageView) this.Q;
        u0 D = u0.D(imageView.getContext(), null, i.a.e, i10);
        TypedArray typedArray = (TypedArray) D.Q;
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = j.a.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                int i11 = y.f6456a;
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(D.o(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(y.b(typedArray.getInt(3, -1), null));
            }
            D.I();
        } catch (Throwable th) {
            D.I();
            throw th;
        }
    }

    public a C(int i10) {
        int[] iArr = (int[]) this.R;
        s7.a aVar = (s7.a) this.Q;
        if (i10 == 0) {
            return aVar.f8504c;
        }
        if (i10 == 1) {
            return this;
        }
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr2[i11] = aVar.c(iArr[i11], i10);
        }
        return new a(aVar, iArr2);
    }

    public a D(a aVar) {
        s7.a aVar2 = (s7.a) this.Q;
        if (aVar2.equals((s7.a) aVar.Q)) {
            if (!A() && !aVar.A()) {
                int[] iArr = (int[]) this.R;
                int length = iArr.length;
                int[] iArr2 = (int[]) aVar.R;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = iArr[i10];
                    for (int i12 = 0; i12 < length2; i12++) {
                        int i13 = i10 + i12;
                        iArr3[i13] = aVar2.a(iArr3[i13], aVar2.c(i11, iArr2[i12]));
                    }
                }
                return new a(aVar2, iArr3);
            }
            return aVar2.f8504c;
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public void E() {
        org.maplibre.android.location.l lVar = (org.maplibre.android.location.l) this.R;
        lVar.f7187j = false;
        r rVar = (r) this.Q;
        if (rVar != null) {
            rVar.a(lVar.f7179a);
        }
    }

    public a F(a aVar) {
        if (((s7.a) this.Q).equals((s7.a) aVar.Q)) {
            if (aVar.A()) {
                return this;
            }
            s7.a aVar2 = (s7.a) aVar.Q;
            int[] iArr = (int[]) aVar.R;
            int length = iArr.length;
            int[] iArr2 = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = iArr[i10];
                aVar2.getClass();
                iArr2[i10] = (929 - i11) % 929;
            }
            return o(new a(aVar2, iArr2));
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void H(float f10, u4.c cVar, x xVar) {
        r8.c cVar2;
        if (f10 <= cVar.z(q0.f6779a)) {
            return;
        }
        f e = q.e();
        h8.c cVar3 = null;
        Object[] objArr = 0;
        if (e != null) {
            cVar2 = e.e();
        } else {
            cVar2 = null;
        }
        f h6 = q.h(e);
        try {
            float floatValue = ((Number) ((n) this.R).Q.getValue()).floatValue();
            d9.p1 p1Var = (d9.p1) this.Q;
            if (p1Var != null) {
                p1Var.e(null);
            }
            n nVar = (n) this.R;
            if (nVar.U) {
                this.R = b1.e.k(nVar, floatValue - f10, 0.0f, 30);
            } else {
                this.R = new n(b1.e.f585j, Float.valueOf(-f10), objArr == true ? 1 : 0, 60);
            }
            this.Q = z.r(xVar, null, null, new xa(this, cVar3, 22), 3);
            q.k(e, h6, cVar2);
        } catch (Throwable th) {
            q.k(e, h6, cVar2);
            throw th;
        }
    }

    public void I(b0 b0Var, z.e eVar) {
        d dVar;
        d dVar2;
        if (eVar != null && eVar.f10443a == 8) {
            dVar = new d(5, eVar);
        } else {
            switch (b0Var.ordinal()) {
                case 0:
                case Logger.VERBOSE /* 2 */:
                    dVar = new d(5, eVar);
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                case Logger.INFO /* 4 */:
                    dVar = new d(4, eVar);
                    break;
                case Logger.DEBUG /* 3 */:
                    l0 l0Var = (l0) this.Q;
                    synchronized (l0Var.f3232b) {
                        Iterator it = l0Var.e.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((f0.k0) ((Map.Entry) it.next()).getValue()).f3219a == b0.U) {
                                    dVar2 = new d(2, null);
                                }
                            } else {
                                dVar2 = new d(1, null);
                            }
                        }
                    }
                    dVar = dVar2;
                    break;
                case 5:
                    dVar = new d(2, eVar);
                    break;
                case 6:
                case 7:
                    dVar = new d(3, eVar);
                    break;
                default:
                    throw new IllegalStateException("Unknown internal camera state: " + b0Var);
            }
        }
        f2.c.q("CameraStateMachine", "New public camera state " + dVar + " from " + b0Var + " and " + eVar);
        if (!Objects.equals((d) ((androidx.lifecycle.b0) this.R).c(), dVar)) {
            f2.c.q("CameraStateMachine", "Publishing new public camera state " + dVar);
            ((androidx.lifecycle.b0) this.R).i(dVar);
        }
    }

    @Override // f0.t
    public q2 a() {
        return (q2) this.Q;
    }

    @Override // f0.t
    public int b() {
        Integer num = (Integer) ((CaptureResult) this.R).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return 1;
        }
        int intValue = num.intValue();
        if (intValue == 0 || intValue == 1) {
            return 2;
        }
        if (intValue == 2) {
            return 3;
        }
        if (intValue == 3 || intValue == 4) {
            return 4;
        }
        f2.c.u("C2CameraCaptureResult", "Undefined flash state: " + num);
        return 1;
    }

    @Override // f0.t
    public long c() {
        Long l10 = (Long) ((CaptureResult) this.R).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l10 == null) {
            return -1L;
        }
        return l10.longValue();
    }

    @Override // u5.m
    public Object d() {
        return (u) this.Q;
    }

    @Override // v2.l
    public Object e(v2.b bVar, Object obj) {
        return ((r8.e) this.Q).e(bVar, obj);
    }

    @Override // l2.k0
    public List f(Integer num) {
        List f10 = ((k0) this.Q).f(null);
        j2 j2Var = (j2) this.R;
        int i10 = j2Var.f5588v;
        if (i10 < 0) {
            return f10;
        }
        return o.v0(f2.a.d(j2Var, num, i10, Integer.valueOf(j2Var.E(i10, j2Var.f5569b))), f10);
    }

    @Override // f0.t
    public f0.q g() {
        Integer num = (Integer) ((CaptureResult) this.R).get(CaptureResult.CONTROL_AE_STATE);
        f0.q qVar = f0.q.P;
        if (num == null) {
            return qVar;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        if (intValue != 4) {
                            if (intValue != 5) {
                                f2.c.u("C2CameraCaptureResult", "Undefined ae state: " + num);
                                return qVar;
                            }
                        } else {
                            return f0.q.S;
                        }
                    } else {
                        return f0.q.U;
                    }
                } else {
                    return f0.q.T;
                }
            }
            return f0.q.R;
        }
        return f0.q.Q;
    }

    @Override // v2.l
    public Object h(Object obj) {
        return ((r8.c) this.R).g(obj);
    }

    @Override // f0.t
    public s i() {
        Integer num = (Integer) ((CaptureResult) this.R).get(CaptureResult.CONTROL_AWB_STATE);
        s sVar = s.P;
        if (num == null) {
            return sVar;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    if (intValue != 3) {
                        f2.c.u("C2CameraCaptureResult", "Undefined awb state: " + num);
                        return sVar;
                    }
                    return s.T;
                }
                return s.S;
            }
            return s.R;
        }
        return s.Q;
    }

    @Override // u5.m
    public boolean j(CharSequence charSequence, int i10, int i11, u5.s sVar) {
        Spannable spannableString;
        if ((sVar.f8722c & 4) > 0) {
            return true;
        }
        if (((u) this.Q) == null) {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            this.Q = new u(spannableString);
        }
        ((t6.e) this.R).getClass();
        ((u) this.Q).setSpan(new u5.t(sVar), i10, i11, 33);
        return true;
    }

    @Override // f0.t
    public CaptureResult k() {
        return (CaptureResult) this.R;
    }

    @Override // v3.p1
    public void l(o1 o1Var) {
        int i10;
        c0 c0Var = (c0) this.R;
        c0Var.a();
        e0 e0Var = (e0) o1Var.Q;
        Object[] objArr = e0Var.f9563b;
        long[] jArr = e0Var.f9564c;
        int i11 = e0Var.e;
        while (i11 != Integer.MAX_VALUE) {
            int i12 = (int) ((jArr[i11] >> 31) & 2147483647L);
            Object obj = objArr[i11];
            Object b10 = ((n1.z) this.Q).b(obj);
            int d10 = c0Var.d(b10);
            if (d10 >= 0) {
                i10 = c0Var.f9556c[d10];
            } else {
                i10 = 0;
            }
            if (i10 == 7) {
                o1Var.remove(obj);
            } else {
                c0Var.g(i10 + 1, b10);
            }
            i11 = i12;
        }
    }

    @Override // f0.t
    public f0.r m() {
        Integer num = (Integer) ((CaptureResult) this.R).get(CaptureResult.CONTROL_AF_STATE);
        f0.r rVar = f0.r.P;
        if (num == null) {
            return rVar;
        }
        switch (num.intValue()) {
            case 0:
                return f0.r.Q;
            case BuildConfig.VERSION_CODE /* 1 */:
            case Logger.DEBUG /* 3 */:
                return f0.r.R;
            case Logger.VERBOSE /* 2 */:
                return f0.r.S;
            case Logger.INFO /* 4 */:
                return f0.r.U;
            case 5:
                return f0.r.V;
            case 6:
                return f0.r.T;
            default:
                f2.c.u("C2CameraCaptureResult", "Undefined af state: " + num);
                return rVar;
        }
    }

    @Override // v3.p1
    public boolean n(Object obj, Object obj2) {
        n1.z zVar = (n1.z) this.Q;
        return j.b(zVar.b(obj), zVar.b(obj2));
    }

    public a o(a aVar) {
        s7.a aVar2 = (s7.a) this.Q;
        if (aVar2.equals((s7.a) aVar.Q)) {
            if (A()) {
                return aVar;
            }
            if (aVar.A()) {
                return this;
            }
            int[] iArr = (int[]) this.R;
            int[] iArr2 = (int[]) aVar.R;
            if (iArr.length <= iArr2.length) {
                iArr2 = iArr;
                iArr = iArr2;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i10 = length; i10 < iArr.length; i10++) {
                iArr3[i10] = aVar2.a(iArr2[i10 - length], iArr[i10]);
            }
            return new a(aVar2, iArr3);
        }
        throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
    }

    public v p(List list) {
        g gVar;
        Exception e;
        long b10;
        g gVar2;
        o0 o0Var = null;
        try {
            int size = list.size();
            int i10 = 0;
            gVar = null;
            while (i10 < size) {
                try {
                    gVar2 = (g) list.get(i10);
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    gVar2.a((h0) this.R);
                    i10++;
                    gVar = gVar2;
                } catch (Exception e11) {
                    e = e11;
                    gVar = gVar2;
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb3.append(((b8.b) ((h0) this.R).f916f).b());
                    sb3.append(", composition=");
                    sb3.append(((h0) this.R).g());
                    sb3.append(", selection=");
                    h0 h0Var = (h0) this.R;
                    sb3.append((Object) o0.h(f0.b(h0Var.f913b, h0Var.f914c)));
                    sb3.append("):");
                    sb2.append(sb3.toString());
                    sb2.append('\n');
                    o.m0(list, sb2, new k1(18, gVar, this), 60);
                    String sb4 = sb2.toString();
                    j.e("toString(...)", sb4);
                    throw new RuntimeException(sb4, e);
                }
            }
            h0 h0Var2 = (h0) this.R;
            h0Var2.getClass();
            i4.g gVar3 = new i4.g(((b8.b) h0Var2.f916f).toString());
            h0 h0Var3 = (h0) this.R;
            long b11 = f0.b(h0Var3.f913b, h0Var3.f914c);
            o0 o0Var2 = new o0(b11);
            if (!o0.g(((v) this.Q).f6872b)) {
                o0Var = o0Var2;
            }
            if (o0Var != null) {
                b10 = o0Var.f4778a;
            } else {
                b10 = f0.b(o0.e(b11), o0.f(b11));
            }
            v vVar = new v(gVar3, b10, ((h0) this.R).g());
            this.Q = vVar;
            return vVar;
        } catch (Exception e12) {
            gVar = null;
            e = e12;
        }
    }

    public void q() {
        g1 g1Var;
        ImageView imageView = (ImageView) this.Q;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            int i10 = y.f6456a;
        }
        if (drawable != null && (g1Var = (g1) this.R) != null) {
            m.o.c(drawable, g1Var, imageView.getDrawableState());
        }
    }

    public void r() {
        u0 u0Var = (u0) this.Q;
        if (u0Var != null) {
            ((AtomicBoolean) u0Var.Q).set(true);
            ((ScheduledFuture) u0Var.R).cancel(true);
        }
        this.Q = null;
    }

    public int s(int i10) {
        s7.a aVar = (s7.a) this.Q;
        int[] iArr = (int[]) this.R;
        if (i10 == 0) {
            return u(0);
        }
        if (i10 == 1) {
            int i11 = 0;
            for (int i12 : iArr) {
                i11 = aVar.a(i11, i12);
            }
            return i11;
        }
        int i13 = iArr[0];
        int length = iArr.length;
        for (int i14 = 1; i14 < length; i14++) {
            i13 = aVar.a(aVar.c(i10, i13), iArr[i14]);
        }
        return i13;
    }

    public r7.a t(int i10) {
        r7.a aVar;
        r7.a aVar2;
        r7.a[] aVarArr = (r7.a[]) this.R;
        r7.a aVar3 = aVarArr[z(i10)];
        if (aVar3 != null) {
            return aVar3;
        }
        for (int i11 = 1; i11 < 5; i11++) {
            int z3 = z(i10) - i11;
            if (z3 >= 0 && (aVar2 = aVarArr[z3]) != null) {
                return aVar2;
            }
            int z10 = z(i10) + i11;
            if (z10 < aVarArr.length && (aVar = aVarArr[z10]) != null) {
                return aVar;
            }
        }
        return null;
    }

    public String toString() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return "Bounds{lower=" + ((e5.b) this.Q) + " upper=" + ((e5.b) this.R) + "}";
            case 13:
                Formatter formatter = new Formatter();
                try {
                    int i10 = 0;
                    for (r7.a aVar : (r7.a[]) this.R) {
                        if (aVar == null) {
                            formatter.format("%3d:    |   %n", Integer.valueOf(i10));
                            i10++;
                        } else {
                            formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i10), Integer.valueOf(aVar.f7990f), Integer.valueOf(aVar.e));
                            i10++;
                        }
                    }
                    String formatter2 = formatter.toString();
                    formatter.close();
                    return formatter2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            formatter.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            case 20:
                StringBuilder sb2 = new StringBuilder(w() * 8);
                for (int w10 = w(); w10 >= 0; w10--) {
                    int u10 = u(w10);
                    if (u10 != 0) {
                        if (u10 < 0) {
                            sb2.append(" - ");
                            u10 = -u10;
                        } else if (sb2.length() > 0) {
                            sb2.append(" + ");
                        }
                        if (w10 == 0 || u10 != 1) {
                            sb2.append(u10);
                        }
                        if (w10 != 0) {
                            if (w10 == 1) {
                                sb2.append('x');
                            } else {
                                sb2.append("x^");
                                sb2.append(w10);
                            }
                        }
                    }
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public int u(int i10) {
        return ((int[]) this.R)[(r1.length - 1) - i10];
    }

    @Override // i0.c
    public void v(Throwable th) {
        switch (this.P) {
            case 5:
                int i10 = ((k) this.Q).f6697f;
                if (i10 == 2 && (th instanceof CancellationException)) {
                    f2.c.q("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    return;
                }
                f2.c.U("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + f2.e.z(i10), th);
                return;
            case j1.d.f4947d /* 9 */:
                int i11 = ((k) this.Q).f6697f;
                if (i11 == 2 && (th instanceof CancellationException)) {
                    f2.c.q("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                    return;
                }
                f2.c.U("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + f2.e.z(i11), th);
                return;
            case 17:
                throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
            default:
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
        }
    }

    public int w() {
        return ((int[]) this.R).length - 1;
    }

    @Override // i0.c
    public void x(Object obj) {
        boolean z3;
        switch (this.P) {
            case 5:
                n0.l lVar = (n0.l) obj;
                lVar.getClass();
                ((n0.d) ((u0) this.R).R).c(lVar);
                return;
            case j1.d.f4947d /* 9 */:
                n0.l lVar2 = (n0.l) obj;
                lVar2.getClass();
                ((n0.m) ((cc.a) this.R).f1400a).c(lVar2);
                return;
            case 17:
                ((Surface) this.Q).release();
                ((SurfaceTexture) this.R).release();
                return;
            default:
                if (((i) obj).f10479a != 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f2.c.m("Unexpected result from SurfaceRequest. Surface was provided twice.", z3);
                f2.c.q("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                ((SurfaceTexture) this.Q).release();
                u0.v vVar = ((u0.u) this.R).P;
                if (vVar.f8664j != null) {
                    vVar.f8664j = null;
                    return;
                }
                return;
        }
    }

    public n0 y() {
        return (n0) ((j1) this.R).getValue();
    }

    public int z(int i10) {
        return i10 - ((r7.c) this.Q).f7998h;
    }

    public /* synthetic */ a(int i10, Object obj, Object obj2, boolean z3) {
        this.P = i10;
        this.R = obj;
        this.Q = obj2;
    }

    public /* synthetic */ a(int i10, boolean z3) {
        this.P = i10;
    }

    public a(s7.a aVar, int[] iArr) {
        this.P = 20;
        if (iArr.length != 0) {
            this.Q = aVar;
            int length = iArr.length;
            int i10 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i10 < length && iArr[i10] == 0) {
                    i10++;
                }
                if (i10 == length) {
                    this.R = new int[]{0};
                    return;
                }
                int i11 = length - i10;
                int[] iArr2 = new int[i11];
                this.R = iArr2;
                System.arraycopy(iArr, i10, iArr2, 0, i11);
                return;
            }
            this.R = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public a(x3.f0 f0Var, n0 n0Var) {
        this.P = 28;
        this.Q = f0Var;
        this.R = k2.s.x(n0Var);
    }

    public a(r7.c cVar) {
        this.P = 13;
        this.Q = new r7.c(cVar);
        this.R = new r7.a[(cVar.f7999i - cVar.f7998h) + 1];
    }

    public a(int i10) {
        this.P = i10;
        switch (i10) {
            case Logger.INFO /* 4 */:
                this.Q = new e0.g(26);
                this.R = new y0.s(16);
                return;
            case 7:
                z1 z1Var = b1.e.f585j;
                Float valueOf = Float.valueOf(0.0f);
                this.R = new n(z1Var, valueOf, (b1.s) z1Var.f716a.g(valueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                return;
            default:
                this.Q = (ImageCaptureFailedForSpecificCombinationQuirk) k0.a.f5534a.j(ImageCaptureFailedForSpecificCombinationQuirk.class);
                this.R = (PreviewGreenTintQuirk) k0.a.f5534a.j(PreviewGreenTintQuirk.class);
                return;
        }
    }

    public a(CameraCaptureSession cameraCaptureSession, f2.g gVar) {
        this.P = 22;
        cameraCaptureSession.getClass();
        this.Q = cameraCaptureSession;
        this.R = gVar;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.lifecycle.b0, java.lang.Object, androidx.lifecycle.z] */
    public a(l0 l0Var) {
        this.P = 16;
        this.Q = l0Var;
        ?? zVar = new androidx.lifecycle.z();
        this.R = zVar;
        zVar.i(new d(5, null));
    }

    public a(ImageView imageView) {
        this.P = 3;
        this.Q = imageView;
    }

    public a(String str) {
        this.P = 26;
        this.Q = (ExtraSupportedOutputSizeQuirk) v.a.f8981a.j(ExtraSupportedOutputSizeQuirk.class);
        this.R = new i9.t(str, 5);
    }

    public a(n1.z zVar) {
        this.P = 6;
        this.Q = zVar;
        c0 c0Var = y0.l0.f9589a;
        this.R = new c0();
    }

    public a(WindowInsetsAnimation.Bounds bounds) {
        Insets lowerBound;
        Insets upperBound;
        this.P = 2;
        lowerBound = bounds.getLowerBound();
        this.Q = e5.b.d(lowerBound);
        upperBound = bounds.getUpperBound();
        this.R = e5.b.d(upperBound);
    }

    public a(h0.k kVar) {
        this.P = 18;
        this.R = new AtomicBoolean(true);
    }

    public a(s.b0 b0Var) {
        this.P = 15;
        this.R = b0Var;
        this.Q = null;
    }
}
