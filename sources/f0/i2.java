package f0;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i2 implements Runnable {
    public static final Object W = new Object();
    public final Executor P;
    public final r1 Q;
    public final AtomicReference S;
    public final AtomicBoolean R = new AtomicBoolean(true);
    public Object T = W;
    public int U = -1;
    public boolean V = false;

    public i2(AtomicReference atomicReference, Executor executor, r1 r1Var) {
        this.S = atomicReference;
        this.P = executor;
        this.Q = r1Var;
    }

    public final void a(int i10) {
        synchronized (this) {
            try {
                if (!this.R.get()) {
                    return;
                }
                if (i10 <= this.U) {
                    return;
                }
                this.U = i10;
                if (this.V) {
                    return;
                }
                this.V = true;
                try {
                    this.P.execute(this);
                } catch (Throwable unused) {
                    synchronized (this) {
                        this.V = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.R.get()) {
                    this.V = false;
                    return;
                }
                Object obj = this.S.get();
                int i10 = this.U;
                while (true) {
                    if (!Objects.equals(this.T, obj)) {
                        this.T = obj;
                        if (obj instanceof j) {
                            this.Q.onError(null);
                        } else {
                            this.Q.a(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i10 == this.U || !this.R.get()) {
                                break;
                            }
                            obj = this.S.get();
                            i10 = this.U;
                        } finally {
                        }
                    }
                }
                this.V = false;
            } finally {
            }
        }
    }
}
