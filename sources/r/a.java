package r;

import android.hardware.camera2.CaptureRequest;
import com.github.luben.zstd.BuildConfig;
import e0.h;
import f0.b1;
import f0.c1;
import f0.g;
import f0.n1;
import f0.o1;
import f0.s0;
import f0.t0;
import f0.t1;
import f0.u1;
import f0.u2;
import f0.w2;
import j0.l;
import java.util.UUID;
import org.maplibre.android.log.Logger;
import z.e1;
import z.f0;
import z.r0;
import z.s;
import z.x;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7830a;

    /* renamed from: b, reason: collision with root package name */
    public final o1 f7831b;

    public a(o1 o1Var, int i10) {
        this.f7830a = i10;
        switch (i10) {
            case Logger.INFO /* 4 */:
                this.f7831b = o1Var;
                g gVar = l.L;
                Class cls = (Class) o1Var.i(gVar, null);
                if (cls != null && !cls.equals(f0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                o1Var.t(u2.D, w2.R);
                o1Var.t(gVar, f0.class);
                g gVar2 = l.K;
                if (o1Var.i(gVar2, null) == null) {
                    o1Var.t(gVar2, f0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 5:
                this.f7831b = o1Var;
                g gVar3 = l.L;
                Class cls2 = (Class) o1Var.i(gVar3, null);
                if (cls2 != null && !cls2.equals(r0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                o1Var.t(u2.D, w2.P);
                o1Var.t(gVar3, r0.class);
                g gVar4 = l.K;
                if (o1Var.i(gVar4, null) == null) {
                    o1Var.t(gVar4, r0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 6:
                this.f7831b = o1Var;
                g gVar5 = l.L;
                Class cls3 = (Class) o1Var.i(gVar5, null);
                if (cls3 != null && !cls3.equals(e1.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls3);
                }
                o1Var.t(u2.D, w2.Q);
                o1Var.t(gVar5, e1.class);
                g gVar6 = l.K;
                if (o1Var.i(gVar6, null) == null) {
                    o1Var.t(gVar6, e1.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                g gVar7 = f0.e1.f3156m;
                if (((Integer) o1Var.i(gVar7, -1)).intValue() == -1) {
                    o1Var.t(gVar7, 2);
                    return;
                }
                return;
            default:
                this.f7831b = o1Var;
                g gVar8 = l.L;
                Class cls4 = (Class) o1Var.i(gVar8, null);
                if (cls4 != null && !cls4.equals(r0.d.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls4);
                }
                o1Var.t(u2.D, w2.T);
                o1Var.t(gVar8, r0.d.class);
                g gVar9 = l.K;
                if (o1Var.i(gVar9, null) == null) {
                    o1Var.t(gVar9, r0.d.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    public static a c(t0 t0Var) {
        a aVar = new a(2);
        t0Var.h(new h(9, aVar, t0Var));
        return aVar;
    }

    @Override // z.x
    public n1 a() {
        switch (this.f7830a) {
            case 0:
                throw null;
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.f7831b;
            case Logger.VERBOSE /* 2 */:
                throw null;
            case Logger.DEBUG /* 3 */:
            default:
                return this.f7831b;
            case Logger.INFO /* 4 */:
                return this.f7831b;
            case 5:
                return this.f7831b;
        }
    }

    public s.r0 b() {
        return new s.r0(26, t1.g(this.f7831b));
    }

    public u2 d() {
        switch (this.f7830a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return new r0.e(t1.g(this.f7831b));
            case Logger.VERBOSE /* 2 */:
            case Logger.DEBUG /* 3 */:
            default:
                return new u1(t1.g(this.f7831b));
            case Logger.INFO /* 4 */:
                return new b1(t1.g(this.f7831b));
            case 5:
                return new c1(t1.g(this.f7831b));
        }
    }

    public void e(CaptureRequest.Key key, Object obj) {
        this.f7831b.q(b.K(key), s0.R, obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(int i10) {
        this(o1.m(), 6);
        this.f7830a = i10;
        switch (i10) {
            case Logger.VERBOSE /* 2 */:
                this.f7831b = o1.m();
                return;
            case Logger.DEBUG /* 3 */:
                o1 m10 = o1.m();
                this.f7831b = m10;
                g gVar = l.L;
                Class cls = (Class) m10.i(gVar, null);
                if (cls != null && !cls.equals(s.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                m10.t(gVar, s.class);
                g gVar2 = l.K;
                if (m10.i(gVar2, null) == null) {
                    m10.t(gVar2, s.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case Logger.INFO /* 4 */:
                this(o1.m(), 4);
                return;
            case 5:
                this(o1.m(), 5);
                return;
            case 6:
                return;
            default:
                this.f7831b = o1.m();
                return;
        }
    }
}
