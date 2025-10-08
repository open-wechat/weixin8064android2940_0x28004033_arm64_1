package y65;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final d f432519d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f432520e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f432521f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f432522g;

    static {
        d dVar = new d(NetstatsParserPatterns.TYPE_BOTH_PATTERN, 0);
        f432519d = dVar;
        d dVar2 = new d("PIC", 1);
        f432520e = dVar2;
        d dVar3 = new d("OCR", 2);
        f432521f = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f432522g = dVarArr;
        wh5.b.a(dVarArr);
    }

    public d(String str, int i16) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f432522g.clone();
    }
}
