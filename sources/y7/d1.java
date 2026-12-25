package y7;

import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 implements AutoCloseable {
    public final File P;
    public final f2 Q;
    public final ArrayList R;
    public boolean S;

    public d1(File file, f2 f2Var) {
        s8.j.f("file", file);
        this.P = file;
        this.Q = f2Var;
        this.R = new ArrayList();
    }

    public final Object c(r8.c cVar) {
        g2 g2Var;
        boolean z3;
        synchronized (this.R) {
            g2Var = null;
            if (!this.S) {
                z3 = true;
                if (!this.R.isEmpty()) {
                    ArrayList arrayList = this.R;
                    g2Var = (g2) arrayList.remove(arrayList.size() - 1);
                }
            } else {
                throw new a((RuntimeException) null, "closed");
            }
        }
        if (g2Var == null) {
            g2Var = new g2(this.P, this.Q);
            g2Var.c("PRAGMA cache_size=-4000");
        }
        try {
            Object g5 = cVar.g(g2Var);
            synchronized (this.R) {
                try {
                    if (this.S || this.R.size() >= 4) {
                        z3 = false;
                    }
                    if (z3) {
                        this.R.add(g2Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z3) {
                g2Var.close();
            }
            return g5;
        } catch (Throwable th2) {
            synchronized (this.R) {
                try {
                    if (this.S || this.R.size() >= 4) {
                        z3 = false;
                    }
                    if (z3) {
                        this.R.add(g2Var);
                    }
                    if (!z3) {
                        g2Var.close();
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.R) {
            try {
                this.S = true;
                ArrayList arrayList = this.R;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((g2) obj).close();
                }
                this.R.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
