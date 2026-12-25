package y7;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 extends j8.c {
    public long S;
    public long T;
    public String U;
    public AtomicLong V;
    public int W;
    public int X;
    public double Y;
    public /* synthetic */ Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ d2.s1 f10268a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f10269b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(d2.s1 s1Var, j8.c cVar) {
        super(cVar);
        this.f10268a0 = s1Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        this.Z = obj;
        this.f10269b0 |= Integer.MIN_VALUE;
        return this.f10268a0.q(0L, 0L, null, null, this);
    }
}
