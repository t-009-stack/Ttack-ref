package e8;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {
    public int P;
    public int Q;
    public int R;
    public Object S;

    public f() {
        if (t6.e.Q == null) {
            t6.e.Q = new t6.e(14);
        }
    }

    public int a(int i10) {
        if (i10 < this.R) {
            return ((ByteBuffer) this.S).getShort(this.Q + i10);
        }
        return 0;
    }

    public void b() {
        if (((g) this.S).W == this.R) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        while (true) {
            int i10 = this.P;
            g gVar = (g) this.S;
            if (i10 < gVar.U && gVar.R[i10] < 0) {
                this.P = i10 + 1;
            } else {
                return;
            }
        }
    }

    public boolean hasNext() {
        if (this.P < ((g) this.S).U) {
            return true;
        }
        return false;
    }

    public void remove() {
        g gVar = (g) this.S;
        b();
        if (this.Q != -1) {
            gVar.b();
            gVar.k(this.Q);
            this.Q = -1;
            this.R = gVar.W;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.");
    }
}
