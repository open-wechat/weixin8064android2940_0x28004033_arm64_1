package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h1 {

    /* renamed from: e, reason: collision with root package name */
    public static final h1 f433922e;

    /* renamed from: f, reason: collision with root package name */
    public static final h1 f433923f;

    /* renamed from: g, reason: collision with root package name */
    public static final h1 f433924g;

    /* renamed from: h, reason: collision with root package name */
    public static final h1 f433925h;

    /* renamed from: i, reason: collision with root package name */
    public static final h1 f433926i;

    /* renamed from: m, reason: collision with root package name */
    public static final h1 f433927m;

    /* renamed from: n, reason: collision with root package name */
    public static final h1 f433928n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ h1[] f433929o;

    /* renamed from: d, reason: collision with root package name */
    public final int f433930d;

    static {
        h1 h1Var = new h1("BATTLE_ACTION_PK_EXPOSE", 0, 1);
        h1 h1Var2 = new h1("BATTLE_ACTION_PK_CLICK", 1, 2);
        h1 h1Var3 = new h1("BATTLE_ACTION_PK_ACCEPT_FROM_TIP", 2, 3);
        h1 h1Var4 = new h1("BATTLE_ACTION_PK_ACCEPT_FROM_PANEL", 3, 4);
        h1 h1Var5 = new h1("BATTLE_ACTION_PK_CANCEL", 4, 5);
        f433922e = h1Var5;
        h1 h1Var6 = new h1("BATTLE_ACTION_PK_CANCEL_BY_TIMEOUT", 5, 6);
        h1 h1Var7 = new h1("BATTLE_ACTION_PK_END_RESULT", 6, 7);
        h1 h1Var8 = new h1("BATTLE_ACTION_PK_END_MIC_BREAK", 7, 8);
        h1 h1Var9 = new h1("BATTLE_ACTION_PK_END_LIVE_CLOSE", 8, 9);
        h1 h1Var10 = new h1("BATTLE_ACTION_PK_APPLY_FAIL_BY_VERSION", 9, 10);
        h1 h1Var11 = new h1("BATTLE_ACTION_RANDOM_MATCH_EXPOSE", 10, 11);
        h1 h1Var12 = new h1("BATTLE_ACTION_RANDOM_MATCH_CLICK", 11, 12);
        h1 h1Var13 = new h1("BATTLE_ACTION_RANDOM_MATCH_SUCCESS", 12, 13);
        h1 h1Var14 = new h1("BATTLE_ACTION_RANDOM_MATCH_CANCEL", 13, 14);
        h1 h1Var15 = new h1("BATTLE_ACTION_RANDOM_MATCH_TIMEOUT", 14, 15);
        h1 h1Var16 = new h1("BATTLE_ACTION_START_BATTLE", 15, 16);
        f433923f = h1Var16;
        h1 h1Var17 = new h1("BATTLE_ACTION_START_SOLO_BATTLE", 16, 17);
        f433924g = h1Var17;
        h1 h1Var18 = new h1("BATTLE_ACTION_START_TEAM_BATTLE", 17, 18);
        f433925h = h1Var18;
        h1 h1Var19 = new h1("BATTLE_ACTION_VISITOR_CHANGE_MODE", 18, 19);
        f433926i = h1Var19;
        h1 h1Var20 = new h1("BATTLE_ACTION_VISITOR_EXIT", 19, 20);
        f433927m = h1Var20;
        h1 h1Var21 = new h1("BATTLE_ACTION_VISITOR_FINISH", 20, 21);
        f433928n = h1Var21;
        h1[] h1VarArr = {h1Var, h1Var2, h1Var3, h1Var4, h1Var5, h1Var6, h1Var7, h1Var8, h1Var9, h1Var10, h1Var11, h1Var12, h1Var13, h1Var14, h1Var15, h1Var16, h1Var17, h1Var18, h1Var19, h1Var20, h1Var21};
        f433929o = h1VarArr;
        wh5.b.a(h1VarArr);
    }

    public h1(String str, int i16, int i17) {
        this.f433930d = i17;
    }

    public static h1 valueOf(String str) {
        return (h1) Enum.valueOf(h1.class, str);
    }

    public static h1[] values() {
        return (h1[]) f433929o.clone();
    }
}
