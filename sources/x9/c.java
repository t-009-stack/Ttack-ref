package x9;

import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Logger;
import s.r0;
import s.y;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: h, reason: collision with root package name */
    public static final c f9529h;

    /* renamed from: i, reason: collision with root package name */
    public static final Logger f9530i;

    /* renamed from: a, reason: collision with root package name */
    public final r0 f9531a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9533c;

    /* renamed from: d, reason: collision with root package name */
    public long f9534d;

    /* renamed from: b, reason: collision with root package name */
    public int f9532b = 10000;
    public final ArrayList e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f9535f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final x f9536g = new x(9, this);

    static {
        String str = v9.b.f9112f + " TaskRunner";
        j.f("name", str);
        f9529h = new c(new r0(new v9.a(str, true)));
        Logger logger = Logger.getLogger(c.class.getName());
        j.e("getLogger(TaskRunner::class.java.name)", logger);
        f9530i = logger;
    }

    public c(r0 r0Var) {
        this.f9531a = r0Var;
    }

    public static final void a(c cVar, a aVar) {
        byte[] bArr = v9.b.f9108a;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(aVar.f9520a);
        try {
            long a10 = aVar.a();
            synchronized (cVar) {
                cVar.b(aVar, a10);
            }
            currentThread.setName(name);
        } catch (Throwable th) {
            synchronized (cVar) {
                cVar.b(aVar, -1L);
                currentThread.setName(name);
                throw th;
            }
        }
    }

    public final void b(a aVar, long j7) {
        byte[] bArr = v9.b.f9108a;
        b bVar = aVar.f9522c;
        j.c(bVar);
        if (bVar.f9527d == aVar) {
            boolean z3 = bVar.f9528f;
            bVar.f9528f = false;
            bVar.f9527d = null;
            this.e.remove(bVar);
            if (j7 != -1 && !z3 && !bVar.f9526c) {
                bVar.d(aVar, j7, true);
            }
            if (!bVar.e.isEmpty()) {
                this.f9535f.add(bVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final a c() {
        long j7;
        a aVar;
        boolean z3;
        byte[] bArr = v9.b.f9108a;
        while (true) {
            ArrayList arrayList = this.f9535f;
            if (arrayList.isEmpty()) {
                return null;
            }
            long nanoTime = System.nanoTime();
            int size = arrayList.size();
            long j9 = Long.MAX_VALUE;
            int i10 = 0;
            a aVar2 = null;
            while (true) {
                if (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    a aVar3 = (a) ((b) obj).e.get(0);
                    j7 = nanoTime;
                    aVar = null;
                    long max = Math.max(0L, aVar3.f9523d - j7);
                    if (max > 0) {
                        j9 = Math.min(max, j9);
                    } else {
                        if (aVar2 != null) {
                            z3 = true;
                            break;
                        }
                        aVar2 = aVar3;
                    }
                    nanoTime = j7;
                } else {
                    j7 = nanoTime;
                    aVar = null;
                    z3 = false;
                    break;
                }
            }
            ArrayList arrayList2 = this.e;
            if (aVar2 != null) {
                byte[] bArr2 = v9.b.f9108a;
                aVar2.f9523d = -1L;
                b bVar = aVar2.f9522c;
                j.c(bVar);
                bVar.e.remove(aVar2);
                arrayList.remove(bVar);
                bVar.f9527d = aVar2;
                arrayList2.add(bVar);
                if (z3 || (!this.f9533c && !arrayList.isEmpty())) {
                    x xVar = this.f9536g;
                    j.f("runnable", xVar);
                    ((ThreadPoolExecutor) this.f9531a.Q).execute(xVar);
                }
                return aVar2;
            }
            if (this.f9533c) {
                if (j9 < this.f9534d - j7) {
                    notify();
                    return aVar;
                }
                return aVar;
            }
            this.f9533c = true;
            this.f9534d = j7 + j9;
            try {
                try {
                    long j10 = j9 / 1000000;
                    long j11 = j9 - (1000000 * j10);
                    if (j10 > 0 || j9 > 0) {
                        wait(j10, (int) j11);
                    }
                } catch (InterruptedException unused) {
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((b) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        b bVar2 = (b) arrayList.get(size3);
                        bVar2.b();
                        if (bVar2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
            } finally {
                this.f9533c = false;
            }
        }
    }

    public final void d(b bVar) {
        j.f("taskQueue", bVar);
        byte[] bArr = v9.b.f9108a;
        if (bVar.f9527d == null) {
            boolean isEmpty = bVar.e.isEmpty();
            ArrayList arrayList = this.f9535f;
            if (!isEmpty) {
                j.f("<this>", arrayList);
                if (!arrayList.contains(bVar)) {
                    arrayList.add(bVar);
                }
            } else {
                arrayList.remove(bVar);
            }
        }
        if (this.f9533c) {
            notify();
            return;
        }
        x xVar = this.f9536g;
        j.f("runnable", xVar);
        ((ThreadPoolExecutor) this.f9531a.Q).execute(xVar);
    }

    public final b e() {
        int i10;
        synchronized (this) {
            i10 = this.f9532b;
            this.f9532b = i10 + 1;
        }
        return new b(this, y.c(i10, "Q"));
    }
}
