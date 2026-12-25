package y7;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;
import com.github.luben.zstd.BuildConfig;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y f10266a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final y f10267b = new Object();

    public static final void a(g2 g2Var) {
        x8.d dVar = i.Y;
        Long e = g2Var.e("SELECT count(*) FROM sqlite_master");
        if (e != null && e.longValue() == 0) {
            g2Var.c("PRAGMA page_size=8192");
            g2Var.c("PRAGMA auto_vacuum=INCREMENTAL");
        }
        String[] strArr = {"journal_mode=WAL", "synchronous=NORMAL", "cache_size=-8000", "wal_autocheckpoint=2000", "temp_store=MEMORY"};
        for (int i10 = 0; i10 < 5; i10++) {
            g2Var.c("PRAGMA " + strArr[i10]);
        }
        Long e10 = g2Var.e("PRAGMA user_version");
        if (e10 != null && e10.longValue() == 1) {
            return;
        }
        g2Var.c("BEGIN IMMEDIATE");
        try {
            for (String str : i.f10024a0) {
                g2Var.c(str);
            }
            x8.d dVar2 = i.Y;
            for (c8.j jVar : f()) {
                String str2 = (String) jVar.P;
                String str3 = (String) jVar.Q;
                x8.d dVar3 = i.Y;
                o2 g5 = g2Var.g("INSERT OR REPLACE INTO metadata SELECT ?1, ?2 WHERE NOT EXISTS (SELECT 1 FROM metadata WHERE name=?1 AND value=?2)");
                g5.c(1, str2);
                g5.c(2, str3);
                g5.h();
            }
            g2Var.c("PRAGMA user_version=1");
            g2Var.c("COMMIT");
        } catch (Throwable th) {
            try {
                g2Var.c("ROLLBACK");
            } catch (e unused) {
            }
            throw th;
        }
    }

    public static final List b() {
        x8.d dVar = i.Y;
        c8.j jVar = new c8.j("name", "Satellite");
        c8.j jVar2 = new c8.j("format", "webp");
        x8.d dVar2 = i.Y;
        return z.c.K(jVar, jVar2, new c8.j("minzoom", String.valueOf(dVar2.P)), new c8.j("maxzoom", String.valueOf(dVar2.Q)), new c8.j("compression", "none"), new c8.j("description", "Satellite and aerial photos by VersaTiles"), new c8.j("attribution", "Photos: Copernicus Sentinel-2 and national mapping agencies"), new c8.j("json", "{}"));
    }

    public static final void c(List list, g2 g2Var, long[] jArr) {
        long j7;
        String str;
        x8.d dVar = i.Y;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            o2 g5 = g2Var.g("INSERT OR IGNORE INTO tiles VALUES (?, ?, ?, ?)");
            int i10 = hVar.f10017a;
            byte[] bArr = hVar.f10021f;
            int i11 = hVar.f10019c;
            int i12 = hVar.f10018b;
            int i13 = 1;
            g5.b(1, i10);
            int i14 = 2;
            g5.b(2, i12);
            int i15 = 3;
            g5.b(3, ((1 << hVar.f10017a) - 1) - i11);
            byte[] bArr2 = hVar.f10020d;
            i6.a aVar = g5.f10128a;
            aVar.e();
            int i16 = 4;
            BundledSQLiteStatementKt.nativeBindBlob(aVar.Q, 4, bArr2);
            g5.h();
            Long e = g2Var.e("SELECT changes()");
            if (e != null) {
                j7 = e.longValue();
            } else {
                j7 = 0;
            }
            if (j7 != 0) {
                long j9 = i11 | (i12 << 14);
                if (bArr != null) {
                    o2 g10 = g2Var.g("INSERT OR REPLACE INTO roads VALUES (?, ?)");
                    g10.d(j9, 1);
                    i6.a aVar2 = g10.f10128a;
                    aVar2.e();
                    BundledSQLiteStatementKt.nativeBindBlob(aVar2.Q, 2, bArr);
                    g10.h();
                }
                Iterator it2 = hVar.e.iterator();
                while (it2.hasNext()) {
                    m mVar = (m) it2.next();
                    n nVar = mVar.f10090a;
                    String str2 = mVar.e;
                    String str3 = mVar.f10093d;
                    u uVar = mVar.f10094f;
                    int ordinal = nVar.ordinal();
                    long j10 = jArr[ordinal];
                    jArr[ordinal] = j10 + 1;
                    o2 g11 = g2Var.g("INSERT INTO features VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    g11.d(j10, i13);
                    int i17 = i13;
                    g11.c(i14, mVar.f10091b);
                    s0 s0Var = mVar.f10092c;
                    if (s0Var != null) {
                        g11.b(i15, s0Var.ordinal() + 1);
                    }
                    g11.c(i16, str3);
                    g11.c(5, str2);
                    double d10 = uVar.f10210a;
                    double d11 = uVar.f10211b;
                    g11.a(d10, 6);
                    g11.a(d11, 7);
                    g11.b(8, mVar.f10095g);
                    g11.c(9, mVar.f10096h);
                    g11.d(j9, 10);
                    double d12 = 180;
                    Iterator it3 = it;
                    Iterator it4 = it2;
                    double d13 = i17;
                    double b10 = d13 - (u8.b.b(Math.tan((Math.min(85.05112877980659d, Math.max(-85.05112877980659d, d10)) * 3.141592653589793d) / d12)) / 3.141592653589793d);
                    double d14 = 2;
                    double d15 = b10 / d14;
                    double d16 = 4096;
                    double d17 = (d11 + d12) / 360;
                    g11.d((((long) (d15 * d16)) << 12) | ((long) Math.min(d17 * d16, 4095.0d)), 11);
                    g11.h();
                    if (str3 != null) {
                        o2 g12 = g2Var.g("INSERT INTO features_fts (rowid, name, alias, geo) VALUES (?, ?, ?, ?)");
                        g12.d(j10, 1);
                        g12.c(2, r2.b(str3));
                        if (str2 != null) {
                            str = r2.b(str2);
                        } else {
                            str = null;
                        }
                        g12.c(3, str);
                        double d18 = 256;
                        g12.c(4, "g" + ((((int) (d17 * d18)) & 255) | (((int) (((d13 - (u8.b.b(Math.tan((Math.min(85.05112877980659d, Math.max(-85.05112877980659d, d10)) * 3.141592653589793d) / d12)) / 3.141592653589793d)) / d14) * d18)) << 8)));
                        g12.h();
                        i16 = 4;
                        i13 = 1;
                        it = it3;
                        it2 = it4;
                        i14 = 2;
                        i15 = 3;
                    } else {
                        it = it3;
                        it2 = it4;
                        i14 = 2;
                        i13 = 1;
                        i15 = 3;
                        i16 = 4;
                    }
                }
            }
        }
    }

    public static final ArrayList d(g2 g2Var) {
        UUID randomUUID;
        long nativeGetLong;
        r rVar;
        int i10;
        long j7;
        int i11;
        Instant instant;
        boolean z3;
        x8.d dVar = i.Y;
        o2 g5 = g2Var.g("SELECT id, name, west, south, east, north, max_zoom, byte_count, tile_count, created_at, is_complete FROM regions ORDER BY created_at");
        try {
            ArrayList arrayList = new ArrayList();
            while (g5.i()) {
                x8.d dVar2 = i.Y;
                String j9 = g5.j(0);
                String str = BuildConfig.FLAVOR;
                if (j9 == null) {
                    j9 = BuildConfig.FLAVOR;
                }
                try {
                    randomUUID = UUID.fromString(j9);
                    s8.j.c(randomUUID);
                } catch (IllegalArgumentException unused) {
                    randomUUID = UUID.randomUUID();
                    s8.j.c(randomUUID);
                }
                String j10 = g5.j(1);
                if (j10 != null) {
                    str = j10;
                }
                r rVar2 = new r(g5.e(2), g5.e(3), g5.e(4), g5.e(5));
                int f10 = g5.f(6);
                i6.a aVar = g5.f10128a;
                aVar.e();
                nativeGetLong = BundledSQLiteStatementKt.nativeGetLong(aVar.Q, 7);
                int f11 = g5.f(8);
                Instant ofEpochMilli = Instant.ofEpochMilli(u8.b.J(g5.e(9) * 1000));
                s8.j.e("ofEpochMilli(...)", ofEpochMilli);
                if (g5.f(10) != 0) {
                    z3 = true;
                    rVar = rVar2;
                    i10 = f10;
                    j7 = nativeGetLong;
                    i11 = f11;
                    instant = ofEpochMilli;
                } else {
                    rVar = rVar2;
                    i10 = f10;
                    j7 = nativeGetLong;
                    i11 = f11;
                    instant = ofEpochMilli;
                    z3 = false;
                }
                arrayList.add(new g(randomUUID, str, rVar, i10, j7, i11, instant, z3));
            }
            return arrayList;
        } finally {
            g5.g();
        }
    }

    public static ArrayList e(v0 v0Var) {
        long j7;
        ArrayList arrayList = new ArrayList();
        int i10 = v0Var.f10233f;
        long j9 = -1;
        int i11 = 0;
        int i12 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        while (i12 < i10) {
            long j13 = v0Var.f10229a[i12];
            long j14 = j13 + v0Var.f10230b[i12];
            if (i12 != i11 && j13 <= j10 + 65536 && Math.max(j10, j14) - j11 <= 3145728) {
                j7 = j14;
            } else {
                if (i12 > i11) {
                    j7 = j14;
                    arrayList.add(new u0(j11, j10, i11, i12, j12));
                } else {
                    j7 = j14;
                }
                j10 = j7;
                i11 = i12;
                j11 = j13;
                j12 = 0;
            }
            if (j13 != j9) {
                j12 += v0Var.f10230b[i12];
            }
            j10 = Math.max(j10, j7);
            i12++;
            j9 = j13;
        }
        long j15 = j10;
        int i13 = v0Var.f10233f;
        if (i13 > i11) {
            arrayList.add(new u0(j11, j15, i11, i13, j12));
        }
        return arrayList;
    }

    public static List f() {
        return z.c.K(new c8.j("name", "Hardtack"), new c8.j("format", "pbf"), new c8.j("type", "baselayer"), new c8.j("version", "1.1"), new c8.j("minzoom", "0"), new c8.j("maxzoom", "14"), new c8.j("scheme", "tms"), new c8.j("compression", "gzip"), new c8.j("description", "OpenStreetMap vector tiles in the Shortbread schema, by VersaTiles"), new c8.j("attribution", "© OpenStreetMap contributors"), new c8.j("json", d8.o.n0(z.c.K("addresses", "aerialways", "boundaries", "boundary_labels", "bridges", "buildings", "dam_lines", "dam_polygons", "ferries", "land", "mountain_peaks", "ocean", "pier_lines", "pier_polygons", "place_labels", "pois", "public_transport", "sites", "street_labels", "street_labels_points", "street_polygons", "streets", "streets_polygons_labels", "water_lines", "water_lines_labels", "water_polygons", "water_polygons_labels"), ",", "{\"vector_layers\":[", "]}", new v2.d(5), 24)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    public static List g(ArrayList arrayList, s2 s2Var) {
        Iterator it;
        int i10;
        int i11;
        ?? J;
        int i12;
        int i13;
        int i14;
        s8.j.f("rect", s2Var);
        List J2 = z.c.J(s2Var);
        int size = arrayList.size();
        int i15 = 0;
        while (i15 < size) {
            Object obj = arrayList.get(i15);
            i15++;
            s2 s2Var2 = (s2) obj;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = J2.iterator();
            while (it2.hasNext()) {
                s2 s2Var3 = (s2) it2.next();
                int i16 = s2Var3.f10195b;
                int i17 = s2Var3.f10196c;
                int i18 = s2Var3.e;
                int i19 = s2Var3.f10197d;
                int i20 = s2Var2.f10196c;
                int i21 = s2Var2.f10195b;
                int i22 = s2Var2.f10197d;
                int i23 = s2Var2.e;
                if (i16 > i20 || i21 > i17 || i19 > i23 || i22 > i18) {
                    it = it2;
                    i10 = size;
                    i11 = i15;
                    J = z.c.J(s2Var3);
                } else {
                    J = new ArrayList(4);
                    if (i19 < i22) {
                        it = it2;
                        i12 = i21;
                        i11 = i15;
                        i14 = i23;
                        i10 = size;
                        i13 = i22;
                        J.add(s2.a(s2Var3, 0, 0, 0, i22 - 1, 15));
                    } else {
                        it = it2;
                        i10 = size;
                        i11 = i15;
                        i12 = i21;
                        i13 = i22;
                        i14 = i23;
                    }
                    if (i18 > i14) {
                        J.add(s2.a(s2Var3, 0, 0, i14 + 1, 0, 23));
                    }
                    s2 a10 = s2.a(s2Var3, 0, 0, Math.max(i19, i13), Math.min(i18, i14), 7);
                    if (s2Var3.f10195b < i12) {
                        J.add(s2.a(a10, 0, i12 - 1, 0, 0, 27));
                    }
                    int i24 = s2Var2.f10196c;
                    if (i17 > i24) {
                        J.add(s2.a(a10, i24 + 1, 0, 0, 0, 29));
                    }
                }
                d8.t.W(J, arrayList2);
                it2 = it;
                size = i10;
                i15 = i11;
            }
            J2 = arrayList2;
        }
        return J2;
    }
}
