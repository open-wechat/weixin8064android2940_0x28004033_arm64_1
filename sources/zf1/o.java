package zf1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static final o f444574e;

    /* renamed from: f, reason: collision with root package name */
    public static final o f444575f;

    /* renamed from: g, reason: collision with root package name */
    public static final o f444576g;

    /* renamed from: h, reason: collision with root package name */
    public static final o f444577h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ o[] f444578i;

    /* renamed from: d, reason: collision with root package name */
    public final int f444579d;

    static {
        o oVar = new o("kPD_Unknown", 0, 0);
        f444574e = oVar;
        o oVar2 = new o("kPD_Pc", 1, 1);
        o oVar3 = new o("kPD_Mac", 2, 2);
        o oVar4 = new o("kPD_Android", 3, 3);
        f444575f = oVar4;
        o oVar5 = new o("kPD_IOS", 4, 4);
        f444576g = oVar5;
        o oVar6 = new o("kPD_Ohos", 5, 5);
        f444577h = oVar6;
        o[] oVarArr = {oVar, oVar2, oVar3, oVar4, oVar5, oVar6, new o("kPD_XwechatWin", 6, 6), new o("kPD_XwechatMac", 7, 7), new o("kPD_XwechatLinux", 8, 8), new o("kPD_XwechatOhos", 9, 9)};
        f444578i = oVarArr;
        wh5.b.a(oVarArr);
    }

    public o(String str, int i16, int i17) {
        this.f444579d = i17;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f444578i.clone();
    }
}
