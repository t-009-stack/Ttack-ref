package x9;

import f2.f;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f9524a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9525b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9526c;

    /* renamed from: d, reason: collision with root package name */
    public a f9527d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9528f;

    public b(c cVar, String str) {
        j.f("name", str);
        this.f9524a = cVar;
        this.f9525b = str;
        this.e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = v9.b.f9108a;
        synchronized (this.f9524a) {
            if (b()) {
                this.f9524a.d(this);
            }
        }
    }

    public final boolean b() {
        a aVar = this.f9527d;
        if (aVar != null && aVar.f9521b) {
            this.f9528f = true;
        }
        ArrayList arrayList = this.e;
        boolean z3 = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((a) arrayList.get(size)).f9521b) {
                a aVar2 = (a) arrayList.get(size);
                if (c.f9530i.isLoggable(Level.FINE)) {
                    f.e(aVar2, this, "canceled");
                }
                arrayList.remove(size);
                z3 = true;
            }
        }
        return z3;
    }

    public final void c(a aVar, long j7) {
        j.f("task", aVar);
        synchronized (this.f9524a) {
            if (this.f9526c) {
                if (aVar.f9521b) {
                    if (c.f9530i.isLoggable(Level.FINE)) {
                        f.e(aVar, this, "schedule canceled (queue is shutdown)");
                    }
                    return;
                } else {
                    if (c.f9530i.isLoggable(Level.FINE)) {
                        f.e(aVar, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
            }
            if (d(aVar, j7, false)) {
                this.f9524a.d(this);
            }
        }
    }

    public final boolean d(a aVar, long j7, boolean z3) {
        String concat;
        j.f("task", aVar);
        b bVar = aVar.f9522c;
        if (bVar != this) {
            if (bVar == null) {
                aVar.f9522c = this;
            } else {
                throw new IllegalStateException("task is in multiple queues");
            }
        }
        long nanoTime = System.nanoTime();
        long j9 = nanoTime + j7;
        ArrayList arrayList = this.e;
        int indexOf = arrayList.indexOf(aVar);
        if (indexOf != -1) {
            if (aVar.f9523d <= j9) {
                if (c.f9530i.isLoggable(Level.FINE)) {
                    f.e(aVar, this, "already scheduled");
                    return false;
                }
                return false;
            }
            arrayList.remove(indexOf);
        }
        aVar.f9523d = j9;
        if (c.f9530i.isLoggable(Level.FINE)) {
            if (z3) {
                concat = "run again after ".concat(f.l(j9 - nanoTime));
            } else {
                concat = "scheduled after ".concat(f.l(j9 - nanoTime));
            }
            f.e(aVar, this, concat);
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                if (((a) obj).f9523d - nanoTime > j7) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 == -1) {
            i10 = arrayList.size();
        }
        arrayList.add(i10, aVar);
        if (i10 != 0) {
            return false;
        }
        return true;
    }

    public final void e() {
        byte[] bArr = v9.b.f9108a;
        synchronized (this.f9524a) {
            this.f9526c = true;
            if (b()) {
                this.f9524a.d(this);
            }
        }
    }

    public final String toString() {
        return this.f9525b;
    }
}
