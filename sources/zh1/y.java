package zh1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class y {

    /* renamed from: d, reason: collision with root package name */
    public static final y f444803d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f444804e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f444805f;

    /* renamed from: g, reason: collision with root package name */
    public static final y f444806g;

    /* renamed from: h, reason: collision with root package name */
    public static final y f444807h;

    /* renamed from: i, reason: collision with root package name */
    public static final y f444808i;

    /* renamed from: m, reason: collision with root package name */
    public static final y f444809m;

    /* renamed from: n, reason: collision with root package name */
    public static final y f444810n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ y[] f444811o;

    static {
        y yVar = new y("Create", 0, 0);
        f444803d = yVar;
        y yVar2 = new y("ExpandStart", 1, 1);
        f444804e = yVar2;
        y yVar3 = new y("ExpandEnd", 2, 2);
        f444805f = yVar3;
        y yVar4 = new y("AutoCollapseStart", 3, 3);
        f444806g = yVar4;
        y yVar5 = new y("AutoCollapseEnd", 4, 4);
        f444807h = yVar5;
        y yVar6 = new y("UserCollapseStart", 5, 5);
        f444808i = yVar6;
        y yVar7 = new y("UserCollapseEnd", 6, 6);
        f444809m = yVar7;
        y yVar8 = new y("Close", 7, 7);
        f444810n = yVar8;
        y[] yVarArr = {yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8};
        f444811o = yVarArr;
        wh5.b.a(yVarArr);
    }

    public y(String str, int i16, int i17) {
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f444811o.clone();
    }
}
