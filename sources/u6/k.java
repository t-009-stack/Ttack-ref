package u6;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends r6.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8744a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8745b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8746c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f8747d;

    public k(Class cls) {
        this.f8744a = 2;
        this.f8745b = new HashMap();
        this.f8746c = new HashMap();
        this.f8747d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new wa.b(2, cls))) {
                Enum r4 = (Enum) field.get(null);
                String name = r4.name();
                String str = r4.toString();
                s6.b bVar = (s6.b) field.getAnnotation(s6.b.class);
                if (bVar != null) {
                    name = bVar.value();
                    for (String str2 : bVar.alternate()) {
                        ((HashMap) this.f8745b).put(str2, r4);
                    }
                }
                ((HashMap) this.f8745b).put(name, r4);
                ((HashMap) this.f8746c).put(str, r4);
                ((HashMap) this.f8747d).put(r4, name);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        switch (this.f8744a) {
            case 0:
                r6.u uVar = (r6.u) ((k) this.f8746c).f8746c;
                r6.u uVar2 = (r6.u) ((k) this.f8745b).f8746c;
                int O = bVar.O();
                if (O == 9) {
                    bVar.K();
                    return null;
                }
                Map map = (Map) ((t6.p) this.f8747d).A();
                if (O == 1) {
                    bVar.c();
                    while (bVar.v()) {
                        bVar.c();
                        Object read = uVar2.read(bVar);
                        if (map.put(read, uVar.read(bVar)) == null) {
                            bVar.l();
                        } else {
                            throw new RuntimeException("duplicate key: " + read);
                        }
                    }
                    bVar.l();
                    return map;
                }
                bVar.e();
                while (bVar.v()) {
                    z6.a.f10616a.getClass();
                    z6.a.a(bVar);
                    Object read2 = uVar2.read(bVar);
                    if (map.put(read2, uVar.read(bVar)) != null) {
                        throw new RuntimeException("duplicate key: " + read2);
                    }
                }
                bVar.m();
                return map;
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((r6.u) this.f8746c).read(bVar);
            default:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M = bVar.M();
                Enum r02 = (Enum) ((HashMap) this.f8745b).get(M);
                if (r02 == null) {
                    return (Enum) ((HashMap) this.f8746c).get(M);
                }
                return r02;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if ((r1 instanceof u6.o) != false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.reflect.Type] */
    @Override // r6.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void write(z6.c r4, java.lang.Object r5) {
        /*
            r3 = this;
            int r0 = r3.f8744a
            switch(r0) {
                case 0: goto L68;
                case 1: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Enum r5 = (java.lang.Enum) r5
            if (r5 != 0) goto Lb
            r3 = 0
            goto L15
        Lb:
            java.lang.Object r3 = r3.f8747d
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
        L15:
            r4.E(r3)
            return
        L19:
            java.lang.Object r0 = r3.f8746c
            r6.u r0 = (r6.u) r0
            java.lang.Object r1 = r3.f8747d
            java.lang.reflect.Type r1 = (java.lang.reflect.Type) r1
            if (r5 == 0) goto L30
            boolean r2 = r1 instanceof java.lang.Class
            if (r2 != 0) goto L2b
            boolean r2 = r1 instanceof java.lang.reflect.TypeVariable
            if (r2 == 0) goto L30
        L2b:
            java.lang.Class r2 = r5.getClass()
            goto L31
        L30:
            r2 = r1
        L31:
            if (r2 == r1) goto L64
            java.lang.Object r3 = r3.f8745b
            r6.l r3 = (r6.l) r3
            y6.a r1 = new y6.a
            r1.<init>(r2)
            r6.u r3 = r3.c(r1)
            boolean r1 = r3 instanceof u6.o
            if (r1 != 0) goto L45
            goto L63
        L45:
            r1 = r0
        L46:
            boolean r2 = r1 instanceof r6.k
            if (r2 == 0) goto L5e
            r2 = r1
            r6.k r2 = (r6.k) r2
            r6.u r2 = r2.f7966a
            if (r2 == 0) goto L56
            if (r2 != r1) goto L54
            goto L5e
        L54:
            r1 = r2
            goto L46
        L56:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Adapter for type with cyclic dependency has been used before dependency has been resolved"
            r3.<init>(r4)
            throw r3
        L5e:
            boolean r1 = r1 instanceof u6.o
            if (r1 != 0) goto L63
            goto L64
        L63:
            r0 = r3
        L64:
            r0.write(r4, r5)
            return
        L68:
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r3 = r3.f8746c
            u6.k r3 = (u6.k) r3
            if (r5 != 0) goto L74
            r4.p()
            goto La1
        L74:
            r4.g()
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L7f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L9e
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4.n(r1)
            java.lang.Object r0 = r0.getValue()
            r3.write(r4, r0)
            goto L7f
        L9e:
            r4.m()
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u6.k.write(z6.c, java.lang.Object):void");
    }

    public k(r6.l lVar, r6.u uVar, Type type) {
        this.f8744a = 1;
        this.f8745b = lVar;
        this.f8746c = uVar;
        this.f8747d = type;
    }

    public k(c cVar, r6.l lVar, Type type, r6.u uVar, Type type2, r6.u uVar2, t6.p pVar) {
        this.f8744a = 0;
        this.f8745b = new k(lVar, uVar, type);
        this.f8746c = new k(lVar, uVar2, type2);
        this.f8747d = pVar;
    }
}
