package z;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import d2.s1;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 implements f0.g1, y {
    public final Object P;
    public final e0.f Q;
    public int R;
    public final b.y S;
    public boolean T;
    public final s1 U;
    public f0.f1 V;
    public Executor W;
    public final LongSparseArray X;
    public final LongSparseArray Y;
    public int Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f10412a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ArrayList f10413b0;

    public a1(int i10, int i11, int i12, int i13) {
        s1 s1Var = new s1(ImageReader.newInstance(i10, i11, i12, i13));
        this.P = new Object();
        this.Q = new e0.f(2, this);
        this.R = 0;
        this.S = new b.y(18, this);
        this.T = false;
        this.X = new LongSparseArray();
        this.Y = new LongSparseArray();
        this.f10413b0 = new ArrayList();
        this.U = s1Var;
        this.Z = 0;
        this.f10412a0 = new ArrayList(x());
    }

    @Override // f0.g1
    public final x0 A() {
        synchronized (this.P) {
            try {
                if (this.f10412a0.isEmpty()) {
                    return null;
                }
                if (this.Z < this.f10412a0.size()) {
                    ArrayList arrayList = this.f10412a0;
                    int i10 = this.Z;
                    this.Z = i10 + 1;
                    x0 x0Var = (x0) arrayList.get(i10);
                    this.f10413b0.add(x0Var);
                    return x0Var;
                }
                throw new IllegalStateException("Maximum image number reached.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.g1
    public final int a() {
        int a10;
        synchronized (this.P) {
            a10 = this.U.a();
        }
        return a10;
    }

    @Override // f0.g1
    public final int b() {
        int b10;
        synchronized (this.P) {
            b10 = this.U.b();
        }
        return b10;
    }

    @Override // z.y
    public final void c(z zVar) {
        synchronized (this.P) {
            d(zVar);
        }
    }

    @Override // f0.g1
    public final void close() {
        synchronized (this.P) {
            try {
                if (this.T) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f10412a0);
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((x0) obj).close();
                }
                this.f10412a0.clear();
                this.U.close();
                this.T = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(z zVar) {
        synchronized (this.P) {
            try {
                int indexOf = this.f10412a0.indexOf(zVar);
                if (indexOf >= 0) {
                    this.f10412a0.remove(indexOf);
                    int i10 = this.Z;
                    if (indexOf <= i10) {
                        this.Z = i10 - 1;
                    }
                }
                this.f10413b0.remove(zVar);
                if (this.R > 0) {
                    f(this.U);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(h1 h1Var) {
        f0.f1 f1Var;
        Executor executor;
        synchronized (this.P) {
            try {
                if (this.f10412a0.size() < x()) {
                    h1Var.c(this);
                    this.f10412a0.add(h1Var);
                    f1Var = this.V;
                    executor = this.W;
                } else {
                    f2.c.q("TAG", "Maximum image number reached.");
                    h1Var.close();
                    f1Var = null;
                    executor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f1Var != null) {
            if (executor != null) {
                executor.execute(new u0.s(4, this, f1Var));
            } else {
                f1Var.c(this);
            }
        }
    }

    public final void f(f0.g1 g1Var) {
        x0 x0Var;
        synchronized (this.P) {
            try {
                if (this.T) {
                    return;
                }
                int size = this.Y.size() + this.f10412a0.size();
                if (size >= g1Var.x()) {
                    f2.c.q("MetadataImageReader", "Skip to acquire the next image because the acquired image count has reached the max images count.");
                    return;
                }
                do {
                    try {
                        x0Var = g1Var.A();
                        if (x0Var != null) {
                            this.R--;
                            size++;
                            this.Y.put(x0Var.k().c(), x0Var);
                            j();
                        }
                    } catch (IllegalStateException e) {
                        f2.c.r("MetadataImageReader", "Failed to acquire next image.", e);
                        x0Var = null;
                    }
                    if (x0Var == null || this.R <= 0) {
                        break;
                    }
                } while (size < g1Var.x());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.g1
    public final x0 g() {
        synchronized (this.P) {
            try {
                if (this.f10412a0.isEmpty()) {
                    return null;
                }
                if (this.Z < this.f10412a0.size()) {
                    ArrayList arrayList = new ArrayList();
                    int i10 = 0;
                    for (int i11 = 0; i11 < this.f10412a0.size() - 1; i11++) {
                        if (!this.f10413b0.contains(this.f10412a0.get(i11))) {
                            arrayList.add((x0) this.f10412a0.get(i11));
                        }
                    }
                    int size = arrayList.size();
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        ((x0) obj).close();
                    }
                    int size2 = this.f10412a0.size();
                    ArrayList arrayList2 = this.f10412a0;
                    this.Z = size2;
                    x0 x0Var = (x0) arrayList2.get(size2 - 1);
                    this.f10413b0.add(x0Var);
                    return x0Var;
                }
                throw new IllegalStateException("Maximum image number reached.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.g1
    public final Surface getSurface() {
        Surface surface;
        synchronized (this.P) {
            surface = this.U.getSurface();
        }
        return surface;
    }

    @Override // f0.g1
    public final int h() {
        int h6;
        synchronized (this.P) {
            h6 = this.U.h();
        }
        return h6;
    }

    @Override // f0.g1
    public final void i(f0.f1 f1Var, Executor executor) {
        synchronized (this.P) {
            f1Var.getClass();
            this.V = f1Var;
            executor.getClass();
            this.W = executor;
            this.U.i(this.S, executor);
        }
    }

    public final void j() {
        synchronized (this.P) {
            try {
                for (int size = this.X.size() - 1; size >= 0; size--) {
                    s0 s0Var = (s0) this.X.valueAt(size);
                    long c10 = s0Var.c();
                    x0 x0Var = (x0) this.Y.get(c10);
                    if (x0Var != null) {
                        this.Y.remove(c10);
                        this.X.removeAt(size);
                        e(new h1(x0Var, null, s0Var));
                    }
                }
                l();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.g1
    public final void k() {
        synchronized (this.P) {
            this.U.k();
            this.V = null;
            this.W = null;
            this.R = 0;
        }
    }

    public final void l() {
        synchronized (this.P) {
            try {
                if (this.Y.size() != 0 && this.X.size() != 0) {
                    long keyAt = this.Y.keyAt(0);
                    Long valueOf = Long.valueOf(keyAt);
                    long keyAt2 = this.X.keyAt(0);
                    f2.c.e(!Long.valueOf(keyAt2).equals(valueOf));
                    if (keyAt2 > keyAt) {
                        for (int size = this.Y.size() - 1; size >= 0; size--) {
                            if (this.Y.keyAt(size) < keyAt2) {
                                ((x0) this.Y.valueAt(size)).close();
                                this.Y.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.X.size() - 1; size2 >= 0; size2--) {
                            if (this.X.keyAt(size2) < keyAt) {
                                this.X.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // f0.g1
    public final int x() {
        int x10;
        synchronized (this.P) {
            x10 = this.U.x();
        }
        return x10;
    }
}
