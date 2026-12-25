package f0;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class w0 {

    /* renamed from: k, reason: collision with root package name */
    public static final Size f3295k = new Size(0, 0);

    /* renamed from: l, reason: collision with root package name */
    public static final boolean f3296l = f2.c.J(3, "DeferrableSurface");

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f3297m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicInteger f3298n = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public final Object f3299a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public int f3300b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3301c = false;

    /* renamed from: d, reason: collision with root package name */
    public z4.i f3302d;
    public final z4.l e;

    /* renamed from: f, reason: collision with root package name */
    public z4.i f3303f;

    /* renamed from: g, reason: collision with root package name */
    public final z4.l f3304g;

    /* renamed from: h, reason: collision with root package name */
    public final Size f3305h;

    /* renamed from: i, reason: collision with root package name */
    public final int f3306i;

    /* renamed from: j, reason: collision with root package name */
    public Class f3307j;

    public w0(Size size, int i10) {
        this.f3305h = size;
        this.f3306i = i10;
        final int i11 = 0;
        z4.l o10 = f2.a.o(new z4.j(this) { // from class: f0.u0
            public final /* synthetic */ w0 Q;

            {
                this.Q = this;
            }

            @Override // z4.j
            public final Object b(z4.i iVar) {
                int i12 = i11;
                w0 w0Var = this.Q;
                switch (i12) {
                    case 0:
                        synchronized (w0Var.f3299a) {
                            w0Var.f3302d = iVar;
                        }
                        return "DeferrableSurface-termination(" + w0Var + ")";
                    default:
                        synchronized (w0Var.f3299a) {
                            w0Var.f3303f = iVar;
                        }
                        return "DeferrableSurface-close(" + w0Var + ")";
                }
            }
        });
        this.e = o10;
        final int i12 = 1;
        this.f3304g = f2.a.o(new z4.j(this) { // from class: f0.u0
            public final /* synthetic */ w0 Q;

            {
                this.Q = this;
            }

            @Override // z4.j
            public final Object b(z4.i iVar) {
                int i122 = i12;
                w0 w0Var = this.Q;
                switch (i122) {
                    case 0:
                        synchronized (w0Var.f3299a) {
                            w0Var.f3302d = iVar;
                        }
                        return "DeferrableSurface-termination(" + w0Var + ")";
                    default:
                        synchronized (w0Var.f3299a) {
                            w0Var.f3303f = iVar;
                        }
                        return "DeferrableSurface-close(" + w0Var + ")";
                }
            }
        });
        if (f2.c.J(3, "DeferrableSurface")) {
            e(f3298n.incrementAndGet(), f3297m.get(), "Surface created");
            o10.Q.a(new a3.d(8, this, Log.getStackTraceString(new Exception())), f2.g.w());
        }
    }

    public void a() {
        z4.i iVar;
        synchronized (this.f3299a) {
            try {
                if (!this.f3301c) {
                    this.f3301c = true;
                    this.f3303f.a(null);
                    if (this.f3300b == 0) {
                        iVar = this.f3302d;
                        this.f3302d = null;
                    } else {
                        iVar = null;
                    }
                    if (f2.c.J(3, "DeferrableSurface")) {
                        f2.c.q("DeferrableSurface", "surface closed,  useCount=" + this.f3300b + " closed=true " + this);
                    }
                } else {
                    iVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.a(null);
        }
    }

    public final void b() {
        z4.i iVar;
        synchronized (this.f3299a) {
            try {
                int i10 = this.f3300b;
                if (i10 != 0) {
                    int i11 = i10 - 1;
                    this.f3300b = i11;
                    if (i11 == 0 && this.f3301c) {
                        iVar = this.f3302d;
                        this.f3302d = null;
                    } else {
                        iVar = null;
                    }
                    if (f2.c.J(3, "DeferrableSurface")) {
                        f2.c.q("DeferrableSurface", "use count-1,  useCount=" + this.f3300b + " closed=" + this.f3301c + " " + this);
                        if (this.f3300b == 0) {
                            e(f3298n.get(), f3297m.decrementAndGet(), "Surface no longer in use");
                        }
                    }
                } else {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.a(null);
        }
    }

    public final q6.a c() {
        synchronized (this.f3299a) {
            try {
                if (this.f3301c) {
                    return new i0.k(1, new v0("DeferrableSurface already closed.", this));
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f3299a) {
            try {
                int i10 = this.f3300b;
                if (i10 == 0 && this.f3301c) {
                    throw new v0("Cannot begin use on a closed surface.", this);
                }
                this.f3300b = i10 + 1;
                if (f2.c.J(3, "DeferrableSurface")) {
                    if (this.f3300b == 1) {
                        e(f3298n.get(), f3297m.incrementAndGet(), "New surface in use");
                    }
                    f2.c.q("DeferrableSurface", "use count+1, useCount=" + this.f3300b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i10, int i11, String str) {
        if (!f3296l && f2.c.J(3, "DeferrableSurface")) {
            f2.c.q("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        f2.c.q("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public abstract q6.a f();
}
