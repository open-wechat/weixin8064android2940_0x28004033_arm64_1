package zo0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final d f446464d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f446465e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f446466f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f446467g;

    static {
        e eVar = new e("EDIT", 0, 0);
        f446465e = eVar;
        e eVar2 = new e("STYLE", 1, 1);
        f446466f = eVar2;
        e[] eVarArr = {eVar, eVar2};
        f446467g = eVarArr;
        wh5.b.a(eVarArr);
        f446464d = new d(null);
    }

    public e(String str, int i16, int i17) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f446467g.clone();
    }
}
