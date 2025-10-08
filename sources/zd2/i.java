package zd2;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f443828d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f443829e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f443830f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f443831g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ i[] f443832h;

    static {
        i iVar = new i(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 1);
        f443828d = iVar;
        i iVar2 = new i("MIN", 1, 2);
        f443829e = iVar2;
        i iVar3 = new i("MAX", 2, 3);
        f443830f = iVar3;
        i iVar4 = new i("SQAURE_MODE", 3, 4);
        f443831g = iVar4;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4};
        f443832h = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16, int i17) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f443832h.clone();
    }
}
