package zl2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f446059d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f446060e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f446061f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f446062g;

    static {
        e eVar = new e("Invalid", 0);
        f446059d = eVar;
        e eVar2 = new e("WX", 1);
        f446060e = eVar2;
        e eVar3 = new e("Finder", 2);
        f446061f = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f446062g = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f446062g.clone();
    }
}
