package zb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f443226d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f443227e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f443228f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f443229g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f443230h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b[] f443231i;

    static {
        b bVar = new b("SKIP_SYSTEM", 0);
        f443226d = bVar;
        b bVar2 = new b("SKIP_CIRCULAR", 1);
        f443227e = bVar2;
        b bVar3 = new b("LEVEL_1", 2);
        f443228f = bVar3;
        b bVar4 = new b("LEVEL_1_DOUBLE", 3);
        f443229g = bVar4;
        b bVar5 = new b("LEVEL_2", 4);
        f443230h = bVar5;
        b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5};
        f443231i = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f443231i.clone();
    }
}
