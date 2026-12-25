package m2;

import c8.a0;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;
import v3.o1;
import z8.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends j8.h implements r8.e {
    public final /* synthetic */ int R;
    public long[] S;
    public int T;
    public int U;
    public int V;
    public int W;
    public long X;
    public int Y;
    public /* synthetic */ Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f6566a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ Object f6567b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, h8.c cVar, int i10) {
        super(2, cVar);
        this.R = i10;
        this.f6567b0 = obj;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        i iVar = (i) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.R) {
            case 0:
                return ((g) m(cVar, iVar)).o(a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((g) m(cVar, iVar)).o(a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((g) m(cVar, iVar)).o(a0.f1343a);
            default:
                return ((g) m(cVar, iVar)).o(a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.R) {
            case 0:
                g gVar = new g((h) this.f6567b0, cVar, 0);
                gVar.Z = obj;
                return gVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                g gVar2 = new g((y0.g) this.f6567b0, cVar, 1);
                gVar2.Z = obj;
                return gVar2;
            case Logger.VERBOSE /* 2 */:
                g gVar3 = new g((y0.g) this.f6567b0, cVar, 2);
                gVar3.Z = obj;
                return gVar3;
            default:
                g gVar4 = new g((o1) this.f6567b0, cVar, 3);
                gVar4.Z = obj;
                return gVar4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0083  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0087 -> B:7:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006e -> B:16:0x00b0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0070 -> B:8:0x0081). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x011f -> B:30:0x013f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0106 -> B:38:0x0148). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0108 -> B:31:0x0119). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x01ef -> B:52:0x01f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01a7 -> B:61:0x01fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01a9 -> B:53:0x01bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x026e -> B:76:0x022e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x0257 -> B:78:0x0268). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x029a -> B:86:0x029b). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m2.g.o(java.lang.Object):java.lang.Object");
    }
}
