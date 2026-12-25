package z8;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements Iterator, t8.a {
    public final /* synthetic */ int P;
    public final Iterator Q;
    public int R;
    public Object S;
    public final /* synthetic */ h T;

    public e(f fVar) {
        this.P = 0;
        this.T = fVar;
        this.Q = fVar.f10705a.iterator();
        this.R = -1;
    }

    public void a() {
        Object next;
        f fVar = (f) this.T;
        do {
            Iterator it = this.Q;
            if (it.hasNext()) {
                next = it.next();
            } else {
                this.R = 0;
                return;
            }
        } while (((Boolean) fVar.f10707c.g(next)).booleanValue() != fVar.f10706b);
        this.S = next;
        this.R = 1;
    }

    public void b() {
        Iterator it = this.Q;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((r8.c) ((o8.h) this.T).f7102c).g(next)).booleanValue()) {
                this.R = 1;
                this.S = next;
                return;
            }
        }
        this.R = 0;
    }

    public boolean c() {
        Iterator it;
        Iterator it2 = (Iterator) this.S;
        if (it2 != null && it2.hasNext()) {
            this.R = 1;
            return true;
        }
        do {
            Iterator it3 = this.Q;
            if (it3.hasNext()) {
                Object next = it3.next();
                g gVar = (g) this.T;
                it = (Iterator) gVar.f10710c.g(gVar.f10709b.g(next));
            } else {
                this.R = 2;
                this.S = null;
                return false;
            }
        } while (!it.hasNext());
        this.S = it;
        this.R = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.P) {
            case 0:
                if (this.R == -1) {
                    a();
                }
                if (this.R == 1) {
                    return true;
                }
                return false;
            case BuildConfig.VERSION_CODE /* 1 */:
                int i10 = this.R;
                if (i10 == 1) {
                    return true;
                }
                if (i10 == 2) {
                    return false;
                }
                return c();
            default:
                if (this.R == -1) {
                    b();
                }
                if (this.R == 1) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                if (this.R == -1) {
                    a();
                }
                if (this.R != 0) {
                    Object obj = this.S;
                    this.S = null;
                    this.R = -1;
                    return obj;
                }
                throw new NoSuchElementException();
            case BuildConfig.VERSION_CODE /* 1 */:
                int i10 = this.R;
                if (i10 != 2) {
                    if (i10 == 0 && !c()) {
                        throw new NoSuchElementException();
                    }
                    this.R = 0;
                    Iterator it = (Iterator) this.S;
                    s8.j.c(it);
                    return it.next();
                }
                throw new NoSuchElementException();
            default:
                if (this.R == -1) {
                    b();
                }
                if (this.R != 0) {
                    Object obj2 = this.S;
                    this.S = null;
                    this.R = -1;
                    return obj2;
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BuildConfig.VERSION_CODE /* 1 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(g gVar) {
        this.P = 1;
        this.T = gVar;
        this.Q = gVar.f10708a.iterator();
    }

    public e(o8.h hVar) {
        this.P = 2;
        this.T = hVar;
        this.Q = ((h) hVar.f7101b).iterator();
        this.R = -1;
    }
}
