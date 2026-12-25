package a8;

import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 implements a {

    /* renamed from: a, reason: collision with root package name */
    public final n0 f195a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.a f196b;

    /* renamed from: c, reason: collision with root package name */
    public r8.c f197c;

    /* renamed from: d, reason: collision with root package name */
    public r8.a f198d;
    public final LinkedBlockingQueue e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Socket f199f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f200g;

    public f1(n0 n0Var, r8.a aVar) {
        s8.j.f("queue", n0Var);
        this.f195a = n0Var;
        this.f196b = aVar;
        this.e = new LinkedBlockingQueue();
    }

    @Override // a8.a
    public final void a(byte[] bArr) {
        if (this.f200g || bArr.length == 0) {
            return;
        }
        this.e.add(bArr);
    }

    @Override // a8.a
    public final void b(c1 c1Var) {
        this.f198d = c1Var;
    }

    @Override // a8.a
    public final void c(b1 b1Var) {
        this.f197c = b1Var;
    }

    @Override // a8.a
    public final void close() {
        if (!this.f200g) {
            this.f200g = true;
            this.e.add(new byte[0]);
            if (this.f199f != null) {
                try {
                    Socket socket = this.f199f;
                    if (socket != null) {
                        socket.close();
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    @Override // a8.a
    public final void start() {
        Thread thread = new Thread(new a3.a(1, this), "mesh-in");
        thread.setDaemon(true);
        thread.start();
    }
}
