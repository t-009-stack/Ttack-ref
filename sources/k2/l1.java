package k2;

import android.os.Trace;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.atomic.AtomicReference;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final z f5595a;

    /* renamed from: b, reason: collision with root package name */
    public final w f5596b;

    /* renamed from: c, reason: collision with root package name */
    public final r f5597c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.e f5598d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final x3.b2 f5599f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f5600g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReference f5601h = new AtomicReference(m1.R);

    /* renamed from: i, reason: collision with root package name */
    public long f5602i = s2.i.b();

    /* renamed from: j, reason: collision with root package name */
    public y0.i0 f5603j;

    /* renamed from: k, reason: collision with root package name */
    public final s2.j f5604k;

    /* renamed from: l, reason: collision with root package name */
    public final y1 f5605l;

    public l1(z zVar, w wVar, r rVar, y0.k0 k0Var, r8.e eVar, boolean z3, x3.b2 b2Var, Object obj) {
        this.f5595a = zVar;
        this.f5596b = wVar;
        this.f5597c = rVar;
        this.f5598d = eVar;
        this.e = z3;
        this.f5599f = b2Var;
        this.f5600g = obj;
        y0.i0 i0Var = y0.p0.f9598a;
        s8.j.d("null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>", i0Var);
        this.f5603j = i0Var;
        s2.j jVar = new s2.j();
        jVar.h(k0Var, rVar.D());
        this.f5604k = jVar;
        this.f5605l = new y1(b2Var.R);
    }

    public final void a() {
        AtomicReference atomicReference = this.f5601h;
        try {
            switch (((m1) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case BuildConfig.VERSION_CODE /* 1 */:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case Logger.VERBOSE /* 2 */:
                case Logger.DEBUG /* 3 */:
                case Logger.INFO /* 4 */:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    m1 m1Var = m1.U;
                    m1 m1Var2 = m1.V;
                    while (!atomicReference.compareAndSet(m1Var, m1Var2)) {
                        if (atomicReference.get() != m1Var) {
                            p1.b("Unexpected state change from: " + m1Var + " to: " + m1Var2 + '.');
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new RuntimeException();
            }
        } catch (Exception e) {
            atomicReference.set(m1.P);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.f5600g) {
                try {
                    this.f5605l.c(this.f5599f, this.f5604k);
                    this.f5604k.c();
                    this.f5604k.d();
                } finally {
                    this.f5604k.b();
                    this.f5595a.f5723f0 = null;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final boolean c() {
        if (((m1) this.f5601h.get()).compareTo(m1.U) >= 0) {
            return true;
        }
        return false;
    }

    public final void d() {
        boolean z3;
        m1 m1Var = m1.S;
        m1 m1Var2 = m1.U;
        while (true) {
            AtomicReference atomicReference = this.f5601h;
            if (atomicReference.compareAndSet(m1Var, m1Var2)) {
                z3 = true;
                break;
            } else if (atomicReference.get() != m1Var) {
                z3 = false;
                break;
            }
        }
        if (!z3) {
            p1.b("Unexpected state change from: " + m1Var + " to: " + m1Var2 + '.');
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0016. Please report as an issue. */
    public final boolean e(b1.z zVar) {
        AtomicReference atomicReference = this.f5601h;
        try {
            int ordinal = ((m1) atomicReference.get()).ordinal();
            z zVar2 = this.f5595a;
            w wVar = this.f5596b;
            switch (ordinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case BuildConfig.VERSION_CODE /* 1 */:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case Logger.VERBOSE /* 2 */:
                    r rVar = this.f5597c;
                    boolean z3 = this.e;
                    if (z3) {
                        rVar.f5656z = 0;
                        rVar.f5655y = true;
                    }
                    try {
                        this.f5603j = wVar.b(zVar2, zVar, this.f5598d);
                        m1 m1Var = m1.R;
                        m1 m1Var2 = m1.S;
                        while (true) {
                            if (!atomicReference.compareAndSet(m1Var, m1Var2)) {
                                if (atomicReference.get() != m1Var) {
                                    p1.b("Unexpected state change from: " + m1Var + " to: " + m1Var2 + '.');
                                }
                            }
                        }
                        if (this.f5603j.g()) {
                            d();
                        }
                        return c();
                    } finally {
                        if (z3) {
                            rVar.v();
                        }
                    }
                case Logger.DEBUG /* 3 */:
                    m1 m1Var3 = m1.S;
                    m1 m1Var4 = m1.T;
                    while (true) {
                        if (!atomicReference.compareAndSet(m1Var3, m1Var4)) {
                            if (atomicReference.get() != m1Var3) {
                                p1.b("Unexpected state change from: " + m1Var3 + " to: " + m1Var4 + '.');
                            }
                        }
                    }
                    long j7 = this.f5602i;
                    try {
                        this.f5602i = s2.i.b();
                        this.f5603j = wVar.n(zVar2, zVar, this.f5603j);
                        this.f5602i = j7;
                        m1 m1Var5 = m1.T;
                        m1 m1Var6 = m1.S;
                        while (true) {
                            if (!atomicReference.compareAndSet(m1Var5, m1Var6)) {
                                if (atomicReference.get() != m1Var5) {
                                    p1.b("Unexpected state change from: " + m1Var5 + " to: " + m1Var6 + '.');
                                }
                            }
                        }
                        if (this.f5603j.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th) {
                        this.f5602i = j7;
                        m1 m1Var7 = m1.T;
                        m1 m1Var8 = m1.S;
                        while (true) {
                            if (!atomicReference.compareAndSet(m1Var7, m1Var8)) {
                                if (atomicReference.get() != m1Var7) {
                                    p1.b("Unexpected state change from: " + m1Var7 + " to: " + m1Var8 + '.');
                                }
                            }
                        }
                        throw th;
                    }
                case Logger.INFO /* 4 */:
                    u.b("Recursive call to resume()");
                    throw new RuntimeException();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new RuntimeException();
            }
        } catch (Exception e) {
            atomicReference.set(m1.P);
            throw e;
        }
    }
}
