package z15;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final k f441106d;

    /* renamed from: e, reason: collision with root package name */
    public static final k f441107e;

    /* renamed from: f, reason: collision with root package name */
    public static final k f441108f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ k[] f441109g;

    static {
        k kVar = new k("NOT_INIT", 0);
        f441106d = kVar;
        k kVar2 = new k("FETCHING", 1);
        f441107e = kVar2;
        k kVar3 = new k("PREPARED", 2);
        f441108f = kVar3;
        k[] kVarArr = {kVar, kVar2, kVar3};
        f441109g = kVarArr;
        wh5.b.a(kVarArr);
    }

    public k(String str, int i16) {
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f441109g.clone();
    }
}
