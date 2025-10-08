package zd1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f443557d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f443558e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ e[] f443559f;

    static {
        e eVar = new e("FULL_PAGE", 0);
        f443557d = eVar;
        e eVar2 = new e("HALF_PAGE", 1);
        f443558e = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f443559f = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f443559f.clone();
    }
}
