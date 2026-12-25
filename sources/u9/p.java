package u9;

import b1.z;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import s.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public f3.g f8909a = new f3.g();

    /* renamed from: b, reason: collision with root package name */
    public final r0 f8910b = new r0(16);

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f8911c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f8912d = new ArrayList();
    public final z e = new z(21);

    /* renamed from: f, reason: collision with root package name */
    public boolean f8913f = true;

    /* renamed from: g, reason: collision with root package name */
    public final b f8914g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f8915h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f8916i;

    /* renamed from: j, reason: collision with root package name */
    public final b f8917j;

    /* renamed from: k, reason: collision with root package name */
    public final b f8918k;

    /* renamed from: l, reason: collision with root package name */
    public final b f8919l;

    /* renamed from: m, reason: collision with root package name */
    public final SocketFactory f8920m;

    /* renamed from: n, reason: collision with root package name */
    public final List f8921n;

    /* renamed from: o, reason: collision with root package name */
    public final List f8922o;

    /* renamed from: p, reason: collision with root package name */
    public final ga.c f8923p;

    /* renamed from: q, reason: collision with root package name */
    public final e f8924q;

    /* renamed from: r, reason: collision with root package name */
    public int f8925r;

    /* renamed from: s, reason: collision with root package name */
    public int f8926s;

    /* renamed from: t, reason: collision with root package name */
    public final int f8927t;

    public p() {
        b bVar = b.f8830a;
        this.f8914g = bVar;
        this.f8915h = true;
        this.f8916i = true;
        this.f8917j = b.f8831b;
        this.f8918k = b.f8832c;
        this.f8919l = bVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        s8.j.e("getDefault()", socketFactory);
        this.f8920m = socketFactory;
        this.f8921n = q.f8929p0;
        this.f8922o = q.f8928o0;
        this.f8923p = ga.c.f3941a;
        this.f8924q = e.f8846c;
        this.f8925r = 10000;
        this.f8926s = 10000;
        this.f8927t = 10000;
    }
}
