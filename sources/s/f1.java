package s;

import android.os.Build;
import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import f0.u2;
import f0.w2;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f1 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0.g f8113a;

    /* renamed from: b, reason: collision with root package name */
    public static final e8.g f8114b;

    /* renamed from: c, reason: collision with root package name */
    public static final e8.g f8115c;

    static {
        Class cls = Long.TYPE;
        s8.j.c(cls);
        f8113a = new f0.g("camera2.streamSpec.streamUseCase", cls, null);
        e8.g gVar = new e8.g(8);
        int i10 = Build.VERSION.SDK_INT;
        w2 w2Var = w2.S;
        w2 w2Var2 = w2.P;
        w2 w2Var3 = w2.Q;
        if (i10 >= 33) {
            w2 w2Var4 = w2.U;
            w2 w2Var5 = w2.R;
            gVar.put(4L, d8.l.q0(new w2[]{w2Var3, w2Var4, w2Var5}));
            gVar.put(1L, d8.l.q0(new w2[]{w2Var3, w2Var4, w2Var5}));
            gVar.put(2L, d8.h0.E(w2Var2));
            gVar.put(3L, d8.h0.E(w2Var));
        }
        f8114b = d8.c0.D(gVar);
        e8.g gVar2 = new e8.g(8);
        if (i10 >= 33) {
            gVar2.put(4L, d8.l.q0(new w2[]{w2Var3, w2Var2, w2Var}));
            gVar2.put(3L, d8.l.q0(new w2[]{w2Var3, w2Var}));
        }
        f8115c = d8.c0.D(gVar2);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [r.b, s.r0] */
    public static r.b a(f0.t0 t0Var, Long l10) {
        f0.g gVar = f8113a;
        if (t0Var.a(gVar) && s8.j.b(t0Var.b(gVar), l10)) {
            return null;
        }
        f0.o1 p5 = f0.o1.p(t0Var);
        p5.t(gVar, l10);
        return new r0(26, p5);
    }

    public static boolean b(w2 w2Var, long j7, List list) {
        if (Build.VERSION.SDK_INT >= 33) {
            if (w2Var == w2.T) {
                Long valueOf = Long.valueOf(j7);
                e8.g gVar = f8115c;
                if (gVar.containsKey(valueOf)) {
                    Object obj = gVar.get(Long.valueOf(j7));
                    s8.j.c(obj);
                    Set set = (Set) obj;
                    if (list.size() == set.size()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!set.contains((w2) it.next())) {
                                return false;
                            }
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
            Long valueOf2 = Long.valueOf(j7);
            e8.g gVar2 = f8114b;
            if (gVar2.containsKey(valueOf2)) {
                Object obj2 = gVar2.get(Long.valueOf(j7));
                s8.j.c(obj2);
                if (((Set) obj2).contains(w2Var)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean c(f0.t0 t0Var, w2 w2Var) {
        Object i10 = t0Var.i(u2.B, Boolean.FALSE);
        s8.j.c(i10);
        if (!((Boolean) i10).booleanValue()) {
            f0.g gVar = f0.c1.Q;
            if (t0Var.a(gVar)) {
                Object b10 = t0Var.b(gVar);
                s8.j.c(b10);
                int intValue = ((Number) b10).intValue();
                int ordinal = w2Var.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 3) {
                        v.a.f8981a.j(PreviewUnderExposureQuirk.class);
                        return false;
                    }
                    return false;
                }
                if (intValue == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
