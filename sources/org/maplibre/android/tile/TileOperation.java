package org.maplibre.android.tile;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class TileOperation {
    private static final /* synthetic */ TileOperation[] $VALUES;
    public static final TileOperation Cancelled;
    public static final TileOperation EndParse;
    public static final TileOperation Error;
    public static final TileOperation LoadFromCache;
    public static final TileOperation LoadFromNetwork;
    public static final TileOperation NullOp;
    public static final TileOperation RequestedFromCache;
    public static final TileOperation RequestedFromNetwork;
    public static final TileOperation StartParse;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, org.maplibre.android.tile.TileOperation] */
    static {
        ?? r02 = new Enum("RequestedFromCache", 0);
        RequestedFromCache = r02;
        ?? r12 = new Enum("RequestedFromNetwork", 1);
        RequestedFromNetwork = r12;
        ?? r22 = new Enum("LoadFromNetwork", 2);
        LoadFromNetwork = r22;
        ?? r32 = new Enum("LoadFromCache", 3);
        LoadFromCache = r32;
        ?? r4 = new Enum("StartParse", 4);
        StartParse = r4;
        ?? r52 = new Enum("EndParse", 5);
        EndParse = r52;
        ?? r62 = new Enum("Error", 6);
        Error = r62;
        ?? r72 = new Enum("Cancelled", 7);
        Cancelled = r72;
        ?? r82 = new Enum("NullOp", 8);
        NullOp = r82;
        $VALUES = new TileOperation[]{r02, r12, r22, r32, r4, r52, r62, r72, r82};
    }

    public static TileOperation valueOf(String str) {
        return (TileOperation) Enum.valueOf(TileOperation.class, str);
    }

    public static TileOperation[] values() {
        return (TileOperation[]) $VALUES.clone();
    }
}
