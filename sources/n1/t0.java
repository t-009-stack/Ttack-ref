package n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f6785a = 2500;

    /* renamed from: b, reason: collision with root package name */
    public static final float f6786b = 1500;

    /* renamed from: c, reason: collision with root package name */
    public static final float f6787c = 50;

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00c2. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da A[Catch: j -> 0x01a0, TRY_ENTER, TRY_LEAVE, TryCatch #4 {j -> 0x01a0, blocks: (B:26:0x00bc, B:33:0x00da, B:40:0x0100, B:42:0x0114, B:45:0x0129, B:48:0x0131), top: B:25:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0067  */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, s8.s] */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Object, s8.r] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, s8.q] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x017a -> B:21:0x0184). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(l1.t r27, int r28, int r29, u4.c r30, j8.c r31) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.t0.a(l1.t, int, int, u4.c, j8.c):java.lang.Object");
    }

    public static final boolean b(boolean z3, l1.t tVar, int i10) {
        if (z3) {
            if (tVar.c() <= i10) {
                if (tVar.c() == i10 && tVar.d() > 0) {
                    return true;
                }
                return false;
            }
            return true;
        }
        if (tVar.c() >= i10) {
            if (tVar.c() == i10 && tVar.d() < 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean c(l1.t tVar, int i10) {
        int c10 = tVar.c();
        if (i10 > tVar.e() || c10 > i10) {
            return false;
        }
        return true;
    }
}
