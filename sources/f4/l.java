package f4;

import com.github.luben.zstd.BuildConfig;
import f3.o0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends s8.k implements r8.e {
    public static final l R;
    public static final l S;
    public static final l T;
    public static final l U;
    public static final l V;
    public static final l W;
    public static final l X;
    public static final l Y;
    public static final l Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final l f3625a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final l f3626b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final l f3627c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final l f3628d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final l f3629e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final l f3630f0;

    /* renamed from: g0, reason: collision with root package name */
    public static final l f3631g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final l f3632h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final l f3633i0;

    /* renamed from: j0, reason: collision with root package name */
    public static final l f3634j0;

    /* renamed from: k0, reason: collision with root package name */
    public static final l f3635k0;

    /* renamed from: l0, reason: collision with root package name */
    public static final l f3636l0;
    public final /* synthetic */ int Q;

    static {
        int i10 = 2;
        R = new l(i10, 0);
        S = new l(i10, 1);
        T = new l(i10, 2);
        U = new l(i10, 3);
        V = new l(i10, 4);
        W = new l(i10, 5);
        X = new l(i10, 6);
        Y = new l(i10, 7);
        Z = new l(i10, 8);
        f3625a0 = new l(i10, 9);
        f3626b0 = new l(i10, 10);
        f3627c0 = new l(i10, 11);
        f3628d0 = new l(i10, 12);
        f3629e0 = new l(i10, 13);
        f3630f0 = new l(i10, 14);
        f3631g0 = new l(i10, 15);
        f3632h0 = new l(i10, 16);
        f3633i0 = new l(i10, 17);
        f3634j0 = new l(i10, 18);
        f3635k0 = new l(i10, 19);
        f3636l0 = new l(i10, 20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        String str;
        c8.e eVar;
        switch (this.Q) {
            case 0:
                Collection collection = (List) obj;
                List list = (List) obj2;
                if (collection == null) {
                    collection = d8.v.P;
                }
                return d8.o.v0(collection, list);
            case BuildConfig.VERSION_CODE /* 1 */:
                return (z2.d) obj;
            case Logger.VERBOSE /* 2 */:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 != null) {
                    ArrayList I0 = d8.o.I0(list2);
                    I0.addAll(list3);
                    return I0;
                }
                return list3;
            case Logger.DEBUG /* 3 */:
                return (z2.m) obj;
            case Logger.INFO /* 4 */:
                return (z2.f) obj;
            case 5:
                return (c8.a0) obj;
            case 6:
                return (c8.a0) obj;
            case 7:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 8:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case j1.d.f4947d /* 9 */:
                return (c8.a0) obj;
            case j1.d.f4948f /* 10 */:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 11:
                j jVar = (j) obj;
                int i10 = ((j) obj2).f3621a;
                return jVar;
            case 12:
                return (o0) obj;
            case 13:
                return (String) obj;
            case 14:
                List list4 = (List) obj;
                List list5 = (List) obj2;
                if (list4 != null) {
                    ArrayList I02 = d8.o.I0(list4);
                    I02.addAll(list5);
                    return I02;
                }
                return list5;
            case j1.d.f4950h /* 15 */:
                Float f10 = (Float) obj;
                ((Number) obj2).floatValue();
                return f10;
            case 16:
                return (String) obj;
            case 17:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 18:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.f3604a) == null) {
                    str = aVar2.f3604a;
                }
                if (aVar == null || (eVar = aVar.f3605b) == null) {
                    eVar = aVar2.f3605b;
                }
                return new a(str, eVar);
            case 19:
                if (obj == null) {
                    return obj2;
                }
                return obj;
            default:
                r rVar = (r) obj2;
                Object valueOf = Float.valueOf(0.0f);
                n nVar = ((r) obj).f3667d;
                z zVar = v.f3695t;
                Object g5 = nVar.P.g(zVar);
                if (g5 == null) {
                    g5 = valueOf;
                }
                float floatValue = ((Number) g5).floatValue();
                Object g10 = rVar.f3667d.P.g(zVar);
                if (g10 != null) {
                    valueOf = g10;
                }
                return Integer.valueOf(Float.compare(floatValue, ((Number) valueOf).floatValue()));
        }
    }
}
