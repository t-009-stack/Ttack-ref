package o8;

import java.io.File;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends d8.b {
    public final ArrayDeque R;
    public final /* synthetic */ h S;

    public f(h hVar) {
        this.S = hVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.R = arrayDeque;
        File file = (File) hVar.f7101b;
        if (file.isDirectory()) {
            arrayDeque.push(b(file));
        } else if (file.isFile()) {
            s8.j.f("rootFile", file);
            arrayDeque.push(new g(file));
        } else {
            this.P = 2;
        }
    }

    @Override // d8.b
    public final void a() {
        File file;
        File a10;
        while (true) {
            ArrayDeque arrayDeque = this.R;
            g gVar = (g) arrayDeque.peek();
            if (gVar == null) {
                file = null;
                break;
            }
            a10 = gVar.a();
            if (a10 == null) {
                arrayDeque.pop();
            } else if (a10.equals(gVar.f7099a) || !a10.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                break;
            } else {
                arrayDeque.push(b(a10));
            }
        }
        file = a10;
        if (file != null) {
            this.Q = file;
            this.P = 1;
        } else {
            this.P = 2;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [o8.g, o8.b] */
    /* JADX WARN: Type inference failed for: r1v7, types: [o8.g, o8.b] */
    public final b b(File file) {
        int ordinal = ((i) this.S.f7102c).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                s8.j.f("rootDir", file);
                return new g(file);
            }
            throw new RuntimeException();
        }
        s8.j.f("rootDir", file);
        return new g(file);
    }
}
