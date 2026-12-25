package y7;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements AutoCloseable {
    public static final x8.d Y = new x8.b(10, 16, 1);
    public static final String[] Z = {"DELETE FROM features_fts WHERE rowid IN (SELECT id FROM features WHERE tile BETWEEN ? AND ?)", "DELETE FROM features WHERE tile BETWEEN ? AND ?", "DELETE FROM roads WHERE tile BETWEEN ? AND ?"};

    /* renamed from: a0, reason: collision with root package name */
    public static final String[] f10024a0 = {"CREATE TABLE IF NOT EXISTS metadata (name TEXT PRIMARY KEY, value TEXT)", "CREATE TABLE IF NOT EXISTS tiles (zoom_level INTEGER, tile_column INTEGER, tile_row INTEGER, tile_data BLOB)", "CREATE UNIQUE INDEX IF NOT EXISTS tile_index ON tiles (zoom_level, tile_column, tile_row)", "CREATE TABLE IF NOT EXISTS regions (id TEXT PRIMARY KEY, name TEXT, west REAL, south REAL, east REAL, north REAL,\n    max_zoom INTEGER, byte_count INTEGER, tile_count INTEGER, created_at REAL, is_complete INTEGER)", "CREATE TABLE IF NOT EXISTS features (id INTEGER PRIMARY KEY, kind TEXT, poi INTEGER, name TEXT, alias TEXT,\n    lat REAL, lon REAL, rank INTEGER, detail TEXT, tile INTEGER, cell INTEGER)", "CREATE INDEX IF NOT EXISTS features_poi ON features (poi, cell) WHERE poi IS NOT NULL", "CREATE INDEX IF NOT EXISTS features_place ON features (cell) WHERE id < 1099511627776", "CREATE INDEX IF NOT EXISTS features_tile ON features (tile)", "CREATE VIRTUAL TABLE IF NOT EXISTS features_fts USING fts5 (name, alias, geo, content='', contentless_delete=1,\n    tokenize=\"unicode61 remove_diacritics 2\", prefix='2 3')", "CREATE TABLE IF NOT EXISTS roads (tile INTEGER PRIMARY KEY, data BLOB)", "CREATE VIEW IF NOT EXISTS places AS SELECT * FROM features WHERE id < 1099511627776", "CREATE VIEW IF NOT EXISTS streets AS SELECT * FROM features WHERE id >= 1099511627776 AND id < 2199023255552", "CREATE VIEW IF NOT EXISTS pois AS SELECT * FROM features WHERE id >= 2199023255552"};
    public final File P;
    public final File Q;
    public final File R;
    public final ReentrantLock S;
    public final g2 T;
    public final d1 U;
    public final d1 V;
    public long[] W;
    public final AtomicInteger X;

    public i(File file, File file2, int i10) {
        File file3;
        boolean z3;
        long j7;
        int nativeGetColumnType;
        boolean z10;
        if ((i10 & 2) != 0) {
            file3 = null;
        } else {
            file3 = file2;
        }
        if ((i10 & 4) != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        s8.j.f("directory", file);
        this.P = file;
        this.Q = file3;
        File file4 = new File(file, "atlas.mbtiles");
        this.R = file4;
        this.S = new ReentrantLock();
        this.X = new AtomicInteger();
        file.mkdirs();
        g2 g2Var = new g2(file4, f2.P);
        this.T = g2Var;
        try {
            y.a(g2Var);
            if (z3) {
                for (c8.j jVar : y.b()) {
                    String str = (String) jVar.P;
                    String str2 = (String) jVar.Q;
                    o2 g5 = this.T.g("INSERT OR REPLACE INTO metadata SELECT ?1, ?2 WHERE NOT EXISTS (SELECT 1 FROM metadata WHERE name=?1 AND value=?2)");
                    g5.c(1, str);
                    g5.c(2, str2);
                    g5.h();
                }
            }
            try {
                this.T.c("PRAGMA wal_checkpoint(TRUNCATE)");
            } catch (Throwable th) {
                za.b.d(th);
            }
            g2 g2Var2 = this.T;
            long[] jArr = new long[3];
            for (int i11 = 0; i11 < 3; i11++) {
                long j9 = i11;
                long j10 = j9 << 40;
                o2 g10 = g2Var2.g("SELECT max(id) FROM features WHERE id > ? AND id < ?");
                g10.d(j10, 1);
                g10.d((j9 + 1) << 40, 2);
                try {
                    if (g10.i()) {
                        i6.a aVar = g10.f10128a;
                        aVar.e();
                        nativeGetColumnType = BundledSQLiteStatementKt.nativeGetColumnType(aVar.Q, 0);
                        if (nativeGetColumnType == 5) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            i6.a aVar2 = g10.f10128a;
                            aVar2.e();
                            j7 = BundledSQLiteStatementKt.nativeGetLong(aVar2.Q, 0);
                            g10.g();
                            jArr[i11] = Math.max(j7, j10) + 1;
                        }
                    }
                    j7 = j10;
                    g10.g();
                    jArr[i11] = Math.max(j7, j10) + 1;
                } catch (Throwable th2) {
                    g10.g();
                    throw th2;
                }
            }
            this.W = jArr;
            this.U = new d1(this.R, f2.Q);
            File file5 = this.Q;
            this.V = file5 != null ? new d1(file5, f2.R) : null;
        } catch (Throwable th3) {
            this.T.close();
            throw th3;
        }
    }

    public final void c() {
        try {
            ReentrantLock reentrantLock = this.S;
            reentrantLock.lock();
            try {
                this.T.c("PRAGMA wal_checkpoint(TRUNCATE)");
            } finally {
                reentrantLock.unlock();
            }
        } catch (e unused) {
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.U.close();
        d1 d1Var = this.V;
        if (d1Var != null) {
            d1Var.close();
        }
        ReentrantLock reentrantLock = this.S;
        reentrantLock.lock();
        try {
            this.T.close();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean e(u uVar) {
        s8.j.f("p", uVar);
        double d10 = 180;
        double d11 = 16384;
        return ((Boolean) this.U.c(new i4.o((int) (((uVar.f10211b + d10) / 360) * d11), (int) (((1 - (u8.b.b(Math.tan((Math.min(85.05112877980659d, Math.max(-85.05112877980659d, uVar.f10210a)) * 3.141592653589793d) / d10)) / 3.141592653589793d)) / 2) * d11), uVar))).booleanValue();
    }

    public final void g(UUID uuid) {
        Object obj;
        ReentrantLock reentrantLock;
        int i10;
        int i11;
        int i12;
        s8.j.f("region", uuid);
        ReentrantLock reentrantLock2 = this.S;
        reentrantLock2.lock();
        try {
            g2 g2Var = this.T;
            ArrayList d10 = y.d(g2Var);
            int size = d10.size();
            int i13 = 0;
            int i14 = 0;
            while (true) {
                if (i14 < size) {
                    obj = d10.get(i14);
                    i14++;
                    if (s8.j.b(((g) obj).f10010a, uuid)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            g gVar = (g) obj;
            if (gVar == null) {
                reentrantLock2.unlock();
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size2 = d10.size();
            int i15 = 0;
            while (i15 < size2) {
                Object obj2 = d10.get(i15);
                i15++;
                if (!s8.j.b(((g) obj2).f10010a, uuid)) {
                    arrayList.add(obj2);
                }
            }
            try {
                g2Var.c("BEGIN IMMEDIATE");
                try {
                    int max = Math.max(0, gVar.f10013d);
                    int i16 = 1;
                    if (max >= 0) {
                        int i17 = 0;
                        while (true) {
                            ArrayList arrayList2 = new ArrayList();
                            int size3 = arrayList.size();
                            int i18 = i13;
                            while (i18 < size3) {
                                Object obj3 = arrayList.get(i18);
                                i18++;
                                if (((g) obj3).f10013d >= i17) {
                                    arrayList2.add(obj3);
                                }
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int size4 = arrayList2.size();
                            int i19 = i13;
                            while (i19 < size4) {
                                Object obj4 = arrayList2.get(i19);
                                i19++;
                                d8.t.W(j.c(((g) obj4).f10012c, i17), arrayList3);
                            }
                            int i20 = (i16 << i17) - i16;
                            List c10 = j.c(gVar.f10012c, i17);
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it = c10.iterator();
                            while (it.hasNext()) {
                                d8.t.W(y.g(arrayList3, (s2) it.next()), arrayList4);
                            }
                            int size5 = arrayList4.size();
                            int i21 = i13;
                            while (i21 < size5) {
                                Object obj5 = arrayList4.get(i21);
                                i21++;
                                s2 s2Var = (s2) obj5;
                                o2 g5 = g2Var.g("DELETE FROM tiles WHERE zoom_level=? AND tile_column BETWEEN ? AND ? AND tile_row BETWEEN ? AND ?");
                                g5.b(i16, i17);
                                int i22 = s2Var.f10195b;
                                int i23 = s2Var.f10197d;
                                int i24 = s2Var.e;
                                ReentrantLock reentrantLock3 = reentrantLock2;
                                try {
                                    int i25 = s2Var.f10196c;
                                    ArrayList arrayList5 = arrayList;
                                    g5.b(2, i22);
                                    g5.b(3, i25);
                                    g5.b(4, i20 - i24);
                                    g5.b(5, i20 - i23);
                                    g5.h();
                                    char c11 = 14;
                                    if (i17 == 14 && (i10 = s2Var.f10195b) <= i25) {
                                        while (true) {
                                            String[] strArr = Z;
                                            int length = strArr.length;
                                            char c12 = c11;
                                            int i26 = 0;
                                            while (i26 < length) {
                                                int i27 = i26;
                                                o2 g10 = g2Var.g(strArr[i27]);
                                                int i28 = i20;
                                                long j7 = i10 << c12;
                                                g10.d(j7 | i23, 1);
                                                g10.d(j7 | i24, 2);
                                                g10.h();
                                                i26 = i27 + 1;
                                                i20 = i28;
                                                size5 = size5;
                                                i23 = i23;
                                            }
                                            int i29 = i23;
                                            i11 = i20;
                                            i12 = size5;
                                            if (i10 == i25) {
                                                break;
                                            }
                                            i10++;
                                            c11 = c12;
                                            i20 = i11;
                                            size5 = i12;
                                            i23 = i29;
                                        }
                                        reentrantLock2 = reentrantLock3;
                                        arrayList = arrayList5;
                                        i20 = i11;
                                        size5 = i12;
                                    } else {
                                        reentrantLock2 = reentrantLock3;
                                        arrayList = arrayList5;
                                    }
                                    i16 = 1;
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        g2Var.c("ROLLBACK");
                                    } catch (e unused) {
                                    }
                                    throw th;
                                }
                            }
                            reentrantLock = reentrantLock2;
                            ArrayList arrayList6 = arrayList;
                            if (i17 == max) {
                                break;
                            }
                            i17++;
                            reentrantLock2 = reentrantLock;
                            arrayList = arrayList6;
                            i13 = 0;
                            i16 = 1;
                        }
                    } else {
                        reentrantLock = reentrantLock2;
                    }
                    o2 g11 = g2Var.g("DELETE FROM regions WHERE id=?");
                    String uuid2 = uuid.toString();
                    s8.j.e("toString(...)", uuid2);
                    String upperCase = uuid2.toUpperCase(Locale.ROOT);
                    s8.j.e("toUpperCase(...)", upperCase);
                    g11.c(1, upperCase);
                    g11.h();
                    g2Var.c("COMMIT");
                    try {
                        g2Var.c("PRAGMA incremental_vacuum");
                        g2Var.c("PRAGMA wal_checkpoint(TRUNCATE)");
                    } catch (e unused2) {
                    }
                    reentrantLock.unlock();
                    this.X.incrementAndGet();
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final long j() {
        File file = this.R;
        return new File(e2.a.i(file.getPath(), "-wal")).length() + file.length();
    }

    public final void l(List list) {
        s8.j.f("tiles", list);
        ReentrantLock reentrantLock = this.S;
        reentrantLock.lock();
        try {
            g2 g2Var = this.T;
            long[] jArr = this.W;
            s8.j.e("copyOf(...)", Arrays.copyOf(jArr, jArr.length));
            try {
                g2Var.c("BEGIN IMMEDIATE");
                try {
                    y.c(list, g2Var, this.W);
                    g2Var.c("COMMIT");
                    reentrantLock.unlock();
                    this.X.incrementAndGet();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void m(g gVar) {
        r rVar = gVar.f10012c;
        ReentrantLock reentrantLock = this.S;
        reentrantLock.lock();
        try {
            o2 g5 = this.T.g("\n            INSERT INTO regions (id, name, west, south, east, north, max_zoom, byte_count, tile_count, created_at, is_complete)\n            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\n            ON CONFLICT (id) DO UPDATE SET name=excluded.name, west=excluded.west, south=excluded.south, east=excluded.east, north=excluded.north,\n                max_zoom=excluded.max_zoom, byte_count=excluded.byte_count, tile_count=excluded.tile_count, is_complete=excluded.is_complete\n            ");
            String uuid = gVar.f10010a.toString();
            s8.j.e("toString(...)", uuid);
            String upperCase = uuid.toUpperCase(Locale.ROOT);
            s8.j.e("toUpperCase(...)", upperCase);
            g5.c(1, upperCase);
            g5.c(2, gVar.f10011b);
            g5.a(rVar.f10161a, 3);
            g5.a(rVar.f10162b, 4);
            g5.a(rVar.f10163c, 5);
            g5.a(rVar.f10164d, 6);
            g5.b(7, gVar.f10013d);
            g5.d(gVar.e, 8);
            g5.b(9, gVar.f10014f);
            g5.a(gVar.f10015g.toEpochMilli() / 1000.0d, 10);
            g5.b(11, gVar.f10016h ? 1 : 0);
            g5.h();
        } finally {
            reentrantLock.unlock();
        }
    }
}
