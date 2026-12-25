package y3;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends s8.k implements r8.a {
    public static final g0 R;
    public static final g0 S;
    public static final g0 T;
    public static final g0 U;
    public static final g0 V;
    public static final g0 W;
    public static final g0 X;
    public static final g0 Y;
    public static final g0 Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final g0 f9718a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final g0 f9719b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final g0 f9720c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final g0 f9721d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final g0 f9722e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final g0 f9723f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final g0 f9724g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final g0 f9725h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final g0 f9726i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final g0 f9727j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final g0 f9728k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final g0 f9729l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final g0 f9730m0;

    /* renamed from: n0, reason: collision with root package name */
    public static final g0 f9731n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final g0 f9732o0;

    /* renamed from: p0, reason: collision with root package name */
    public static final g0 f9733p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final g0 f9734q0;

    /* renamed from: r0, reason: collision with root package name */
    public static final g0 f9735r0;

    /* renamed from: s0, reason: collision with root package name */
    public static final g0 f9736s0;

    /* renamed from: t0, reason: collision with root package name */
    public static final g0 f9737t0;
    public final /* synthetic */ int Q;

    static {
        int i10 = 0;
        R = new g0(i10, 0);
        S = new g0(i10, 1);
        T = new g0(i10, 2);
        U = new g0(i10, 3);
        V = new g0(i10, 4);
        W = new g0(i10, 5);
        X = new g0(i10, 6);
        Y = new g0(i10, 7);
        Z = new g0(i10, 8);
        f9718a0 = new g0(i10, 9);
        f9719b0 = new g0(i10, 10);
        f9720c0 = new g0(i10, 11);
        f9721d0 = new g0(i10, 12);
        f9722e0 = new g0(i10, 13);
        f9723f0 = new g0(i10, 14);
        f9724g0 = new g0(i10, 15);
        f9725h0 = new g0(i10, 16);
        f9726i0 = new g0(i10, 17);
        f9727j0 = new g0(i10, 18);
        f9728k0 = new g0(i10, 19);
        f9729l0 = new g0(i10, 20);
        f9730m0 = new g0(i10, 21);
        f9731n0 = new g0(i10, 22);
        f9732o0 = new g0(i10, 23);
        f9733p0 = new g0(i10, 24);
        f9734q0 = new g0(i10, 25);
        f9735r0 = new g0(i10, 26);
        f9736s0 = new g0(i10, 27);
        f9737t0 = new g0(i10, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.a
    public final Object a() {
        d9.t0 t0Var;
        h8.h i10;
        long Q;
        Choreographer choreographer;
        d9.r rVar = null;
        Object[] objArr = 0;
        switch (this.Q) {
            case 0:
                k0.b("LocalConfiguration");
                throw null;
            case BuildConfig.VERSION_CODE /* 1 */:
                k0.b("LocalContext");
                throw null;
            case Logger.VERBOSE /* 2 */:
                k0.b("LocalImageVectorCache");
                throw null;
            case Logger.DEBUG /* 3 */:
                k0.b("LocalResourceIdCache");
                throw null;
            case Logger.INFO /* 4 */:
                k0.b("LocalView");
                throw null;
            case 5:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    k9.e eVar = d9.j0.f2961a;
                    e9.d dVar = i9.n.f4879a;
                    r8.e a0Var = new com.oxprobabillity.hardtack.a0(2, objArr == true ? 1 : 0, 9);
                    Thread currentThread = Thread.currentThread();
                    h8.d dVar2 = h8.d.P;
                    h8.e eVar2 = (h8.e) dVar.C(dVar2);
                    h8.i iVar = h8.i.P;
                    if (eVar2 == null) {
                        t0Var = d9.t1.a();
                        i10 = d9.z.i(iVar, f2.f.H(dVar, t0Var), true);
                        k9.e eVar3 = d9.j0.f2961a;
                        if (i10 != eVar3 && i10.C(dVar2) == null) {
                            i10 = i10.G(eVar3);
                        }
                    } else {
                        if (eVar2 instanceof d9.t0) {
                        }
                        t0Var = (d9.t0) d9.t1.f2970a.get();
                        i10 = d9.z.i(iVar, dVar, true);
                        k9.e eVar4 = d9.j0.f2961a;
                        if (i10 != eVar4 && i10.C(dVar2) == null) {
                            i10 = i10.G(eVar4);
                        }
                    }
                    d9.f fVar = new d9.f(i10, currentThread, t0Var);
                    fVar.l0(d9.y.P, fVar, a0Var);
                    d9.t0 t0Var2 = fVar.T;
                    if (t0Var2 != null) {
                        int i11 = d9.t0.U;
                        t0Var2.P(false);
                    }
                    while (true) {
                        if (t0Var2 != null) {
                            try {
                                Q = t0Var2.Q();
                            } catch (Throwable th) {
                                if (t0Var2 != null) {
                                    int i12 = d9.t0.U;
                                    t0Var2.M(false);
                                }
                                throw th;
                            }
                        } else {
                            Q = Long.MAX_VALUE;
                        }
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d9.i1.P;
                        if (atomicReferenceFieldUpdater.get(fVar) instanceof d9.y0) {
                            LockSupport.parkNanos(fVar, Q);
                            if (Thread.interrupted()) {
                                fVar.B(new InterruptedException());
                            }
                        } else {
                            if (t0Var2 != null) {
                                int i13 = d9.t0.U;
                                t0Var2.M(false);
                            }
                            Object x10 = d9.z.x(atomicReferenceFieldUpdater.get(fVar));
                            if (x10 instanceof d9.r) {
                                rVar = (d9.r) x10;
                            }
                            if (rVar == null) {
                                choreographer = (Choreographer) x10;
                            } else {
                                throw rVar.f2968a;
                            }
                        }
                    }
                }
                p0 p0Var = new p0(choreographer, Handler.createAsync(Looper.getMainLooper()));
                return f2.f.H(p0Var, p0Var.f9773a0);
            case 6:
            case 7:
                return null;
            case 8:
                e1.b("LocalAutofillManager");
                throw null;
            case j1.d.f4947d /* 9 */:
                e1.b("LocalAutofillTree");
                throw null;
            case j1.d.f4948f /* 10 */:
                e1.b("LocalClipboard");
                throw null;
            case 11:
                e1.b("LocalClipboardManager");
                throw null;
            case 12:
                return Boolean.TRUE;
            case 13:
                e1.b("LocalDensity");
                throw null;
            case 14:
                e1.b("LocalFocusManager");
                throw null;
            case j1.d.f4950h /* 15 */:
                e1.b("LocalFontFamilyResolver");
                throw null;
            case 16:
                e1.b("LocalFontLoader");
                throw null;
            case 17:
                e1.b("LocalGraphicsContext");
                throw null;
            case 18:
                e1.b("LocalHapticFeedback");
                throw null;
            case 19:
                e1.b("LocalInputManager");
                throw null;
            case 20:
                e1.b("LocalLayoutDirection");
                throw null;
            case 21:
                return null;
            case 22:
                return Boolean.FALSE;
            case 23:
            case 24:
                return null;
            case 25:
                e1.b("LocalTextToolbar");
                throw null;
            case 26:
                e1.b("LocalUriHandler");
                throw null;
            case 27:
                e1.b("LocalViewConfiguration");
                throw null;
            default:
                e1.b("LocalWindowInfo");
                throw null;
        }
    }
}
