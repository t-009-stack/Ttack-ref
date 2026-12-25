package z;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10501a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final Size f10502b;

    /* renamed from: c, reason: collision with root package name */
    public final w f10503c;

    /* renamed from: d, reason: collision with root package name */
    public final f0.c0 f10504d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final z4.l f10505f;

    /* renamed from: g, reason: collision with root package name */
    public final z4.i f10506g;

    /* renamed from: h, reason: collision with root package name */
    public final z4.l f10507h;

    /* renamed from: i, reason: collision with root package name */
    public final z4.i f10508i;

    /* renamed from: j, reason: collision with root package name */
    public final z4.i f10509j;

    /* renamed from: k, reason: collision with root package name */
    public final f0.h1 f10510k;

    /* renamed from: l, reason: collision with root package name */
    public j f10511l;

    /* renamed from: m, reason: collision with root package name */
    public m1 f10512m;

    /* renamed from: n, reason: collision with root package name */
    public Executor f10513n;

    static {
        Range range = f0.l.f3224h;
    }

    public n1(Size size, f0.c0 c0Var, boolean z3, w wVar, n0.e eVar) {
        this.f10502b = size;
        this.f10504d = c0Var;
        this.e = z3;
        f2.c.d("SurfaceRequest's DynamicRange must always be fully specified.", wVar.b());
        this.f10503c = wVar;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i10 = 0;
        z4.l o10 = f2.a.o(new z4.j() { // from class: z.j1
            @Override // z4.j
            public final Object b(z4.i iVar) {
                switch (i10) {
                    case 0:
                        atomicReference.set(iVar);
                        return str + "-cancellation";
                    case BuildConfig.VERSION_CODE /* 1 */:
                        atomicReference.set(iVar);
                        return str + "-status";
                    default:
                        atomicReference.set(iVar);
                        return str + "-Surface";
                }
            }
        });
        z4.i iVar = (z4.i) atomicReference.get();
        iVar.getClass();
        this.f10509j = iVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        final int i11 = 1;
        z4.l o11 = f2.a.o(new z4.j() { // from class: z.j1
            @Override // z4.j
            public final Object b(z4.i iVar2) {
                switch (i11) {
                    case 0:
                        atomicReference2.set(iVar2);
                        return str + "-cancellation";
                    case BuildConfig.VERSION_CODE /* 1 */:
                        atomicReference2.set(iVar2);
                        return str + "-status";
                    default:
                        atomicReference2.set(iVar2);
                        return str + "-Surface";
                }
            }
        });
        this.f10507h = o11;
        o11.a(new i0.h(0, o11, new v(1, iVar, o10)), f2.g.w());
        z4.i iVar2 = (z4.i) atomicReference2.get();
        iVar2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i12 = 2;
        z4.l o12 = f2.a.o(new z4.j() { // from class: z.j1
            @Override // z4.j
            public final Object b(z4.i iVar22) {
                switch (i12) {
                    case 0:
                        atomicReference3.set(iVar22);
                        return str + "-cancellation";
                    case BuildConfig.VERSION_CODE /* 1 */:
                        atomicReference3.set(iVar22);
                        return str + "-status";
                    default:
                        atomicReference3.set(iVar22);
                        return str + "-Surface";
                }
            }
        });
        this.f10505f = o12;
        z4.i iVar3 = (z4.i) atomicReference3.get();
        iVar3.getClass();
        this.f10506g = iVar3;
        f0.h1 h1Var = new f0.h1(this, size);
        this.f10510k = h1Var;
        q6.a d10 = i0.i.d(h1Var.e);
        o12.a(new i0.h(0, o12, new v2.h(d10, iVar2, str)), f2.g.w());
        d10.a(new n0.b(this, 1), f2.g.w());
        h0.a w10 = f2.g.w();
        AtomicReference atomicReference4 = new AtomicReference(null);
        z4.l o13 = f2.a.o(new e0.h(12, this, atomicReference4));
        o13.a(new i0.h(0, o13, new j0(2, eVar)), w10);
        z4.i iVar4 = (z4.i) atomicReference4.get();
        iVar4.getClass();
        this.f10508i = iVar4;
    }

    public final void a(final Surface surface, Executor executor, final k5.a aVar) {
        if (!surface.isValid()) {
            final int i10 = 0;
            executor.execute(new Runnable() { // from class: z.k1
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            aVar.accept(new i(2, surface));
                            return;
                        case BuildConfig.VERSION_CODE /* 1 */:
                            aVar.accept(new i(3, surface));
                            return;
                        default:
                            aVar.accept(new i(4, surface));
                            return;
                    }
                }
            });
            return;
        }
        if (!this.f10506g.a(surface)) {
            z4.l lVar = this.f10505f;
            if (!lVar.isCancelled()) {
                f2.c.m(null, lVar.Q.isDone());
                try {
                    lVar.get();
                    final int i11 = 1;
                    executor.execute(new Runnable() { // from class: z.k1
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    aVar.accept(new i(2, surface));
                                    return;
                                case BuildConfig.VERSION_CODE /* 1 */:
                                    aVar.accept(new i(3, surface));
                                    return;
                                default:
                                    aVar.accept(new i(4, surface));
                                    return;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i12 = 2;
                    executor.execute(new Runnable() { // from class: z.k1
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i12) {
                                case 0:
                                    aVar.accept(new i(2, surface));
                                    return;
                                case BuildConfig.VERSION_CODE /* 1 */:
                                    aVar.accept(new i(3, surface));
                                    return;
                                default:
                                    aVar.accept(new i(4, surface));
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        v vVar = new v(2, aVar, surface);
        z4.l lVar2 = this.f10507h;
        lVar2.a(new i0.h(0, lVar2, vVar), executor);
    }

    public final void b(Executor executor, m1 m1Var) {
        j jVar;
        synchronized (this.f10501a) {
            this.f10512m = m1Var;
            this.f10513n = executor;
            jVar = this.f10511l;
        }
        if (jVar != null) {
            executor.execute(new i1(m1Var, jVar, 1));
        }
    }

    public final boolean c() {
        return this.f10506g.b(new a7.q("Surface request will not complete.", 1));
    }
}
