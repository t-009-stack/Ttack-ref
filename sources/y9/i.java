package y9;

import a8.o0;
import ba.n;
import com.github.luben.zstd.BuildConfig;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import s.b1;
import u9.m;
import u9.q;
import u9.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements Cloneable {
    public final q P;
    public final b1 Q;
    public final o0 R;
    public final h S;
    public final AtomicBoolean T;
    public Object U;
    public e V;
    public k W;
    public g2.g X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f10335a0;

    /* renamed from: b0, reason: collision with root package name */
    public volatile boolean f10336b0;

    /* renamed from: c0, reason: collision with root package name */
    public volatile g2.g f10337c0;

    /* renamed from: d0, reason: collision with root package name */
    public volatile k f10338d0;

    public i(q qVar, b1 b1Var) {
        this.P = qVar;
        this.Q = b1Var;
        this.R = (o0) qVar.Q.Q;
        qVar.T.getClass();
        h hVar = new h(this);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        hVar.g(0);
        this.S = hVar;
        this.T = new AtomicBoolean();
        this.f10335a0 = true;
    }

    public static final String a(i iVar) {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (iVar.f10336b0) {
            str = "canceled ";
        } else {
            str = BuildConfig.FLAVOR;
        }
        sb2.append(str);
        sb2.append("call");
        sb2.append(" to ");
        sb2.append(((m) iVar.Q.f8083b).f());
        return sb2.toString();
    }

    public final void b(k kVar) {
        byte[] bArr = v9.b.f9108a;
        if (this.W == null) {
            this.W = kVar;
            kVar.f10353p.add(new g(this, this.U));
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket k10;
        byte[] bArr = v9.b.f9108a;
        k kVar = this.W;
        if (kVar != null) {
            synchronized (kVar) {
                k10 = k();
            }
            if (this.W == null) {
                if (k10 != null) {
                    v9.b.e(k10);
                }
            } else if (k10 != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        if (!this.S.i()) {
            interruptedIOException = iOException;
        } else {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        }
        if (iOException != null) {
            s8.j.c(interruptedIOException);
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new i(this.P, this.Q);
    }

    public final void d() {
        Socket socket;
        if (this.f10336b0) {
            return;
        }
        this.f10336b0 = true;
        g2.g gVar = this.f10337c0;
        if (gVar != null) {
            ((z9.d) gVar.f3804d).cancel();
        }
        k kVar = this.f10338d0;
        if (kVar != null && (socket = kVar.f10341c) != null) {
            v9.b.e(socket);
        }
    }

    public final void e(u9.d dVar) {
        f fVar;
        if (this.T.compareAndSet(false, true)) {
            ca.m mVar = ca.m.f1387a;
            this.U = ca.m.f1387a.g();
            f3.g gVar = this.P.P;
            f fVar2 = new f(this, dVar);
            gVar.getClass();
            synchronized (gVar) {
                ((ArrayDeque) gVar.f3531d).add(fVar2);
                String str = ((m) this.Q.f8083b).f8900d;
                Iterator it = ((ArrayDeque) gVar.e).iterator();
                while (true) {
                    if (it.hasNext()) {
                        fVar = (f) it.next();
                        if (s8.j.b(((m) fVar.R.Q.f8083b).f8900d, str)) {
                            break;
                        }
                    } else {
                        Iterator it2 = ((ArrayDeque) gVar.f3531d).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                fVar = (f) it2.next();
                                if (s8.j.b(((m) fVar.R.Q.f8083b).f8900d, str)) {
                                    break;
                                }
                            } else {
                                fVar = null;
                                break;
                            }
                        }
                    }
                }
                if (fVar != null) {
                    fVar2.Q = fVar.Q;
                }
            }
            gVar.y();
            return;
        }
        throw new IllegalStateException("Already Executed");
    }

    public final t f() {
        if (this.T.compareAndSet(false, true)) {
            this.S.h();
            ca.m mVar = ca.m.f1387a;
            this.U = ca.m.f1387a.g();
            try {
                f3.g gVar = this.P.P;
                synchronized (gVar) {
                    ((ArrayDeque) gVar.f3532f).add(this);
                }
                return h();
            } finally {
                f3.g gVar2 = this.P.P;
                gVar2.o((ArrayDeque) gVar2.f3532f, this);
            }
        }
        throw new IllegalStateException("Already Executed");
    }

    public final void g(boolean z3) {
        g2.g gVar;
        synchronized (this) {
            if (!this.f10335a0) {
                throw new IllegalStateException("released");
            }
        }
        if (z3 && (gVar = this.f10337c0) != null) {
            ((z9.d) gVar.f3804d).cancel();
            ((i) gVar.f3802b).i(gVar, true, true, null);
        }
        this.X = null;
    }

    public final t h() {
        ArrayList arrayList = new ArrayList();
        d8.t.W(this.P.R, arrayList);
        arrayList.add(new z9.a(this.P));
        arrayList.add(new z9.a(this.P.Y));
        arrayList.add(new Object());
        arrayList.add(a.f10320a);
        d8.t.W(this.P.S, arrayList);
        arrayList.add(new Object());
        b1 b1Var = this.Q;
        q qVar = this.P;
        try {
            try {
                t b10 = new z9.f(this, arrayList, 0, null, b1Var, qVar.f8940k0, qVar.f8941l0, qVar.f8942m0).b(b1Var);
                if (!this.f10336b0) {
                    j(null);
                    return b10;
                }
                v9.b.d(b10);
                throw new IOException("Canceled");
            } catch (IOException e) {
                IOException j7 = j(e);
                s8.j.d("null cannot be cast to non-null type kotlin.Throwable", j7);
                throw j7;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                j(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:48:0x0013, B:10:0x0022, B:12:0x0026, B:13:0x0028, B:15:0x002c, B:19:0x0035, B:21:0x0039, B:7:0x001c), top: B:47:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[Catch: all -> 0x0018, TryCatch #1 {all -> 0x0018, blocks: (B:48:0x0013, B:10:0x0022, B:12:0x0026, B:13:0x0028, B:15:0x002c, B:19:0x0035, B:21:0x0039, B:7:0x001c), top: B:47:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.IOException i(g2.g r3, boolean r4, boolean r5, java.io.IOException r6) {
        /*
            r2 = this;
            java.lang.String r0 = "exchange"
            s8.j.f(r0, r3)
            g2.g r0 = r2.f10337c0
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Le
            goto L60
        Le:
            monitor-enter(r2)
            r3 = 1
            r0 = 0
            if (r4 == 0) goto L1a
            boolean r1 = r2.Y     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L20
            goto L1a
        L18:
            r3 = move-exception
            goto L41
        L1a:
            if (r5 == 0) goto L43
            boolean r1 = r2.Z     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L43
        L20:
            if (r4 == 0) goto L24
            r2.Y = r0     // Catch: java.lang.Throwable -> L18
        L24:
            if (r5 == 0) goto L28
            r2.Z = r0     // Catch: java.lang.Throwable -> L18
        L28:
            boolean r4 = r2.Y     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L32
            boolean r5 = r2.Z     // Catch: java.lang.Throwable -> L18
            if (r5 != 0) goto L32
            r5 = r3
            goto L33
        L32:
            r5 = r0
        L33:
            if (r4 != 0) goto L3e
            boolean r4 = r2.Z     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            boolean r4 = r2.f10335a0     // Catch: java.lang.Throwable -> L18
            if (r4 != 0) goto L3e
            r0 = r3
        L3e:
            r4 = r0
            r0 = r5
            goto L44
        L41:
            monitor-exit(r2)
            throw r3
        L43:
            r4 = r0
        L44:
            monitor-exit(r2)
            if (r0 == 0) goto L59
            r5 = 0
            r2.f10337c0 = r5
            y9.k r5 = r2.W
            if (r5 == 0) goto L59
            monitor-enter(r5)
            int r0 = r5.f10350m     // Catch: java.lang.Throwable -> L56
            int r0 = r0 + r3
            r5.f10350m = r0     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            goto L59
        L56:
            r2 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L56
            throw r2
        L59:
            if (r4 == 0) goto L60
            java.io.IOException r2 = r2.c(r6)
            return r2
        L60:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y9.i.i(g2.g, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException j(IOException iOException) {
        boolean z3;
        synchronized (this) {
            z3 = false;
            if (this.f10335a0) {
                this.f10335a0 = false;
                if (!this.Y) {
                    if (!this.Z) {
                        z3 = true;
                    }
                }
            }
        }
        if (z3) {
            return c(iOException);
        }
        return iOException;
    }

    public final Socket k() {
        k kVar = this.W;
        s8.j.c(kVar);
        byte[] bArr = v9.b.f9108a;
        ArrayList arrayList = kVar.f10353p;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                if (s8.j.b(((Reference) obj).get(), this)) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 != -1) {
            arrayList.remove(i10);
            this.W = null;
            if (!arrayList.isEmpty()) {
                return null;
            }
            kVar.f10354q = System.nanoTime();
            o0 o0Var = this.R;
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) o0Var.f244d;
            x9.b bVar = (x9.b) o0Var.f242b;
            byte[] bArr2 = v9.b.f9108a;
            if (!kVar.f10347j) {
                bVar.c((n) o0Var.f243c, 0L);
                return null;
            }
            kVar.f10347j = true;
            concurrentLinkedQueue.remove(kVar);
            if (concurrentLinkedQueue.isEmpty()) {
                bVar.a();
            }
            Socket socket = kVar.f10342d;
            s8.j.c(socket);
            return socket;
        }
        throw new IllegalStateException("Check failed.");
    }
}
