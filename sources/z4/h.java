package z4;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h implements q6.a {
    public static final boolean S = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger T = Logger.getLogger(h.class.getName());
    public static final f2.h U;
    public static final Object V;
    public volatile Object P;
    public volatile d Q;
    public volatile g R;

    static {
        f2.h hVar;
        try {
            hVar = new e(AtomicReferenceFieldUpdater.newUpdater(g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(g.class, g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, g.class, "R"), AtomicReferenceFieldUpdater.newUpdater(h.class, d.class, "Q"), AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "P"));
            th = null;
        } catch (Throwable th) {
            th = th;
            hVar = new f2.h(25);
        }
        U = hVar;
        if (th != null) {
            T.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        V = new Object();
    }

    public static void c(h hVar) {
        g gVar;
        d dVar;
        d dVar2;
        d dVar3;
        do {
            gVar = hVar.R;
        } while (!U.I(hVar, gVar, g.f10607c));
        while (true) {
            dVar = null;
            if (gVar == null) {
                break;
            }
            Thread thread = gVar.f10608a;
            if (thread != null) {
                gVar.f10608a = null;
                LockSupport.unpark(thread);
            }
            gVar = gVar.f10609b;
        }
        do {
            dVar2 = hVar.Q;
        } while (!U.G(hVar, dVar2, d.f10598d));
        while (true) {
            dVar3 = dVar;
            dVar = dVar2;
            if (dVar == null) {
                break;
            }
            dVar2 = dVar.f10601c;
            dVar.f10601c = dVar3;
        }
        while (dVar3 != null) {
            d dVar4 = dVar3.f10601c;
            d(dVar3.f10599a, dVar3.f10600b);
            dVar3 = dVar4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            T.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) {
        if (!(obj instanceof a)) {
            if (!(obj instanceof c)) {
                if (obj == V) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f10597a);
        }
        Throwable th = ((a) obj).f10596a;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    public static Object f(h hVar) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = hVar.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // q6.a
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.Q;
        d dVar2 = d.f10598d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f10601c = dVar;
                if (U.G(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.Q;
                }
            } while (dVar != dVar2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb2) {
        String valueOf;
        try {
            Object f10 = f(this);
            sb2.append("SUCCESS, result=[");
            if (f10 == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(f10);
            }
            sb2.append(valueOf);
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        a aVar;
        Object obj = this.P;
        if (obj == null) {
            if (S) {
                aVar = new a(new CancellationException("Future.cancel() was called."), z3);
            } else if (z3) {
                aVar = a.f10594b;
            } else {
                aVar = a.f10595c;
            }
            if (U.H(this, obj, aVar)) {
                c(this);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) {
        g gVar = g.f10607c;
        long nanos = timeUnit.toNanos(j7);
        if (!Thread.interrupted()) {
            Object obj = this.P;
            if (obj != null) {
                return e(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                g gVar2 = this.R;
                if (gVar2 != gVar) {
                    g gVar3 = new g();
                    do {
                        f2.h hVar = U;
                        hVar.i0(gVar3, gVar2);
                        if (hVar.I(this, gVar2, gVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.P;
                                    if (obj2 != null) {
                                        return e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    h(gVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            h(gVar3);
                        } else {
                            gVar2 = this.R;
                        }
                    } while (gVar2 != gVar);
                }
                return e(this.P);
            }
            while (nanos > 0) {
                Object obj3 = this.P;
                if (obj3 != null) {
                    return e(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String hVar2 = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j7 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String i10 = e2.a.i(str, " (plus ");
                long j9 = -nanos;
                long convert = timeUnit.convert(j9, TimeUnit.NANOSECONDS);
                long nanos2 = j9 - timeUnit.toNanos(convert);
                boolean z3 = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str2 = i10 + convert + " " + lowerCase;
                    if (z3) {
                        str2 = e2.a.i(str2, ",");
                    }
                    i10 = e2.a.i(str2, " ");
                }
                if (z3) {
                    i10 = i10 + nanos2 + " nanoseconds ";
                }
                str = e2.a.i(i10, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(e2.a.i(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(e2.a.j(str, " for ", hVar2));
        }
        throw new InterruptedException();
    }

    public final void h(g gVar) {
        gVar.f10608a = null;
        while (true) {
            g gVar2 = this.R;
            if (gVar2 != g.f10607c) {
                g gVar3 = null;
                while (gVar2 != null) {
                    g gVar4 = gVar2.f10609b;
                    if (gVar2.f10608a != null) {
                        gVar3 = gVar2;
                    } else if (gVar3 != null) {
                        gVar3.f10609b = gVar4;
                        if (gVar3.f10608a == null) {
                            break;
                        }
                    } else if (!U.I(this, gVar2, gVar4)) {
                        break;
                    }
                    gVar2 = gVar4;
                }
                return;
            }
            return;
        }
    }

    public boolean i(Throwable th) {
        th.getClass();
        if (U.H(this, null, new c(th))) {
            c(this);
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.P instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.P != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.P instanceof a) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            try {
                str = g();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(str);
                sb2.append("]");
            } else if (isDone()) {
                b(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        g gVar = g.f10607c;
        if (!Thread.interrupted()) {
            Object obj2 = this.P;
            if (obj2 != null) {
                return e(obj2);
            }
            g gVar2 = this.R;
            if (gVar2 != gVar) {
                g gVar3 = new g();
                do {
                    f2.h hVar = U;
                    hVar.i0(gVar3, gVar2);
                    if (hVar.I(this, gVar2, gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.P;
                            } else {
                                h(gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    gVar2 = this.R;
                } while (gVar2 != gVar);
            }
            return e(this.P);
        }
        throw new InterruptedException();
    }
}
