package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f1 {

    /* renamed from: e, reason: collision with root package name */
    public static final f1 f433856e;

    /* renamed from: f, reason: collision with root package name */
    public static final f1 f433857f;

    /* renamed from: g, reason: collision with root package name */
    public static final f1 f433858g;

    /* renamed from: h, reason: collision with root package name */
    public static final f1 f433859h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ f1[] f433860i;

    /* renamed from: d, reason: collision with root package name */
    public final int f433861d;

    static {
        f1 f1Var = new f1("ENTER_LIVE_CLOSE_UI", 0, 1);
        f433856e = f1Var;
        f1 f1Var2 = new f1("SEE_GIFT_LIST", 1, 2);
        f433857f = f1Var2;
        f1 f1Var3 = new f1("CLICK_FINISH", 2, 3);
        f433858g = f1Var3;
        f1 f1Var4 = new f1("ANCHOR_TIP", 3, 4);
        f433859h = f1Var4;
        f1[] f1VarArr = {f1Var, f1Var2, f1Var3, f1Var4};
        f433860i = f1VarArr;
        wh5.b.a(f1VarArr);
    }

    public f1(String str, int i16, int i17) {
        this.f433861d = i17;
    }

    public static f1 valueOf(String str) {
        return (f1) Enum.valueOf(f1.class, str);
    }

    public static f1[] values() {
        return (f1[]) f433860i.clone();
    }
}
