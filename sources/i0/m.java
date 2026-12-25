package i0;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements q6.a {
    public ArrayList P;
    public ArrayList Q;
    public final boolean R;
    public final AtomicInteger S;
    public final z4.l T = f2.a.o(new h3.c(3, this));
    public z4.i U;

    public m(ArrayList arrayList, boolean z3, h0.a aVar) {
        this.P = arrayList;
        this.Q = new ArrayList(arrayList.size());
        this.R = z3;
        this.S = new AtomicInteger(arrayList.size());
        a(new x(5, this), f2.g.w());
        if (this.P.isEmpty()) {
            this.U.a(new ArrayList(this.Q));
            return;
        }
        for (int i10 = 0; i10 < this.P.size(); i10++) {
            this.Q.add(null);
        }
        ArrayList arrayList2 = this.P;
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            q6.a aVar2 = (q6.a) arrayList2.get(i11);
            aVar2.a(new l(this, i11, aVar2), aVar);
        }
    }

    @Override // q6.a
    public final void a(Runnable runnable, Executor executor) {
        this.T.Q.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        ArrayList arrayList = this.P;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((q6.a) obj).cancel(z3);
            }
        }
        return this.T.cancel(z3);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) {
        return (List) this.T.Q.get(j7, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.T.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.T.Q.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        ArrayList arrayList = this.P;
        if (arrayList != null && !isDone()) {
            int size = arrayList.size();
            int i10 = 0;
            loop0: while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                q6.a aVar = (q6.a) obj;
                while (!aVar.isDone()) {
                    try {
                        aVar.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e10) {
                        throw e10;
                    } catch (Throwable unused) {
                        if (this.R) {
                            break loop0;
                        }
                    }
                }
            }
        }
        return (List) this.T.Q.get();
    }
}
